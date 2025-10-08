package com.tencent.tav.core;

import android.graphics.Matrix;
import android.graphics.Point;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.tencent.tav.asset.AssetTrack;
import com.tencent.tav.codec.IMediaFactory;
import com.tencent.tav.core.AssetExportSession;
import com.tencent.tav.core.AssetWriterInput;
import com.tencent.tav.core.composition.VideoComposition;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMSampleState;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.AudioInfo;
import com.tencent.tav.decoder.DecoderUtils;
import com.tencent.tav.decoder.RenderContextParams;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.report.ExportReportSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes13.dex */
public class AssetExportThread extends HandlerThread implements Handler.Callback {
    public static final int FRAME_OPERATE_TIMEOUT = 20000;
    private static final String TAG = "AssetExportThread";
    private static final int msg_done_a = 2;
    private static final int msg_done_v = 1;
    private AssetReader assetReader;
    private AssetWriter assetWriter;
    private HandlerThread audioExportThread;
    private AudioInfo audioInfo;
    private AudioMix audioMix;
    private float audioProgress;
    private boolean audioReadFinish;
    private AssetReaderOutput audioReader;
    private long audioTime;
    private volatile boolean audioTimeout;
    private AudioFrameOperateTimeoutCallback audioTimeoutCallback;
    private AssetWriterInput audioWriter;
    private volatile boolean audioWriterDone;
    private AssetExportSession.ExportCallbackHandler callbackHandler;
    private volatile boolean cancel;
    private int count;
    private final ExportConfig encodeOption;
    private Handler exportHandler;
    private AssetExportSession exportSession;
    private int frameCount;
    private volatile boolean isFinishing;
    private boolean isNeedCheckFrameProcessTimeout;
    private long lastFrameTimeStamp;
    private long lastHandleAudioTimeStamp;
    private long lastHandleVideoTimeStamp;
    private IMediaFactory mediaFactory;
    private RenderContextParams renderContextParams;
    private ExportReportSession reportSession;
    private boolean timeoutInterruptWork;
    private HandlerThread videoExportThread;
    private float videoProgress;
    private boolean videoReadFinish;
    private AssetReaderOutput videoReader;
    private long videoTime;
    private volatile boolean videoTimeout;
    private VideoFrameOperateTimeoutCallback videoTimeoutCallback;
    private AssetWriterInput videoWriter;
    private volatile boolean videoWriterDone;

