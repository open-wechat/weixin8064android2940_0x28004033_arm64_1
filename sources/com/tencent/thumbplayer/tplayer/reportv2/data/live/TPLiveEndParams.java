package com.tencent.thumbplayer.tplayer.reportv2.data.live;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.thumbplayer.tplayer.reportv2.data.TPCommonParams;

/* loaded from: classes15.dex */
public class TPLiveEndParams extends TPCommonParams {

    @TPCommonParams.TPReportParam(key = "retentiondurationms")
    private long mRetentionDurationMs = -1;

    @TPCommonParams.TPReportParam(key = TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE)
    private int mErrorCode = -1;

    @TPCommonParams.TPReportParam(key = "videodecodertype")
    private int mVideoDecoderType = -1;

    @TPCommonParams.TPReportParam(key = "audiodecodertype")
    private int mAudioDecoderType = -1;

    @TPCommonParams.TPReportParam(key = "demuxertype")
    private int mDemuxerType = -1;

    @TPCommonParams.TPReportParam(key = "videorendertype")
    private int mVideoRenderType = -1;

    @TPCommonParams.TPReportParam(key = "audiorendertype")
    private int mAudioRenderType = -1;

    public int getAudioDecoderType() {
        return this.mAudioDecoderType;
    }

    public int getAudioRenderType() {
        return this.mAudioRenderType;
    }

    public int getDemuxerType() {
        return this.mDemuxerType;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public long getRetentionDurationMs() {
        return this.mRetentionDurationMs;
    }

    public int getVideoDecoderType() {
        return this.mVideoDecoderType;
    }

    public int getVideoRenderType() {
        return this.mVideoRenderType;
    }

    public void setAudioDecoderType(int i16) {
        this.mAudioDecoderType = i16;
    }

    public void setAudioRenderType(int i16) {
        this.mAudioRenderType = i16;
    }

    public void setDemuxerType(int i16) {
        this.mDemuxerType = i16;
    }

    public void setErrorCode(int i16) {
        this.mErrorCode = i16;
    }

    public void setRetentionDurationMs(long j16) {
        this.mRetentionDurationMs = j16;
    }

    public void setVideoDecoderType(int i16) {
        this.mVideoDecoderType = i16;
    }

    public void setVideoRenderType(int i16) {
        this.mVideoRenderType = i16;
    }
}
