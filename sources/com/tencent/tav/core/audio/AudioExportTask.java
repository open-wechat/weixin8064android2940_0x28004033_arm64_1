package com.tencent.tav.core.audio;

import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.IDecoderTrack;
import com.tencent.tav.decoder.logger.Logger;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* loaded from: classes13.dex */
public class AudioExportTask implements IAudioExportTask {
    private static final String TAG = "AudioEncoderTask";
    private IAudioSource<? extends IDecoderTrack> mAsset;
    private ExportCallback mCallback;
    private String mOutSavePath;
    private int mSegmentCount = 0;
    private String mSessionId = new Random().nextLong() + "";
    private List<AudioExportRunner> mEncoderList = new ArrayList();
    private HashMap<Integer, SegmentStatus> mProgressMap = new HashMap<>();

    /* renamed from: com.tencent.tav.core.audio.AudioExportTask$1 */
    public class AnonymousClass1 implements ExportCallback {
        final /* synthetic */ int val$index;

        public AnonymousClass1(int i16) {
            i = i16;
        }

        @Override // com.tencent.tav.core.audio.ExportCallback
        public void onProgress(int i16, float f16) {
            synchronized (AudioExportTask.this) {
                AudioExportTask.this.createOrUpdateSegmentStatus(i, i16, f16);
                AudioExportTask.this.notifyProgressAndStatusUpdate();
            }
        }
    }

    public static class SegmentStatus {
        private float mProgress;
        private int mStatus;
        private CMTimeRange mTimeRange;

        public SegmentStatus(int i16, float f16) {
            this.mStatus = i16;
            this.mProgress = f16;
        }

        public CMTimeRange getTimeRange() {
            return this.mTimeRange;
        }

        public void setTimeRange(CMTimeRange cMTimeRange) {
            this.mTimeRange = cMTimeRange;
        }
    }

    public AudioExportTask(IAudioSource<? extends IDecoderTrack> iAudioSource, String str) {
        this.mAsset = iAudioSource;
        this.mOutSavePath = str;
    }

    public SegmentStatus createOrUpdateSegmentStatus(int i16, int i17, float f16) {
        Logger.d(TAG, "createOrUpdateSegmentStatus index = " + i16 + " mStatus = " + i17 + " mProgress = " + f16);
        if (!this.mProgressMap.containsKey(Integer.valueOf(i16))) {
            SegmentStatus segmentStatus = new SegmentStatus(i17, f16);
            this.mProgressMap.put(Integer.valueOf(i16), segmentStatus);
            return segmentStatus;
        }
        SegmentStatus segmentStatus2 = this.mProgressMap.get(Integer.valueOf(i16));
        segmentStatus2.mProgress = f16;
        segmentStatus2.mStatus = i17;
        return segmentStatus2;
    }

    private SegmentStatus createSegmentStatus(int i16, CMTimeRange cMTimeRange) {
        SegmentStatus segmentStatus = new SegmentStatus(0, 0.0f);
        segmentStatus.mTimeRange = cMTimeRange;
        this.mProgressMap.put(Integer.valueOf(i16), segmentStatus);
        return segmentStatus;
    }

    private void exportAudio(CMTimeRange cMTimeRange, int i16) {
        Logger.d(TAG, "exportAudio timeRange = " + cMTimeRange + " index = " + i16);
        AudioExportRunner audioExportRunner = new AudioExportRunner(this.mAsset, cMTimeRange);
        audioExportRunner.setSavePath(EncoderUtils.getAudioOutSaveFilePath(this.mOutSavePath, i16, this.mSessionId));
        audioExportRunner.setCallback(new ExportCallback() { // from class: com.tencent.tav.core.audio.AudioExportTask.1
            final /* synthetic */ int val$index;

            public AnonymousClass1(int i162) {
                i = i162;
            }

            @Override // com.tencent.tav.core.audio.ExportCallback
            public void onProgress(int i162, float f16) {
                synchronized (AudioExportTask.this) {
                    AudioExportTask.this.createOrUpdateSegmentStatus(i, i162, f16);
                    AudioExportTask.this.notifyProgressAndStatusUpdate();
                }
            }
        });
        try {
            audioExportRunner.prepare();
            audioExportRunner.start();
            this.mEncoderList.add(audioExportRunner);
        } catch (IOException unused) {
        }
    }