    /* renamed from: com.tencent.tav.core.AssetExportThread$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AssetExportThread.this.videoExportThread != null) {
                AssetExportThread.this.videoExportThread.quitSafely();
                AssetExportThread.this.videoExportThread = null;
            }
            if (AssetExportThread.this.audioExportThread != null) {
                AssetExportThread.this.audioExportThread.quitSafely();
                AssetExportThread.this.audioExportThread = null;
            }
            if (AssetExportThread.this.assetReader != null) {
                AssetExportThread.this.assetReader.cancelReading();
                AssetExportThread.this.assetReader = null;
            }
            if (AssetExportThread.this.reportSession != null) {
                long total = 0;
                AssetExportThread.this.reportSession.setTotalRealDecodeUs((AssetExportThread.this.videoReader == null || AssetExportThread.this.videoReader.getDecodePerformance() == null) ? 0L : AssetExportThread.this.videoReader.getDecodePerformance().getTotal() * 1000);
                ExportReportSession exportReportSession = AssetExportThread.this.reportSession;
                if (AssetExportThread.this.assetWriter != null && AssetExportThread.this.assetWriter.getEncodePerformance() != null) {
                    total = AssetExportThread.this.assetWriter.getEncodePerformance().getTotal() * 1000;
                }
                exportReportSession.setTotalEncodeUs(total);
            }
            boolean z16 = false;
            if (AssetExportThread.this.assetWriter != null) {
                try {
                    AssetExportThread.this.assetWriter.finishWriting(AssetExportThread.this.cancel);
                    z16 = true;
                } catch (Exception e16) {
                    Logger.e("AssetExportSession", "code = -10 run: finishWriting error", e16);
                    AssetExportThread.this.exportError(-10, e16);
                }
                AssetExportThread.this.assetWriter = null;
            }
            if (AssetExportThread.this.videoWriter != null) {
                AssetExportThread.this.videoWriter.close();
            }
            if (AssetExportThread.this.audioWriter != null) {
                AssetExportThread.this.audioWriter.close();
            }
            if (AssetExportThread.this.audioTimeout) {
                AssetExportThread.this.exportSession.status = AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusTimeout;
                AssetExportThread.this.exportSession.exportErrorStatus = new ExportErrorStatus(-204, null, "handle audio timeout");
                if (AssetExportThread.this.callbackHandler != null) {
                    AssetExportThread.this.callbackHandler.handlerCallback(AssetExportThread.this.exportSession);
                }
            } else if (AssetExportThread.this.videoTimeout) {
                AssetExportThread.this.exportSession.status = AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusTimeout;
                AssetExportThread.this.exportSession.exportErrorStatus = new ExportErrorStatus(-203, null, "handle video timeout");
                if (AssetExportThread.this.callbackHandler != null) {
                    AssetExportThread.this.callbackHandler.handlerCallback(AssetExportThread.this.exportSession);
                }
            } else if (AssetExportThread.this.cancel && AssetExportThread.this.exportSession.status != AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusFailed) {
                AssetExportThread.this.exportSession.status = AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusCancelled;
                if (AssetExportThread.this.callbackHandler != null) {
                    AssetExportThread.this.callbackHandler.handlerCallback(AssetExportThread.this.exportSession);
                }
            } else if (AssetExportThread.this.videoWriterDone && AssetExportThread.this.audioWriterDone && z16 && !AssetExportThread.this.cancel) {
                AssetExportThread.this.exportSuccess();
            }
            AssetExportThread.this.quitSafely();
            if (AssetExportThread.this.exportSession != null) {
                AssetExportThread.this.exportSession.release();
            }
        }
    }

    /* renamed from: com.tencent.tav.core.AssetExportThread$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AssetExportThread.this.finish();
        }
    }

    /* renamed from: com.tencent.tav.core.AssetExportThread$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AssetExportThread.this.exporting();
        }
    }

    public class AudioFrameOperateTimeoutCallback implements Runnable {
        private AudioFrameOperateTimeoutCallback() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SystemClock.uptimeMillis() - AssetExportThread.this.lastHandleAudioTimeStamp >= 20000) {
                if (!AssetExportThread.this.timeoutInterruptWork) {
                    AssetExportThread.this.exportSession.processErrorStatus = new ExportErrorStatus(-204);
                } else {
                    Logger.i(AssetExportThread.TAG, "audioTimeout");
                    AssetExportThread.this.audioTimeout = true;
                    AssetExportThread.this.finish();
                }
            }
        }

        public /* synthetic */ AudioFrameOperateTimeoutCallback(AssetExportThread assetExportThread, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public class AudioRequestMediaDataCallback implements Runnable {
        private AudioRequestMediaDataCallback() {
        }

        private void onAudioRequestMediaData() {
            while (true) {
                if (AssetExportThread.this.audioWriterDone || AssetExportThread.this.cancel || AssetExportThread.this.audioWriter == null) {
                    break;
                }
                AssetExportThread.this.lastHandleAudioTimeStamp = SystemClock.uptimeMillis();
                if (AssetExportThread.this.isNeedCheckFrameProcessTimeout) {
                    AssetExportThread.this.exportHandler.removeCallbacks(AssetExportThread.this.audioTimeoutCallback);
                    AssetExportThread.this.exportHandler.postDelayed(AssetExportThread.this.audioTimeoutCallback, 20000L);
                }
                if (AssetExportThread.this.audioReader != null && AssetExportThread.this.audioWriter.isReadyForMoreMediaData()) {
                    AssetExportThread.this.audioReader.duration();
                    CMSampleBuffer cMSampleBufferCopyNextSampleBuffer = AssetExportThread.this.audioReader.copyNextSampleBuffer(true);
                    CMSampleState state = cMSampleBufferCopyNextSampleBuffer.getState();
                    if (state.getStateCode() >= 0) {
                        ExportErrorStatus exportErrorStatusAppendSampleBuffer = AssetExportThread.this.audioWriter.appendSampleBuffer(cMSampleBufferCopyNextSampleBuffer);
                        if (exportErrorStatusAppendSampleBuffer != null) {
                            AssetExportThread.this.exportError(exportErrorStatusAppendSampleBuffer);
                        }
                        if (cMSampleBufferCopyNextSampleBuffer.getTime().getTimeUs() >= AssetExportThread.this.exportSession.timeRange.getDuration().getTimeUs()) {
                            AssetExportThread.this.audioWriter.markAsFinished();
                            break;
                        }
                    } else if (state.getStateCode() == -1) {
                        AssetExportThread.this.audioWriter.markAsFinished();
                        break;
                    } else if (state.getStateCode() != -4) {
                        AssetExportThread.this.exportError(new ExportErrorStatus(state));
                        break;
                    }
                }
            }
            AssetExportThread assetExportThread = AssetExportThread.this;
            assetExportThread.audioReadFinish = true ^ assetExportThread.cancel;
            AssetExportThread.this.exportHandler.removeCallbacks(AssetExportThread.this.audioTimeoutCallback);
            AssetExportThread.this.exportHandler.sendEmptyMessage(2);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                onAudioRequestMediaData();
            } catch (Throwable th6) {
                Logger.e(AssetExportThread.TAG, "AudioRequestMediaDateCallback run: ", th6);
                AssetExportThread.this.exportError(-15, th6);
            }
        }

        public /* synthetic */ AudioRequestMediaDataCallback(AssetExportThread assetExportThread, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public class AudioWriterProgressListener implements AssetWriterInput.WriterProgressListener {
        private AudioWriterProgressListener() {
        }

        @Override // com.tencent.tav.core.AssetWriterInput.WriterProgressListener
        public void onError(ExportErrorStatus exportErrorStatus) {
            Logger.e(AssetExportThread.TAG, "AudioWriterProgressListener onError: ", exportErrorStatus.throwable);
            AssetExportThread.this.exportError(exportErrorStatus);
        }

        @Override // com.tencent.tav.core.AssetWriterInput.WriterProgressListener
        public void onProgressChanged(AssetWriterInput assetWriterInput, long j16) {
            Logger.i("AssetExportSession", "onProgressChanged: audioWriter " + j16 + "  / " + AssetExportThread.this.getDuration());
            if (j16 == -1) {
                AssetExportThread assetExportThread = AssetExportThread.this;
                assetExportThread.audioTime = assetExportThread.exportSession.timeRange.getDuration().getTimeUs();
                AssetExportThread.this.audioProgress = 1.0f;
                AssetExportThread.this.audioWriterDone = true;
                AssetExportThread.this.exportHandler.sendEmptyMessage(2);
                return;
            }
            AssetExportThread.this.audioTime = j16;
            long timeUs = AssetExportThread.this.exportSession.timeRange != null ? AssetExportThread.this.exportSession.timeRange.getDuration().getTimeUs() : AssetExportThread.this.audioReader != null ? AssetExportThread.this.audioReader.duration() : 0L;
            if (timeUs != 0) {
                AssetExportThread.this.audioProgress = (r6.videoTime * 1.0f) / timeUs;
            } else {
                AssetExportThread.this.audioProgress = 1.0f;
            }
            AssetExportThread.this.exportSession.progress = Math.min(AssetExportThread.this.videoProgress, AssetExportThread.this.audioProgress);
            if (AssetExportThread.this.callbackHandler != null) {
                AssetExportThread.this.callbackHandler.handlerCallback(AssetExportThread.this.exportSession);
            }
            if ((AssetExportThread.this.audioTime <= AssetExportThread.this.videoTime || !AssetExportThread.this.videoWriterDone) && AssetExportThread.this.audioTime < AssetExportThread.this.exportSession.timeRange.getDuration().getTimeUs()) {
                return;
            }
            AssetExportThread assetExportThread2 = AssetExportThread.this;
            assetExportThread2.audioTime = assetExportThread2.exportSession.timeRange.getDuration().getTimeUs();
            AssetExportThread.this.audioWriterDone = true;
            AssetExportThread.this.exportHandler.sendEmptyMessage(2);
        }

        public /* synthetic */ AudioWriterProgressListener(AssetExportThread assetExportThread, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public class VideoFrameOperateTimeoutCallback implements Runnable {
        private VideoFrameOperateTimeoutCallback() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SystemClock.uptimeMillis() - AssetExportThread.this.lastHandleVideoTimeStamp >= 20000) {
                if (!AssetExportThread.this.timeoutInterruptWork) {
                    AssetExportThread.this.exportSession.processErrorStatus = new ExportErrorStatus(-203);
                } else {
                    AssetExportThread.this.videoTimeout = true;
                    Logger.i(AssetExportThread.TAG, "videoTimeout");
                    AssetExportThread.this.finish();
                }
            }
        }

        public /* synthetic */ VideoFrameOperateTimeoutCallback(AssetExportThread assetExportThread, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public class VideoWriterProgressListener implements AssetWriterInput.WriterProgressListener {
        private VideoWriterProgressListener() {
        }

        @Override // com.tencent.tav.core.AssetWriterInput.WriterProgressListener
        public void onError(ExportErrorStatus exportErrorStatus) {
            Logger.e(AssetExportThread.TAG, "VideoWriterProgressListener onError: ", exportErrorStatus.throwable);
            AssetExportThread.this.exportError(exportErrorStatus);
        }

        @Override // com.tencent.tav.core.AssetWriterInput.WriterProgressListener
        public void onProgressChanged(AssetWriterInput assetWriterInput, long j16) {
            Logger.i("AssetExportSession", "onProgressChanged: videoWriter " + j16 + "  / " + AssetExportThread.this.getDuration());
            if (j16 == -1) {
                AssetExportThread assetExportThread = AssetExportThread.this;
                assetExportThread.videoTime = assetExportThread.exportSession.timeRange.getDuration().getTimeUs();
                AssetExportThread.this.videoProgress = 1.0f;
                AssetExportThread.this.videoWriterDone = true;
                AssetExportThread.this.exportHandler.sendEmptyMessage(1);
                return;
            }
            AssetExportThread.this.videoTime = j16;
            long timeUs = AssetExportThread.this.exportSession.timeRange != null ? AssetExportThread.this.exportSession.timeRange.getDuration().getTimeUs() : AssetExportThread.this.videoReader != null ? AssetExportThread.this.videoReader.duration() : 0L;
            if (timeUs != 0) {
                AssetExportThread.this.videoProgress = (r4.videoTime * 1.0f) / timeUs;
            } else {
                AssetExportThread.this.videoProgress = 1.0f;
            }
            AssetExportThread.this.exportSession.progress = Math.min(AssetExportThread.this.videoProgress, AssetExportThread.this.audioProgress);
            if (AssetExportThread.this.callbackHandler != null) {
                AssetExportThread.this.callbackHandler.handlerCallback(AssetExportThread.this.exportSession);
            }
        }

        public /* synthetic */ VideoWriterProgressListener(AssetExportThread assetExportThread, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public AssetExportThread(AssetExportSession assetExportSession, AssetExportSession.ExportCallbackHandler exportCallbackHandler, AudioMix audioMix, ExportConfig exportConfig) {
        super("ExportThread");
        this.videoWriterDone = false;
        this.audioWriterDone = false;
        this.videoReadFinish = false;
        this.audioReadFinish = false;
        this.videoTime = 0L;
        this.audioTime = 0L;
        this.cancel = false;
        this.videoTimeout = false;
        this.audioTimeout = false;
        this.reportSession = new ExportReportSession();
        this.videoTimeoutCallback = new VideoFrameOperateTimeoutCallback();
        this.audioTimeoutCallback = new AudioFrameOperateTimeoutCallback();
        this.lastHandleVideoTimeStamp = SystemClock.uptimeMillis();
        this.lastHandleAudioTimeStamp = SystemClock.uptimeMillis();
        this.isNeedCheckFrameProcessTimeout = true;
        this.timeoutInterruptWork = false;
        this.lastFrameTimeStamp = 0L;
        this.frameCount = 0;
        this.count = 0;
        this.exportSession = assetExportSession;
        this.callbackHandler = exportCallbackHandler;
        this.audioMix = audioMix;
        this.audioInfo = new AudioInfo(exportConfig.getAudioSampleRateHz(), exportConfig.getAudioChannelCount(), 2);
        this.encodeOption = exportConfig;
    }

    private AssetReaderOutput createAudioTrackOutput() {
        ArrayList arrayList = (ArrayList) this.exportSession.asset.tracksWithMediaType(2);
        if (arrayList == null || arrayList.size() <= 0) {
            return new EmptyReaderOutput();
        }
        AssetReaderAudioMixOutput assetReaderAudioMixOutput = new AssetReaderAudioMixOutput(arrayList, null, this.mediaFactory);
        assetReaderAudioMixOutput.setAudioMix(this.audioMix);
        assetReaderAudioMixOutput.setAudioInfo(this.audioInfo);
        return assetReaderAudioMixOutput;
    }

    private AssetWriterInput createAudioWriterInput() {
        return new AssetWriterInput(2, this.exportSession.isEnableNewTextureBlitting());
    }

    private AssetReaderOutput createVideoTrackOutput() {
        List<AssetTrack> listTracksWithMediaType = this.exportSession.asset.tracksWithMediaType(1);
        if (listTracksWithMediaType == null || listTracksWithMediaType.size() <= 0) {
            return new EmptyReaderOutput();
        }
        HashMap map = new HashMap(4);
        map.put("frame-rate", Integer.valueOf(this.encodeOption.getVideoFrameRate()));
        AssetReaderVideoCompositionOutput assetReaderVideoCompositionOutput = new AssetReaderVideoCompositionOutput(listTracksWithMediaType, map, this.exportSession.assetExtension, this.mediaFactory);
        assetReaderVideoCompositionOutput.setVideoComposition(this.exportSession.videoComposition);
        assetReaderVideoCompositionOutput.setVideoCompositing(this.exportSession.videoCompositing);
        assetReaderVideoCompositionOutput.setVideoRevertMode(this.exportSession.isRevertMode());
        assetReaderVideoCompositionOutput.setEnableOptimizedVideoFrameSampling(this.exportSession.isEnableOptimizedVideoFrameSampling());
        return assetReaderVideoCompositionOutput;
    }

    private AssetWriterInput createVideoWriterInput() {
        ExportReportSession exportReportSession = this.reportSession;
        if (exportReportSession != null) {
            exportReportSession.setFramePerSecond(this.encodeOption.getVideoFrameRate());
        }
        return new AssetWriterInput(1, this.exportSession.isEnableNewTextureBlitting());
    }

    public synchronized void exportError(int i16, Throwable th6) {
        exportError(new ExportErrorStatus(i16, th6));
    }

    public synchronized void exportSuccess() {
        synchronized (this) {
            AssetExportSession assetExportSession = this.exportSession;
            AssetExportSession.AssetExportSessionStatus assetExportSessionStatus = assetExportSession.status;
            AssetExportSession.AssetExportSessionStatus assetExportSessionStatus2 = AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusCompleted;
            if (assetExportSessionStatus == assetExportSessionStatus2) {
                return;
            }
            assetExportSession.progress = 1.0f;
            assetExportSession.status = assetExportSessionStatus2;
            ExportReportSession exportReportSession = this.reportSession;
            if (exportReportSession != null) {
                exportReportSession.onExportSuccess();
            }
            AssetExportSession.ExportCallbackHandler exportCallbackHandler = this.callbackHandler;
            if (exportCallbackHandler != null) {
                exportCallbackHandler.handlerCallback(this.exportSession);
            }
        }
    }

    public void exporting() {
        initReaderAndWriter();
        this.exportSession.status = AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusExporting;
        this.videoExportThread = new HandlerThread("VideoWriter");
        this.videoWriter.setWriterProgressListener(new VideoWriterProgressListener());
        this.videoWriter.requestMediaDataWhenReadyOnQueue(this.videoExportThread, new VideoRequestMediaDataCallback());
        if (this.audioWriter == null) {
            this.audioReadFinish = true;
            this.audioWriterDone = true;
        } else {
            this.audioExportThread = new HandlerThread("AudioWriter");
            this.audioWriter.setWriterProgressListener(new AudioWriterProgressListener());
            this.audioWriter.requestMediaDataWhenReadyOnQueue(this.audioExportThread, new AudioRequestMediaDataCallback());
        }
    }

    public void finish() {
        Logger.i(TAG, "finish");
        if (this.videoExportThread == null) {
            Logger.w(TAG, "videoExportThread is null");
        } else if (this.isFinishing) {
            Logger.w(TAG, "already finished");
        } else {
            this.isFinishing = true;
            new Handler(this.videoExportThread.getLooper()).post(new Runnable() { // from class: com.tencent.tav.core.AssetExportThread.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (AssetExportThread.this.videoExportThread != null) {
                        AssetExportThread.this.videoExportThread.quitSafely();
                        AssetExportThread.this.videoExportThread = null;
                    }
                    if (AssetExportThread.this.audioExportThread != null) {
                        AssetExportThread.this.audioExportThread.quitSafely();
                        AssetExportThread.this.audioExportThread = null;
                    }
                    if (AssetExportThread.this.assetReader != null) {
                        AssetExportThread.this.assetReader.cancelReading();
                        AssetExportThread.this.assetReader = null;
                    }
                    if (AssetExportThread.this.reportSession != null) {
                        long total = 0;
                        AssetExportThread.this.reportSession.setTotalRealDecodeUs((AssetExportThread.this.videoReader == null || AssetExportThread.this.videoReader.getDecodePerformance() == null) ? 0L : AssetExportThread.this.videoReader.getDecodePerformance().getTotal() * 1000);
                        ExportReportSession exportReportSession = AssetExportThread.this.reportSession;
                        if (AssetExportThread.this.assetWriter != null && AssetExportThread.this.assetWriter.getEncodePerformance() != null) {
                            total = AssetExportThread.this.assetWriter.getEncodePerformance().getTotal() * 1000;
                        }
                        exportReportSession.setTotalEncodeUs(total);
                    }
                    boolean z16 = false;
                    if (AssetExportThread.this.assetWriter != null) {
                        try {
                            AssetExportThread.this.assetWriter.finishWriting(AssetExportThread.this.cancel);
                            z16 = true;
                        } catch (Exception e16) {
                            Logger.e("AssetExportSession", "code = -10 run: finishWriting error", e16);
                            AssetExportThread.this.exportError(-10, e16);
                        }
                        AssetExportThread.this.assetWriter = null;
                    }
                    if (AssetExportThread.this.videoWriter != null) {
                        AssetExportThread.this.videoWriter.close();
                    }
                    if (AssetExportThread.this.audioWriter != null) {
                        AssetExportThread.this.audioWriter.close();
                    }
                    if (AssetExportThread.this.audioTimeout) {
                        AssetExportThread.this.exportSession.status = AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusTimeout;
                        AssetExportThread.this.exportSession.exportErrorStatus = new ExportErrorStatus(-204, null, "handle audio timeout");
                        if (AssetExportThread.this.callbackHandler != null) {
                            AssetExportThread.this.callbackHandler.handlerCallback(AssetExportThread.this.exportSession);
                        }
                    } else if (AssetExportThread.this.videoTimeout) {
                        AssetExportThread.this.exportSession.status = AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusTimeout;
                        AssetExportThread.this.exportSession.exportErrorStatus = new ExportErrorStatus(-203, null, "handle video timeout");
                        if (AssetExportThread.this.callbackHandler != null) {
                            AssetExportThread.this.callbackHandler.handlerCallback(AssetExportThread.this.exportSession);
                        }
                    } else if (AssetExportThread.this.cancel && AssetExportThread.this.exportSession.status != AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusFailed) {
                        AssetExportThread.this.exportSession.status = AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusCancelled;
                        if (AssetExportThread.this.callbackHandler != null) {
                            AssetExportThread.this.callbackHandler.handlerCallback(AssetExportThread.this.exportSession);
                        }
                    } else if (AssetExportThread.this.videoWriterDone && AssetExportThread.this.audioWriterDone && z16 && !AssetExportThread.this.cancel) {
                        AssetExportThread.this.exportSuccess();
                    }
                    AssetExportThread.this.quitSafely();
                    if (AssetExportThread.this.exportSession != null) {
                        AssetExportThread.this.exportSession.release();
                    }
                }
            });
        }
    }

    public long getDuration() {
        CMTimeRange cMTimeRange;
        AssetExportSession assetExportSession = this.exportSession;
        if (assetExportSession != null && (cMTimeRange = assetExportSession.timeRange) != null) {
            return cMTimeRange.getDuration().getTimeUs() * 2;
        }
        AssetReaderOutput assetReaderOutput = this.audioReader;
        long jDuration = assetReaderOutput != null ? assetReaderOutput.duration() : 0L;
        AssetReaderOutput assetReaderOutput2 = this.videoReader;
        return jDuration + (assetReaderOutput2 != null ? assetReaderOutput2.duration() : 0L);
    }

    private void initReaderAndWriter() {
        Matrix preferMatrix;
        AssetReader assetReader = new AssetReader(this.exportSession.asset);
        this.assetReader = assetReader;
        assetReader.setTimeRange(this.exportSession.timeRange);
        this.videoReader = createVideoTrackOutput();
        this.audioReader = createAudioTrackOutput();
        if (this.assetReader.canAddOutput(this.videoReader)) {
            this.assetReader.addOutput(this.videoReader);
        }
        AssetReaderOutput assetReaderOutput = this.audioReader;
        if (!(assetReaderOutput instanceof EmptyReaderOutput) && this.assetReader.canAddOutput(assetReaderOutput)) {
            this.assetReader.addOutput(this.audioReader);
        }
        AssetExportSession assetExportSession = this.exportSession;
        AssetWriter assetWriter = new AssetWriter(assetExportSession.outputFilePath, assetExportSession.outputFileType);
        this.assetWriter = assetWriter;
        assetWriter.setRenderContextParams(this.renderContextParams);
        CMTimeRange cMTimeRange = this.exportSession.timeRange;
        if (cMTimeRange != null) {
            this.assetWriter.startSessionAtSourceTime(cMTimeRange.getStart());
            this.assetWriter.endSessionAtSourceTime(this.exportSession.timeRange.getEnd());
            ExportReportSession exportReportSession = this.reportSession;
            if (exportReportSession != null) {
                exportReportSession.setFileDurationUs(this.exportSession.timeRange.getDurationUs());
            }
        }
        this.assetWriter.setEncodeOption(this.encodeOption);
        AssetWriterInput assetWriterInputCreateVideoWriterInput = createVideoWriterInput();
        this.videoWriter = assetWriterInputCreateVideoWriterInput;
        VideoComposition videoComposition = this.exportSession.videoComposition;
        if (videoComposition != null) {
            assetWriterInputCreateVideoWriterInput.setEnableLut(videoComposition.getLutBitmap());
        }
        if (!(this.audioReader instanceof EmptyReaderOutput)) {
            this.audioWriter = createAudioWriterInput();
        }
        if (this.assetWriter.canAddInput(this.videoWriter)) {
            AssetExportSession assetExportSession2 = this.exportSession;
            if (assetExportSession2.calculateBfsTransform) {
                Matrix matrix = new Matrix();
                CGSize naturalSize = this.exportSession.asset.getNaturalSize();
                if (this.exportSession.appliesPreferredTrackTransform) {
                    preferMatrix = new Matrix();
                    DecoderUtils.getMatrixAndCropRect(this.exportSession.asset.getNaturalSize(), this.exportSession.asset.getPreferRotation(), 1.0f, 0.0f, new Point(0, 0), preferMatrix);
                    if (this.exportSession.asset.getPreferRotation() == 1 || this.exportSession.asset.getPreferRotation() == 3) {
                        matrix.setScale(this.encodeOption.getRenderWidth() / naturalSize.height, this.encodeOption.getRenderHeight() / naturalSize.width);
                    } else {
                        matrix.setScale(this.encodeOption.getRenderWidth() / naturalSize.width, this.encodeOption.getRenderHeight() / naturalSize.height);
                    }
                } else {
                    preferMatrix = new Matrix();
                    matrix.setScale((this.encodeOption.getRenderWidth() * 1.0f) / this.encodeOption.getOutputWidth(), (this.encodeOption.getRenderHeight() * 1.0f) / this.encodeOption.getOutputHeight());
                }
                preferMatrix.postConcat(matrix);
            } else {
                preferMatrix = assetExportSession2.appliesPreferredTrackTransform ? DecoderUtils.getPreferMatrix(new CGSize(this.encodeOption.getRenderWidth(), this.encodeOption.getRenderHeight()), this.exportSession.asset.getNaturalSize(), this.exportSession.asset.getPreferRotation()) : null;
            }
            this.videoWriter.setTransform(preferMatrix);
            this.assetWriter.addInput(this.videoWriter);
        }
        AssetWriterInput assetWriterInput = this.audioWriter;
        if (assetWriterInput != null && this.assetWriter.canAddInput(assetWriterInput)) {
            this.assetWriter.addInput(this.audioWriter);
        }
        this.assetWriter.startWriting(this.mediaFactory);
        this.assetReader.startReading(this.assetWriter);
    }

    public synchronized void cancel() {
        this.cancel = true;
        ExportReportSession exportReportSession = this.reportSession;
        if (exportReportSession != null) {
            exportReportSession.reset();
            this.reportSession = null;
        }
        Handler handler = this.exportHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.tav.core.AssetExportThread.2
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    AssetExportThread.this.finish();
                }
            });
        }
    }

