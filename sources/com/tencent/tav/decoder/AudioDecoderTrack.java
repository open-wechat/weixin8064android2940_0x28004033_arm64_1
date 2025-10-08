package com.tencent.tav.decoder;

import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import com.tencent.tav.codec.IDecoderFactory;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMSampleState;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.IDecoder;
import com.tencent.tav.decoder.IDecoderTrack;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.decoder.thread.ReActionHandlerThread;
import com.tencent.tav.report.AverageTimeReporter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class AudioDecoderTrack implements IDecoderTrack {
    private static String TAG = "AudioDecoderTrack";
    private float _speed;
    private AudioInfo audioInfo;
    private AudioMixer audioMixer;
    private AudioDecoder currentDecoder;
    private final Object currentDecoderLock;
    private CMTime currentSegmentStartTime;
    private boolean decodeError;
    private Exception decodeException;
    private IDecoder.DecodeType decodeType;
    private AudioDecoderCreateThread decoderCreateThread;
    private IDecoderFactory decoderFactory;
    private final DecoderThread decoderThread;
    private CMTime duration;
    private ByteBuffer emptyAudioBuffer;
    private CMTime frameDuration;
    private int frameRate;
    private boolean isEmptyFrame;
    private boolean isReleased;
    private CMSampleState lastSampleState;
    private DecoderWrapper nextDecoder;
    private final Object nextDecoderLock;
    private boolean preRead;
    private int segmentIndex;
    private ArrayList<DecoderTrackSegment> segments;
    private boolean started;
    private int trackID;
    private float volume;

    public class AudioDecoderCreateThread extends Thread {
        DecoderAssetTrack extractor;
        private Surface outputSurface;
        private int segmentIndex;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v11, types: [com.tencent.tav.decoder.AudioDecoderTrack$1] */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v13, types: [com.tencent.tav.decoder.IDecoder] */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.tencent.tav.decoder.IDecoder] */
        /* JADX WARN: Type inference failed for: r2v15 */
        /* JADX WARN: Type inference failed for: r2v16 */
        /* JADX WARN: Type inference failed for: r2v24 */
        private void createDecoder() throws Throwable {
            AudioDecoderTrack audioDecoderTrack;
            AudioDecoder audioDecoder;
            if (AudioDecoderTrack.this.segments == null || this.segmentIndex >= AudioDecoderTrack.this.segments.size() || AudioDecoderTrack.this.isReleased || TextUtils.isEmpty(this.extractor.assetPath)) {
                Logger.e(AudioDecoderTrack.TAG, "createDecoder skip - " + this.extractor.assetPath);
                return;
            }
            ?? r26 = 0;
            r26 = 0;
            try {
                try {
                    try {
                        audioDecoder = new AudioDecoder(this.extractor.assetPath, AudioDecoderTrack.this.decoderFactory);
                        try {
                            audioDecoder.start(((DecoderTrackSegment) AudioDecoderTrack.this.segments.get(this.segmentIndex)).getTimeRange(), ((DecoderTrackSegment) AudioDecoderTrack.this.segments.get(this.segmentIndex)).getDecoderStartTime());
                            AudioDecoderTrack.this.nextDecoder = new DecoderWrapper();
                            AudioDecoderTrack.this.nextDecoder.decoder = audioDecoder;
                            AudioDecoderTrack.this.nextDecoder.extractor = this.extractor;
                            AudioDecoderTrack.this.nextDecoder.segmentIndex = this.segmentIndex;
                            Logger.d(AudioDecoderTrack.TAG, "DecoderCreateThread success - " + this.extractor.assetPath);
                        } catch (Exception e16) {
                            e = e16;
                            r26 = audioDecoder;
                            Logger.e(AudioDecoderTrack.TAG, "createDecoder", e);
                            if (r26 != 0) {
                                try {
                                    r26.release();
                                } catch (Exception unused) {
                                }
                            }
                            if (AudioDecoderTrack.this.isReleased) {
                                Logger.d(AudioDecoderTrack.TAG, "createDecoder: released");
                                if (r26 != 0) {
                                    try {
                                        r26.release();
                                    } catch (Exception unused2) {
                                    }
                                }
                                if (AudioDecoderTrack.this.nextDecoder != null) {
                                    audioDecoderTrack = AudioDecoderTrack.this;
                                    audioDecoderTrack.nextDecoder.release();
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th6) {
                            th = th6;
                            r26 = audioDecoder;
                            if (AudioDecoderTrack.this.isReleased) {
                                Logger.d(AudioDecoderTrack.TAG, "createDecoder: released");
                                if (r26 != 0) {
                                    try {
                                        r26.release();
                                    } catch (Exception unused3) {
                                    }
                                }
                                try {
                                    if (AudioDecoderTrack.this.nextDecoder != null) {
                                        AudioDecoderTrack.this.nextDecoder.release();
                                    }
                                } catch (Exception unused4) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Exception e17) {
                    e = e17;
                }
                if (AudioDecoderTrack.this.isReleased) {
                    Logger.d(AudioDecoderTrack.TAG, "createDecoder: released");
                    try {
                        audioDecoder.release();
                    } catch (Exception unused5) {
                    }
                    if (AudioDecoderTrack.this.nextDecoder != null) {
                        audioDecoderTrack = AudioDecoderTrack.this;
                        audioDecoderTrack.nextDecoder.release();
                    }
                }
            } catch (Exception unused6) {
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String str = AudioDecoderTrack.TAG;
            StringBuilder sb6 = new StringBuilder("AudioDecoderCreateThread start - ");
            sb6.append(this.extractor.assetPath);
            sb6.append(" - ");
            sb6.append(this.outputSurface != null);
            Logger.d(str, sb6.toString());
            if (AudioDecoderTrack.this.isReleased) {
                AudioDecoderTrack.this.decoderCreateThread = null;
                return;
            }
            synchronized (AudioDecoderTrack.this.nextDecoderLock) {
                if (AudioDecoderTrack.this.nextDecoder == null || !AudioDecoderTrack.isSameExtractor(AudioDecoderTrack.this.nextDecoder.extractor, this.extractor)) {
                    if (AudioDecoderTrack.this.nextDecoder != null) {
                        Logger.d(AudioDecoderTrack.TAG, "AudioDecoderCreateThread create - " + this.extractor.assetPath);
                        if (AudioDecoderTrack.this.nextDecoder.decoder != null && AudioDecoderTrack.this.nextDecoder.decoder != AudioDecoderTrack.this.currentDecoder) {
                            AudioDecoderTrack.this.nextDecoder.release();
                            AudioDecoderTrack.this.nextDecoder = null;
                        }
                        createDecoder();
                    } else {
                        createDecoder();
                    }
                }
            }
            AudioDecoderTrack.this.decoderCreateThread = null;
            if (AudioDecoderTrack.this.isReleased) {
                synchronized (AudioDecoderTrack.this.nextDecoderLock) {
                    if (AudioDecoderTrack.this.nextDecoder != null) {
                        AudioDecoderTrack.this.nextDecoder.release();
                        AudioDecoderTrack.this.nextDecoder = null;
                    }
                }
            }
            Logger.d(AudioDecoderTrack.TAG, "AudioDecoderCreateThread finish - " + this.extractor.assetPath);
        }

        private AudioDecoderCreateThread(DecoderAssetTrack decoderAssetTrack, Surface surface, int i16) {
            super("AudioDCreateThread " + decoderAssetTrack.assetPath);
            this.extractor = decoderAssetTrack;
            this.outputSurface = surface;
            this.segmentIndex = i16;
        }
    }

    public static class CacheBuffer {
        private CMTime frameTime;
        private CMTime preFrameTime;
        private CMSampleBuffer sampleBuffer;

        private CacheBuffer() {
        }
    }

    public class DecoderThread extends ReActionHandlerThread {
        private static final String NAME = "AudioDecoderThread";
        private final Object nextFrameDecoderLock;
        private CacheBuffer pcmFrame;

        public DecoderThread() {
            super(NAME);
            this.nextFrameDecoderLock = new Object();
        }

        @Override // com.tencent.tav.decoder.thread.ReActionHandlerThread
        public void doAction() {
            CMSampleBuffer cMSampleBufferDoReadSample;
            synchronized (this.nextFrameDecoderLock) {
                if (this.pcmFrame != null) {
                    if (AudioDecoderTrack.this.lastSampleState.getTime() == CMTime.CMTimeInvalid) {
                        Logger.v(AudioDecoderTrack.TAG, "doAction: CMTime.CMTimeZero");
                        cMSampleBufferDoReadSample = AudioDecoderTrack.this.doReadSample(CMTime.CMTimeZero);
                    } else if (AudioDecoderTrack.this.lastSampleState.getTime().smallThan(CMTime.CMTimeZero)) {
                        cMSampleBufferDoReadSample = null;
                    } else {
                        Logger.v(AudioDecoderTrack.TAG, "doAction: lastSampleTime.add(frameDuration)");
                        AudioDecoderTrack audioDecoderTrack = AudioDecoderTrack.this;
                        cMSampleBufferDoReadSample = audioDecoderTrack.doReadSample(audioDecoderTrack.lastSampleState.getTime().add(AudioDecoderTrack.this.frameDuration));
                    }
                    if (cMSampleBufferDoReadSample != null) {
                        if (cMSampleBufferDoReadSample.getSampleByteBuffer() != null) {
                            Logger.v(AudioDecoderTrack.TAG, "doAction: processFrame [volume " + AudioDecoderTrack.this.volume + "] [_speed " + AudioDecoderTrack.this._speed + "]");
                            cMSampleBufferDoReadSample.setSampleByteBuffer(AudioDecoderTrack.this.processFrame(cMSampleBufferDoReadSample.getSampleByteBuffer(), 1.0f, AudioDecoderTrack.this._speed, AudioDecoderTrack.this.getAudioInfo()));
                            Logger.v(AudioDecoderTrack.TAG, "doAction: processFrame finish [volume " + AudioDecoderTrack.this.volume + "] [_speed " + AudioDecoderTrack.this._speed + "]");
                        }
                        CacheBuffer cacheBuffer = new CacheBuffer();
                        this.pcmFrame = cacheBuffer;
                        cacheBuffer.preFrameTime = AudioDecoderTrack.this.lastSampleState.getTime();
                        this.pcmFrame.frameTime = cMSampleBufferDoReadSample.getTime();
                    }
                }
            }
        }
    }

    public static class DecoderWrapper {
        IDecoder decoder;
        DecoderAssetTrack extractor;
        int segmentIndex;

        private DecoderWrapper() {
            this.segmentIndex = -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void release() {
            Logger.d(AudioDecoderTrack.TAG, "Audio DecoderWrapper release: ");
            try {
                IDecoder iDecoder = this.decoder;
                if (iDecoder != null) {
                    iDecoder.release();
                }
            } catch (Error | Exception unused) {
            }
        }
    }

    public static class ReleaseDecoderThread extends Thread {
        private IDecoder decoder;

        public ReleaseDecoderThread(IDecoder iDecoder) {
            super("ReleaseDecoderThread");
            this.decoder = iDecoder;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            IDecoder iDecoder = this.decoder;
            if (iDecoder != null) {
                iDecoder.release();
            }
        }
    }

    public AudioDecoderTrack() {
        this(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r9.segments.get(r5.segmentIndex) == r10) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        r6.start(r10.getTimeRange(), r10.getDecoderStartTime());
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        r9.nextDecoder = null;
        com.tencent.tav.decoder.logger.Logger.d(com.tencent.tav.decoder.AudioDecoderTrack.TAG, "hint decoder - audio  " + r6.getSourcePath());
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0092, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00da, code lost:
    
        if (r9.segments.get(r5.segmentIndex) == r10) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00dc, code lost:
    
        r6.start(r10.getTimeRange(), r10.getDecoderStartTime());
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e7, code lost:
    
        com.tencent.tav.decoder.logger.Logger.d(com.tencent.tav.decoder.AudioDecoderTrack.TAG, "hint decoder - audio  " + r6.getSourcePath() + ", segmentIndex: " + r9.segmentIndex + ", nextDecoder.segmentIndex: " + r9.nextDecoder.segmentIndex);
        r9.nextDecoder = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x011b, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0195, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0121 A[Catch: all -> 0x0196, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:8:0x0026, B:10:0x002c, B:12:0x0038, B:14:0x004a, B:15:0x004c, B:33:0x0098, B:60:0x0121, B:64:0x0129, B:65:0x0132, B:71:0x015a, B:78:0x0181, B:80:0x0185, B:82:0x018d, B:76:0x017e, B:34:0x0099, B:36:0x00b5, B:38:0x00bd, B:40:0x00c3, B:41:0x00c5, B:59:0x0120, B:16:0x004d, B:18:0x0051, B:20:0x0059, B:22:0x005f, B:24:0x0069, B:25:0x0074, B:26:0x0090, B:29:0x0093, B:42:0x00c6, B:44:0x00ca, B:46:0x00ce, B:48:0x00d2, B:50:0x00dc, B:51:0x00e7, B:52:0x0119, B:55:0x011c, B:73:0x0179), top: B:92:0x0003, inners: #1, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized com.tencent.tav.decoder.IDecoder createDecoder(com.tencent.tav.decoder.DecoderTrackSegment r10, com.tencent.tav.coremedia.CMTime r11) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tav.decoder.AudioDecoderTrack.createDecoder(com.tencent.tav.decoder.DecoderTrackSegment, com.tencent.tav.coremedia.CMTime):com.tencent.tav.decoder.IDecoder");
    }

    private synchronized void createNextDecoder(int i16) {
        ArrayList<DecoderTrackSegment> arrayList = this.segments;
        if (arrayList != null && this.preRead) {
            int i17 = i16 + 1;
            if (i17 >= arrayList.size()) {
                return;
            }
            if (this.decoderCreateThread == null) {
                DecoderAssetTrack videoAsset = this.segments.get(i17).getVideoAsset();
                if (videoAsset != null) {
                    DecoderWrapper decoderWrapper = this.nextDecoder;
                    if (decoderWrapper == null || !isSameExtractor(decoderWrapper.extractor, videoAsset)) {
                        try {
                            AudioDecoderCreateThread audioDecoderCreateThread = new AudioDecoderCreateThread(videoAsset, null, i17);
                            this.decoderCreateThread = audioDecoderCreateThread;
                            audioDecoderCreateThread.start();
                        } catch (Exception e16) {
                            Logger.e(TAG, "createNextDecoder", e16);
                        }
                    }
                } else if (this.nextDecoder != null && i16 >= 0 && i16 < this.segments.size()) {
                    DecoderWrapper decoderWrapper2 = this.nextDecoder;
                    if (decoderWrapper2.segmentIndex != i16) {
                        decoderWrapper2.decoder.start(this.segments.get(i16).getTimeRange());
                        this.nextDecoder.segmentIndex = i16;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CMSampleBuffer doReadSample(CMTime cMTime) {
        synchronized (this) {
            if (this.isReleased) {
                Logger.e(TAG, "doReadSample: has released");
                return new CMSampleBuffer(CMSampleState.fromError(-1L));
            }
            CMSampleState cMSampleStateFromError = CMSampleState.fromError(-1L);
            this.isEmptyFrame = false;
            int i16 = this.segmentIndex;
            if (i16 == -1) {
                Logger.i(TAG, "doReadSample: segmentIndex == -1");
                return this.lastSampleState.getStateCode() < -1 ? new CMSampleBuffer(CMSampleState.fromError(-100L)) : new CMSampleBuffer(CMSampleState.fromError(-1L));
            }
            DecoderTrackSegment decoderTrackSegment = this.segments.get(i16);
            while (true) {
                if (this.currentDecoder == null) {
                    CMTime cMTimeAdd = this.lastSampleState.getTime().add(this.frameDuration);
                    if (this.lastSampleState.isInvalid()) {
                        cMTimeAdd = CMTime.CMTimeZero;
                    }
                    if (cMTimeAdd.smallThan(this.currentSegmentStartTime.add(decoderTrackSegment.getScaledDuration()))) {
                        this.isEmptyFrame = true;
                        Logger.v(TAG, "doReadSample: return emptyBuffer currentDecoder == null");
                        return new CMSampleBuffer(cMTimeAdd, outputBuffer());
                    }
                } else {
                    cMSampleStateFromError = this.lastSampleState.getTime().sub(this.currentSegmentStartTime).multi(this._speed).bigThan(decoderTrackSegment.getScaledDuration().multi(this._speed)) ? CMSampleState.fromError(-1L) : this.currentDecoder.readSample(CMTime.CMTimeInvalid);
                }
                ByteBuffer byteBufferOutputBuffer = null;
                if (cMSampleStateFromError.getStateCode() != -1) {
                    if (cMSampleStateFromError.getStateCode() < 0) {
                        if (cMSampleStateFromError.getStateCode() == -3 || cMSampleStateFromError.getStateCode() == -100) {
                            return new CMSampleBuffer(cMSampleStateFromError);
                        }
                        return new CMSampleBuffer(this.lastSampleState);
                    }
                    CMTime cMTimeDivide = cMSampleStateFromError.getTime().sub(decoderTrackSegment.getDecoderStartTime()).divide(this._speed);
                    if (cMTimeDivide.getTimeUs() > decoderTrackSegment.getScaledDuration().getTimeUs()) {
                        cMTimeDivide = decoderTrackSegment.getScaledDuration();
                    }
                    CMSampleState cMSampleState = new CMSampleState(cMTimeDivide.add(this.currentSegmentStartTime));
                    Logger.v(TAG, "doReadSample: [success] " + cMSampleState);
                    AudioDecoder audioDecoder = this.currentDecoder;
                    if (audioDecoder != null) {
                        byteBufferOutputBuffer = audioDecoder.outputBuffer();
                    }
                    return new CMSampleBuffer(cMSampleState, byteBufferOutputBuffer);
                }
                CMTime cMTimeAdd2 = decoderTrackSegment.getScaledDuration().add(this.currentSegmentStartTime);
                CMTime cMTimeAdd3 = this.lastSampleState.getTime().add(this.frameDuration);
                if (cMTimeAdd2.bigThan(cMTimeAdd3)) {
                    AudioDecoder audioDecoder2 = this.currentDecoder;
                    ByteBuffer emptyAudioBuffer = audioDecoder2 == null ? getEmptyAudioBuffer() : audioDecoder2.outputBuffer();
                    Logger.v(TAG, "doReadSample: finish && !end");
                    if (emptyAudioBuffer == null) {
                        emptyAudioBuffer = getEmptyAudioBuffer();
                    }
                    return new CMSampleBuffer(cMTimeAdd3, emptyAudioBuffer);
                }
                if (!nextSegment(true)) {
                    Logger.v(TAG, "doReadSample: finish && end && next failed");
                    CMSampleState cMSampleStateFromError2 = CMSampleState.fromError(-1L);
                    AudioDecoder audioDecoder3 = this.currentDecoder;
                    if (audioDecoder3 != null) {
                        byteBufferOutputBuffer = audioDecoder3.outputBuffer();
                    }
                    return new CMSampleBuffer(cMSampleStateFromError2, byteBufferOutputBuffer);
                }
                decoderTrackSegment = this.segments.get(this.segmentIndex);
            }
        }
    }

    private int findSegmentIndexAt(CMTime cMTime, boolean z16) {
        boolean z17;
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        Iterator<DecoderTrackSegment> it = this.segments.iterator();
        boolean z18 = false;
        int i16 = 0;
        while (true) {
            z17 = true;
            if (!it.hasNext()) {
                break;
            }
            CMTime scaledDuration = it.next().getScaledDuration();
            if (cMTime.compare(cMTimeAdd) >= 0 && cMTime.smallThan(cMTimeAdd.add(scaledDuration))) {
                z18 = true;
                break;
            }
            cMTimeAdd = cMTimeAdd.add(scaledDuration);
            i16++;
        }
        if (z18 || cMTime != cMTimeAdd || i16 <= 0 || !z16) {
            z17 = z18;
        } else {
            i16--;
        }
        if (z17) {
            return i16;
        }
        return -1;
    }

    private CMTime getSegmentStartTime(int i16) {
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        for (int i17 = 0; i17 < i16; i17++) {
            cMTimeAdd = CMTime.add(cMTimeAdd, this.segments.get(i17).getScaledDuration());
        }
        return cMTimeAdd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSameExtractor(DecoderAssetTrack decoderAssetTrack, DecoderAssetTrack decoderAssetTrack2) {
        String str;
        return (decoderAssetTrack == null || decoderAssetTrack2 == null || (str = decoderAssetTrack.assetPath) == null || !str.equals(decoderAssetTrack2.assetPath)) ? false : true;
    }

    private boolean nextSegment(boolean z16) {
        Logger.d(TAG, "nextSegment:" + z16);
        int i16 = this.segmentIndex + 1;
        this.segmentIndex = i16;
        if (i16 >= this.segments.size()) {
            this.segmentIndex = -1;
            return false;
        }
        CMTime segmentStartTime = getSegmentStartTime(this.segmentIndex);
        this.currentSegmentStartTime = segmentStartTime;
        CMSampleState cMSampleState = new CMSampleState(segmentStartTime);
        this.lastSampleState = cMSampleState;
        if (cMSampleState.getTime().equalsTo(CMTime.CMTimeZero)) {
            this.lastSampleState = new CMSampleState();
        }
        DecoderTrackSegment decoderTrackSegment = this.segments.get(this.segmentIndex);
        if (decoderTrackSegment.getVideoAsset() != null) {
            synchronized (this.currentDecoderLock) {
                AudioDecoder audioDecoder = this.currentDecoder;
                if (audioDecoder != null && audioDecoder.getSourcePath() != null) {
                    new ReleaseDecoderThread(this.currentDecoder).start();
                    this.currentDecoder = null;
                }
            }
            IDecoder iDecoderCreateDecoder = createDecoder(decoderTrackSegment, z16 ? this.segments.get(this.segmentIndex).getDecoderStartTime() : CMTime.CMTimeInvalid);
            synchronized (this.currentDecoderLock) {
                this.currentDecoder = (AudioDecoder) iDecoderCreateDecoder;
                AudioMixer audioMixer = this.audioMixer;
                if (audioMixer != null) {
                    audioMixer.release();
                }
                this.audioMixer = new AudioMixer();
                AudioDecoder audioDecoder2 = this.currentDecoder;
                if (audioDecoder2 != null && audioDecoder2.hasTrack() && z16) {
                    this.currentDecoder.seekTo(decoderTrackSegment.getDecoderStartTime());
                }
            }
        } else {
            Logger.d(TAG, "nextSegment: videoAsset is null");
            synchronized (this.currentDecoderLock) {
                if (this.currentDecoder != null) {
                    new ReleaseDecoderThread(this.currentDecoder).start();
                    this.currentDecoder = null;
                }
            }
        }
        if (decoderTrackSegment.getScaledDuration().getTimeUs() > 0) {
            this._speed = (decoderTrackSegment.getTimeRange().getDurationUs() * 1.0f) / decoderTrackSegment.getScaledDuration().getTimeUs();
        }
        String str = TAG;
        StringBuilder sb6 = new StringBuilder("nextSegment:");
        sb6.append(this.currentDecoder == null);
        sb6.append(" ");
        sb6.append(this._speed);
        Logger.d(str, sb6.toString());
        return true;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void asyncReadNextSample(CMTime cMTime) {
        if (this.decoderThread.pcmFrame == null) {
            synchronized (this.decoderThread) {
                if (this.decoderThread.pcmFrame == null) {
                    this.decoderThread.action();
                }
            }
        }
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void clipRangeAndClearRange(CMTimeRange cMTimeRange) {
        if (cMTimeRange == null || cMTimeRange.getDurationUs() <= 0 || this.segments.size() == 0) {
            return;
        }
        CMTime start = cMTimeRange.getStart();
        CMTime end = cMTimeRange.getEnd();
        CMTime cMTimeDuration = duration();
        clipRangeAndRemoveRange(cMTimeRange);
        if (start.getValue() != 0) {
            this.segments.add(0, new DecoderTrackSegment(new CMTimeRange(CMTime.CMTimeZero, start), (DecoderAssetTrack) null));
        }
        if (end.getTimeUs() < cMTimeDuration.getTimeUs()) {
            this.segments.add(new DecoderTrackSegment(new CMTimeRange(end, new CMTime(cMTimeDuration.getTimeSeconds() - end.getTimeSeconds())), (DecoderAssetTrack) null));
        }
    }

    public void clipRangeAndRemoveRange(CMTimeRange cMTimeRange) {
        if (cMTimeRange == null || cMTimeRange.getDurationUs() <= 0 || this.segments.size() == 0) {
            return;
        }
        CMTime start = cMTimeRange.getStart();
        CMTime end = cMTimeRange.getEnd();
        int iFindSegmentIndexAt = findSegmentIndexAt(start, false);
        if (iFindSegmentIndexAt == -1) {
            return;
        }
        int iFindSegmentIndexAt2 = findSegmentIndexAt(end, false);
        if (iFindSegmentIndexAt2 == -1) {
            iFindSegmentIndexAt2 = this.segments.size() - 1;
        } else if (getSegmentStartTime(iFindSegmentIndexAt2) == end) {
            iFindSegmentIndexAt2--;
        }
        CMTime segmentStartTime = getSegmentStartTime(iFindSegmentIndexAt);
        CMTime segmentStartTime2 = getSegmentStartTime(iFindSegmentIndexAt2);
        DecoderTrackSegment decoderTrackSegment = this.segments.get(iFindSegmentIndexAt);
        DecoderTrackSegment decoderTrackSegment2 = this.segments.get(iFindSegmentIndexAt2);
        CMTime cMTimeSub = cMTimeRange.getEnd().sub(segmentStartTime2);
        decoderTrackSegment2.setTimeRange(new CMTimeRange(decoderTrackSegment2.getTimeRange().getStart(), cMTimeSub.divide((decoderTrackSegment2.getScaledDuration().getTimeUs() * 1.0f) / decoderTrackSegment2.getTimeRange().getDurationUs())));
        decoderTrackSegment2.setScaledDuration(cMTimeSub);
        CMTime cMTimeSub2 = cMTimeRange.getStart().sub(segmentStartTime);
        CMTime cMTimeDivide = cMTimeSub2.divide((decoderTrackSegment.getScaledDuration().getTimeUs() * 1.0f) / decoderTrackSegment.getTimeRange().getDurationUs());
        decoderTrackSegment.setTimeRange(new CMTimeRange(decoderTrackSegment.getTimeRange().getStart().add(cMTimeDivide), decoderTrackSegment.getTimeRange().getDuration().sub(cMTimeDivide)));
        decoderTrackSegment.setScaledDuration(decoderTrackSegment.getScaledDuration().sub(cMTimeSub2));
        for (int size = this.segments.size() - 1; size >= 0; size--) {
            if (size > iFindSegmentIndexAt2 || size < iFindSegmentIndexAt) {
                this.segments.remove(size);
            }
        }
    }

    public CMTime duration() {
        return getSegmentStartTime(this.segments.size());
    }

    public AudioInfo getAudioInfo() {
        AudioDecoder audioDecoder = this.currentDecoder;
        return audioDecoder != null ? audioDecoder.getAudioInfo() : this.audioInfo;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMTime getCurrentSampleTime() {
        return this.lastSampleState.getTime();
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public AverageTimeReporter getDecodePerformance() {
        return null;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMTime getDuration() {
        CMTime cMTime = this.duration;
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        if (cMTime == cMTimeAdd) {
            Iterator<DecoderTrackSegment> it = this.segments.iterator();
            while (it.hasNext()) {
                cMTimeAdd = cMTimeAdd.add(it.next().getScaledDuration());
            }
            this.duration = cMTimeAdd;
        }
        return this.duration;
    }

    public ByteBuffer getEmptyAudioBuffer() {
        if (this.emptyAudioBuffer == null) {
            AudioInfo audioInfo = this.audioInfo;
            long timeUs = ((audioInfo.channelCount * audioInfo.sampleRate) * this.frameDuration.getTimeUs()) / 1000000;
            int i16 = (int) timeUs;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i16 * 2);
            this.emptyAudioBuffer = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            short[] sArr = new short[i16];
            for (int i17 = 0; i17 < timeUs; i17++) {
                sArr[i17] = 0;
            }
            this.emptyAudioBuffer.asShortBuffer().put(sArr, 0, i16);
        }
        this.emptyAudioBuffer.position(0);
        return this.emptyAudioBuffer;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMTime getFrameDuration() {
        return this.frameDuration;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public int getFrameRate() {
        return this.frameRate;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public long getLaggingTime() {
        return 0L;
    }

    public int getTrackID() {
        return this.trackID;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public int getTrackId() {
        return this.trackID;
    }

    public ByteBuffer outputBuffer() {
        if (this.isEmptyFrame) {
            return getEmptyAudioBuffer();
        }
        AudioDecoder audioDecoder = this.currentDecoder;
        if (audioDecoder == null) {
            return null;
        }
        return audioDecoder.outputBuffer();
    }

    public synchronized ByteBuffer processFrame(ByteBuffer byteBuffer, float f16, float f17, AudioInfo audioInfo) {
        if (this.audioMixer.getDestAudioChannelCount() != audioInfo.channelCount) {
            this.audioMixer.release();
            this.audioMixer = new AudioMixer(audioInfo.sampleRate, audioInfo.channelCount);
        }
        return this.audioMixer.processBytes(byteBuffer, f17, f16, 1.0f);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMSampleBuffer readSample() {
        return readSample(CMTime.CMTimeInvalid);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public synchronized void release() {
        Logger.d(TAG, "release: start ");
        this.decoderThread.release();
        this.isReleased = true;
        AudioDecoder audioDecoder = this.currentDecoder;
        if (audioDecoder != null) {
            audioDecoder.release();
            this.currentDecoder = null;
        }
        synchronized (this.nextDecoderLock) {
            DecoderWrapper decoderWrapper = this.nextDecoder;
            if (decoderWrapper != null) {
                decoderWrapper.release();
                this.nextDecoder = null;
            }
        }
        Logger.d(TAG, "release: finish ");
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMSampleBuffer seekTo(CMTime cMTime, boolean z16, boolean z17) {
        Logger.v(TAG, "seekTo:[time " + cMTime + "] [needRead " + z16 + "] [quickSeek " + z17 + "]");
        if (this.isReleased) {
            Logger.e(TAG, "seekTo: [failed] has released");
            return new CMSampleBuffer(CMSampleState.fromError(-1L));
        }
        synchronized (this.decoderThread.nextFrameDecoderLock) {
            this.decoderThread.pcmFrame = null;
        }
        if (!this.started) {
            Logger.w(TAG, "seekTo: [failed] un started, stack = " + Log.getStackTraceString(new RuntimeException()));
            return null;
        }
        int iFindSegmentIndexAt = findSegmentIndexAt(cMTime, true);
        if (iFindSegmentIndexAt == -1) {
            this.segmentIndex = -1;
            Logger.e(TAG, "seekTo: [failed] segmentIndex = -1");
            return null;
        }
        CMTime segmentStartTime = getSegmentStartTime(iFindSegmentIndexAt);
        if (this.segmentIndex != iFindSegmentIndexAt || this.currentDecoder == null) {
            this.segmentIndex = iFindSegmentIndexAt - 1;
            nextSegment(false);
        }
        CMTime cMTimeMulti = cMTime.sub(segmentStartTime).multi(this._speed);
        DecoderTrackSegment decoderTrackSegment = this.segments.get(this.segmentIndex);
        AudioDecoder audioDecoder = this.currentDecoder;
        if (audioDecoder == null) {
            if (cMTime.bigThan(CMTime.CMTimeZero)) {
                this.lastSampleState = new CMSampleState(cMTime);
            } else {
                this.lastSampleState = new CMSampleState();
            }
            Logger.d(TAG, "seekTo: [failed] currentDecoder == null ");
            return null;
        }
        audioDecoder.seekTo(decoderTrackSegment.getDecoderStartTime().add(cMTimeMulti));
        if (cMTime.bigThan(this.frameDuration)) {
            this.lastSampleState = new CMSampleState(cMTime.sub(this.frameDuration));
        } else {
            this.lastSampleState = new CMSampleState(cMTime);
        }
        Logger.v(TAG, "seekTo: [success] [lastSampleState " + this.lastSampleState + "]");
        return null;
    }

    public void setAudioInfo(AudioInfo audioInfo) {
        this.audioInfo = audioInfo.m294clone();
        if (this.emptyAudioBuffer != null) {
            this.emptyAudioBuffer = null;
        }
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setDecodeType(IDecoder.DecodeType decodeType) {
        this.decodeType = decodeType;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setFrameRate(int i16) {
        this.frameDuration = this.frameDuration.divide(i16 / this.frameRate);
        this.frameRate = i16;
    }

    public void setTrackID(int i16) {
        this.trackID = i16;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setTrackSegments(List<DecoderTrackSegment> list) {
        if (this.segments == null) {
            this.segments = new ArrayList<>();
        }
        this.segments.clear();
        this.segments.addAll(list);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setVolume(float f16) {
        this.volume = f16;
    }

    public float speed() {
        return this._speed;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void start() {
        start(null);
    }

    public AudioDecoderTrack(IDecoderFactory iDecoderFactory) {
        this.preRead = false;
        this.frameDuration = new CMTime(92880L, 1000000);
        this.frameRate = 11;
        this.volume = 1.0f;
        this.trackID = -1;
        this.segments = new ArrayList<>();
        this.decodeType = IDecoder.DecodeType.Audio;
        this.segmentIndex = -1;
        CMTime cMTime = CMTime.CMTimeZero;
        this.currentSegmentStartTime = cMTime;
        this.lastSampleState = new CMSampleState();
        this.decoderCreateThread = null;
        this.nextDecoderLock = new Object();
        this.currentDecoderLock = new Object();
        this.isReleased = false;
        this.decoderThread = new DecoderThread();
        this.audioMixer = new AudioMixer();
        this.audioInfo = new AudioInfo();
        this.isEmptyFrame = false;
        this.decodeError = false;
        this.decodeException = null;
        this._speed = 1.0f;
        this.started = false;
        this.duration = cMTime;
        this.decoderFactory = iDecoderFactory;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMSampleBuffer readSample(CMTime cMTime) {
        if (this.isReleased) {
            Logger.e(TAG, "readSample: [error] has released");
            return new CMSampleBuffer(CMSampleState.fromError(-1L));
        }
        if (this.decodeError) {
            return new CMSampleBuffer(CMSampleState.fromExportError(-3L, -202, "", this.decodeException));
        }
        synchronized (this.decoderThread.nextFrameDecoderLock) {
            if (this.decoderThread.pcmFrame != null && this.decoderThread.pcmFrame.frameTime == this.lastSampleState.getTime()) {
                CMSampleBuffer cMSampleBuffer = this.decoderThread.pcmFrame.sampleBuffer;
                this.lastSampleState = new CMSampleState(this.decoderThread.pcmFrame.frameTime);
                createNextDecoder(this.segmentIndex);
                Logger.v(TAG, "readSample: [success] hit asyncRead - " + this.lastSampleState);
                return cMSampleBuffer;
            }
            CMSampleBuffer cMSampleBufferDoReadSample = doReadSample(cMTime);
            if (cMSampleBufferDoReadSample.getSampleByteBuffer() != null) {
                float f16 = this._speed;
                if (f16 > 0.1f && f16 < 16.0f) {
                    cMSampleBufferDoReadSample.setSampleByteBuffer(processFrame(cMSampleBufferDoReadSample.getSampleByteBuffer(), this.volume, this._speed, getAudioInfo()));
                }
            }
            this.lastSampleState = cMSampleBufferDoReadSample.getState();
            createNextDecoder(this.segmentIndex);
            return cMSampleBufferDoReadSample;
        }
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void start(IDecoderTrack.SurfaceCreator surfaceCreator) {
        start(surfaceCreator, null);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void start(IDecoderTrack.SurfaceCreator surfaceCreator, CMTimeRange cMTimeRange) {
        if (this.segments.size() == 0) {
            release();
            return;
        }
        this.isReleased = false;
        this.decoderThread.start();
        this.started = true;
        this.segmentIndex = -1;
        clipRangeAndRemoveRange(cMTimeRange);
        nextSegment(true);
    }
}