    public void notifyProgressAndStatusUpdate() {
        if (this.mProgressMap.size() == 0) {
            return;
        }
        float f16 = this.mSegmentCount;
        float f17 = 0.0f;
        int i16 = 0;
        for (Map.Entry<Integer, SegmentStatus> entry : this.mProgressMap.entrySet()) {
            f17 += entry.getValue().mProgress;
            i16 |= entry.getValue().mStatus;
        }
        float f18 = f17 / f16;
        Logger.i(TAG, " mStatus = " + i16 + " mProgress = " + f18);
        if (i16 == 255) {
            onProgress(255, f18);
            EncoderUtils.deleteAllTmpFiles(this.mOutSavePath, this.mSegmentCount, this.mSessionId);
            new File(this.mOutSavePath).delete();
            return;
        }
        if (i16 >= 4) {
            onProgress(4, f18);
            EncoderUtils.deleteAllTmpFiles(this.mOutSavePath, this.mSegmentCount, this.mSessionId);
            new File(this.mOutSavePath).delete();
        } else {
            if (i16 == 2) {
                if (EncoderUtils.mergeAllFiles(this.mOutSavePath, this.mSegmentCount, this.mSessionId)) {
                    onProgress(2, 1.0f);
                } else {
                    onProgress(255, 1.0f);
                }
                EncoderUtils.deleteAllTmpFiles(this.mOutSavePath, this.mSegmentCount, this.mSessionId);
                return;
            }
            if (i16 >= 1) {
                onProgress(1, f18);
            } else {
                onProgress(0, f18);
            }
        }
    }

    private void onProgress(int i16, float f16) {
        ExportCallback exportCallback = this.mCallback;
        if (exportCallback != null) {
            exportCallback.onProgress(i16, f16);
        }
    }

    @Override // com.tencent.tav.core.audio.IAudioExportTask
    public void cancel() {
        Iterator<AudioExportRunner> it = this.mEncoderList.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    public CMTime getDuration() {
        IAudioSource<? extends IDecoderTrack> iAudioSource = this.mAsset;
        return iAudioSource != null ? iAudioSource.getDuration() : CMTime.CMTimeZero;
    }

    @Override // com.tencent.tav.core.audio.IAudioExportTask
    public void setExportCallback(ExportCallback exportCallback) {
        this.mCallback = exportCallback;
    }

    @Override // com.tencent.tav.core.audio.IAudioExportTask
    public void start() {
        this.mProgressMap.clear();
        this.mEncoderList.clear();
        long timeUs = getDuration().getTimeUs();
        long j16 = AudioExportSession.SEGMENT_DURATION_US;
        this.mSessionId = System.currentTimeMillis() + "";
        this.mSegmentCount = (int) (((timeUs + j16) - 1) / j16);
        long j17 = 0;
        int i16 = 0;
        int i17 = 1;
        while (i16 < this.mSegmentCount) {
            long j18 = j17 + j16;
            createSegmentStatus(i17, new CMTimeRange(CMTime.fromUs(j17), CMTime.fromUs(j18 > timeUs ? timeUs - j17 : j16)));
            i17++;
            i16++;
            j17 = j18;
        }
        Iterator<Map.Entry<Integer, SegmentStatus>> it = this.mProgressMap.entrySet().iterator();
        int i18 = 1;
        while (it.hasNext()) {
            exportAudio(it.next().getValue().mTimeRange, i18);
            i18++;
        }
    }

    public AudioExportTask(String str) {
        this.mOutSavePath = str;
    }
}