    public ExportReportSession getReportSession() {
        return this.reportSession;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i16 = message.what;
        if ((i16 == 1 || i16 == 2) && !this.isFinishing) {
            if (this.cancel) {
                finish();
            }
            if (this.videoWriterDone && this.audioWriterDone && this.audioReadFinish && this.videoReadFinish) {
                finish();
            }
        }
        return true;
    }

    public void setMediaFactory(IMediaFactory iMediaFactory) {
        this.mediaFactory = iMediaFactory;
    }

    public void setRenderContextParams(RenderContextParams renderContextParams) {
        this.renderContextParams = renderContextParams;
        AssetWriter assetWriter = this.assetWriter;
        if (assetWriter != null) {
            assetWriter.setRenderContextParams(renderContextParams);
        }
    }

    public void setTimeoutParameter(boolean z16, boolean z17) {
        this.isNeedCheckFrameProcessTimeout = z16;
        this.timeoutInterruptWork = z17;
        Logger.i(TAG, "setNeedCheckFrameProcessTimeout:%b timeoutInterruptWork:%b", Boolean.valueOf(z16), Boolean.valueOf(z17));
    }

    public void startExport() {
        start();
        this.cancel = false;
        ExportReportSession exportReportSession = this.reportSession;
        if (exportReportSession != null) {
            exportReportSession.onExportStart(System.nanoTime());
        }
        Handler handler = new Handler(getLooper(), this);
        this.exportHandler = handler;
        handler.post(new Runnable() { // from class: com.tencent.tav.core.AssetExportThread.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AssetExportThread.this.exporting();
            }
        });
    }

    public void exportError(ExportErrorStatus exportErrorStatus) {
        AssetExportSession.AssetExportSessionStatus assetExportSessionStatus = this.exportSession.status;
        AssetExportSession.AssetExportSessionStatus assetExportSessionStatus2 = AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusFailed;
        if (assetExportSessionStatus != assetExportSessionStatus2) {
            this.cancel = true;
            AssetExportSession assetExportSession = this.exportSession;
            assetExportSession.status = assetExportSessionStatus2;
            assetExportSession.exportErrorStatus = exportErrorStatus;
            ExportReportSession exportReportSession = this.reportSession;
            if (exportReportSession != null) {
                exportReportSession.onExportError();
            }
            AssetExportSession.ExportCallbackHandler exportCallbackHandler = this.callbackHandler;
            if (exportCallbackHandler != null) {
                exportCallbackHandler.handlerCallback(this.exportSession);
            }
        }
    }

    public class VideoRequestMediaDataCallback implements Runnable {
        private static final int NOT_READY_TIME_OUT = 3000;
        private long cost;
        private long frame;
        private boolean isReady;
        private long notReadyStart;

        private VideoRequestMediaDataCallback() {
            this.isReady = true;
            this.notReadyStart = 0L;
            this.frame = 1L;
            this.cost = 0L;
        }

        private void onRequestMediaData() {
            while (true) {
                if (AssetExportThread.this.videoWriterDone || AssetExportThread.this.cancel) {
                    break;
                }
                AssetExportThread.this.lastHandleVideoTimeStamp = SystemClock.uptimeMillis();
                if (AssetExportThread.this.isNeedCheckFrameProcessTimeout) {
                    AssetExportThread.this.exportHandler.removeCallbacks(AssetExportThread.this.videoTimeoutCallback);
                    AssetExportThread.this.exportHandler.postDelayed(AssetExportThread.this.videoTimeoutCallback, 20000L);
                }
                System.currentTimeMillis();
                if (AssetExportThread.this.videoReader == null || !AssetExportThread.this.videoWriter.isReadyForMoreMediaData()) {
                    Logger.i(AssetExportThread.TAG, "leex not ReadyForMoreMediaData");
                    if (this.isReady) {
                        this.isReady = false;
                        this.notReadyStart = System.currentTimeMillis();
                    } else if (System.currentTimeMillis() - this.notReadyStart > 3000) {
                        AssetExportThread.this.exportError(new ExportErrorStatus(CMSampleState.fromExportError(-3L, -130, "", null)));
                        break;
                    }
                } else {
                    this.isReady = true;
                    long jNanoTime = System.nanoTime();
                    CMSampleBuffer cMSampleBufferCopyNextSampleBuffer = AssetExportThread.this.videoReader.copyNextSampleBuffer(true);
                    if (AssetExportThread.this.reportSession != null) {
                        AssetExportThread.this.reportSession.tickDecode(System.nanoTime() - jNanoTime);
                    }
                    CMSampleState state = cMSampleBufferCopyNextSampleBuffer.getState();
                    Logger.i(AssetExportThread.TAG, "onRequestMediaData stateCode: " + state.getStateCode());
                    if (state.getStateCode() >= 0) {
                        ExportErrorStatus exportErrorStatusAppendSampleBuffer = AssetExportThread.this.videoWriter.appendSampleBuffer(cMSampleBufferCopyNextSampleBuffer);
                        if (exportErrorStatusAppendSampleBuffer != null) {
                            AssetExportThread.this.exportError(exportErrorStatusAppendSampleBuffer);
                        }
                        if (AssetExportThread.this.reportSession != null) {
                            AssetExportThread.this.reportSession.tickExport(System.nanoTime() - jNanoTime);
                        }
                    } else if (state.stateMatchingTo(-1)) {
                        AssetExportThread.this.videoWriter.markAsFinished();
                        break;
                    } else if (state.getStateCode() != -4) {
                        AssetExportThread.this.exportError(new ExportErrorStatus(state));
                        break;
                    }
                }
            }
            if (AssetExportThread.this.videoWriter.matrixFilter != null) {
                AssetExportThread.this.videoWriter.matrixFilter.release();
            }
            if (AssetExportThread.this.exportSession.videoCompositing != null) {
                AssetExportThread.this.exportSession.videoCompositing.release();
            }
            AssetExportThread.this.videoReadFinish = !r0.cancel;
            AssetExportThread.this.exportHandler.removeCallbacks(AssetExportThread.this.videoTimeoutCallback);
            AssetExportThread.this.exportHandler.sendEmptyMessage(1);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                onRequestMediaData();
            } catch (Throwable th6) {
                Logger.e(AssetExportThread.TAG, "VideoRequestMediaDateCallback run: ", th6);
                AssetExportThread.this.exportError(-14, th6);
            }
        }

        public /* synthetic */ VideoRequestMediaDataCallback(AssetExportThread assetExportThread, AnonymousClass1 anonymousClass1) {
            this();
        }
    }
}
