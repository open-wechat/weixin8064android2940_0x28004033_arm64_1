package com.tencent.tav.core.parallel.info;

import com.tencent.tav.core.AVAssetReaderStatus;
import com.tencent.tav.core.AssetParallelSegmentStatus;
import com.tencent.tav.core.AssetWriterStatus;
import com.tencent.tav.core.ExportErrorStatus;
import com.tencent.tav.coremedia.CMTimeRange;
import java.util.Locale;

/* loaded from: classes13.dex */
public class PipelineIndicatorInfo {
    public ExportErrorStatus errorStatus;
    private long exportEndTimeMs;
    private long exportStartTimeMs;
    private int index;
    public CMTimeRange timeRange;
    public int type;
    private int retryCount = 0;
    private AssetParallelSegmentStatus segmentStatus = AssetParallelSegmentStatus.AssetParallelStatusUnknown;
    public AVAssetReaderStatus readerStatus = AVAssetReaderStatus.AssetReaderStatusUnknown;
    public AssetWriterStatus writerStatus = AssetWriterStatus.AssetWriterStatusUnknown;
    private float progress = 0.0f;

    public PipelineIndicatorInfo(int i16, int i17, CMTimeRange cMTimeRange) {
        this.type = i16;
        this.index = i17;
        this.timeRange = cMTimeRange;
    }

    public static PipelineIndicatorInfo getAudioPipelineIndicatorInfo(CMTimeRange cMTimeRange) {
        return new PipelineIndicatorInfo(2, 0, cMTimeRange);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PipelineIndicatorInfo)) {
            return false;
        }
        PipelineIndicatorInfo pipelineIndicatorInfo = (PipelineIndicatorInfo) obj;
        return this.type == pipelineIndicatorInfo.type && this.index == pipelineIndicatorInfo.index;
    }

    public boolean finished() {
        return this.segmentStatus == AssetParallelSegmentStatus.AssetReaderStatusWriteFinish;
    }

    public long getExportCostTimeMs() {
        return this.exportEndTimeMs - this.exportStartTimeMs;
    }

    public int getIndex() {
        return this.index;
    }

    public float getProgress() {
        return this.progress;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public AssetParallelSegmentStatus getSegmentStatus() {
        return this.segmentStatus;
    }

    public void retry() {
        this.retryCount++;
        this.segmentStatus = AssetParallelSegmentStatus.AssetParallelStatusUnknown;
    }

    public void setCurrentTime(long j16) {
        this.progress = (j16 * 1.0f) / this.timeRange.getDurationUs();
    }

    public void setProgress(float f16) {
        this.progress = f16;
    }

    public void setSegmentStatus(AssetParallelSegmentStatus assetParallelSegmentStatus) {
        this.segmentStatus = assetParallelSegmentStatus;
        if (assetParallelSegmentStatus == AssetParallelSegmentStatus.AssetParallelStatusStarted) {
            this.exportStartTimeMs = System.currentTimeMillis();
        } else if (assetParallelSegmentStatus == AssetParallelSegmentStatus.AssetReaderStatusWriteFinish || assetParallelSegmentStatus == AssetParallelSegmentStatus.AssetParallelStatusFailed || assetParallelSegmentStatus == AssetParallelSegmentStatus.AssetExportStatusCompleted || assetParallelSegmentStatus == AssetParallelSegmentStatus.AssetParallelStatusCancelled) {
            this.exportEndTimeMs = System.currentTimeMillis();
        }
    }

    public void setTimeRange(CMTimeRange cMTimeRange) {
        this.timeRange = cMTimeRange;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "index:%d type:%d status:%s timeRange:%s", Integer.valueOf(this.index), Integer.valueOf(this.type), this.segmentStatus, this.timeRange);
    }

    public boolean unKnown() {
        return this.segmentStatus == AssetParallelSegmentStatus.AssetParallelStatusUnknown;
    }
}
