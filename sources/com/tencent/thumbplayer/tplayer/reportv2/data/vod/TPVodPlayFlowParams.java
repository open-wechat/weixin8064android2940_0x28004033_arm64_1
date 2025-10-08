package com.tencent.thumbplayer.tplayer.reportv2.data.vod;

import com.tencent.thumbplayer.tplayer.reportv2.data.TPCommonParams;

/* loaded from: classes15.dex */
public class TPVodPlayFlowParams extends TPCommonParams {

    @TPCommonParams.TPReportParam(key = "audiodecoderopenedtimems")
    private long mAudioDecoderOpenedTimeMs;

    @TPCommonParams.TPReportParam(key = "avgstreambitratekbps")
    private long mAvgStreamBitrateKbps;

    @TPCommonParams.TPReportParam(key = "avgvideodecodecosttimems")
    private long mAvgVideoDecodeCostTimeMs;

    @TPCommonParams.TPReportParam(key = "convertdatasourceetimems")
    private long mConvertDataSourceETimeMs;

    @TPCommonParams.TPReportParam(key = "coreapipreparetimems")
    private long mCoreApiPrepareTimeMs;

    @TPCommonParams.TPReportParam(key = "coreschedulingthreadonpreparedtimems")
    private long mCoreSchedulingThreadOnPreparedTimeMs;

    @TPCommonParams.TPReportParam(key = "coreschedulingthreadpreparetimems")
    private long mCoreSchedulingThreadPrepareTimeMs;

    @TPCommonParams.TPReportParam(key = "datatransportcreatetasktimems")
    private long mDTCreateTaskTimeMs;

    @TPCommonParams.TPReportParam(key = "datatransportdataenoughtimems")
    private long mDTDataEnoughTimeMs;

    @TPCommonParams.TPReportParam(key = "datatransportdatarequesttimems")
    private long mDTDataRequestTimeMs;

    @TPCommonParams.TPReportParam(key = "datatransportdataresponsetimems")
    private long mDTDataResponseTimeMs;

    @TPCommonParams.TPReportParam(key = "datatransportgetclipurltimems")
    private long mDTGetClipUrlTimeMs;

    @TPCommonParams.TPReportParam(key = "datatransportm3u8requesttimems")
    private long mDTM3u8RequestTimeMs;

    @TPCommonParams.TPReportParam(key = "datatransportm3u8responsetimems")
    private long mDTM3u8ResponseTimeMs;

    @TPCommonParams.TPReportParam(key = "datatransportsetclipinfotimems")
    private long mDTSetClipInfoTimeMs;

    @TPCommonParams.TPReportParam(key = "demuxeropenfileetimems")
    private long mDemuxerOpenFileEtimems;

    @TPCommonParams.TPReportParam(key = "demuxeropenfilestimems")
    private long mDemuxerOpenFileSTimeMs;

    @TPCommonParams.TPReportParam(key = "demuxerthreadonpreparedtimems")
    private long mDemuxerThreadOnPreparedTimeMs;

    @TPCommonParams.TPReportParam(key = "demuxerthreadpreparetimems")
    private long mDemuxerThreadPrepareTimeMs;

    @TPCommonParams.TPReportParam(key = "firstaudioframerenderetimems")
    private long mFirstAudioFrameRenderETimeMs;

    @TPCommonParams.TPReportParam(key = "firstaudiopacketreadetimems")
    private long mFirstAudioPacketReadETimeMs;

    @TPCommonParams.TPReportParam(key = "firstvideoframerenderetimems")
    private long mFirstVideoFrameRenderETimeMs;

    @TPCommonParams.TPReportParam(key = "firstvideopacketreadetimems")
    private long mFirstVideoPacketReadETimeMs;

    @TPCommonParams.TPReportParam(key = "initfirstclippositionetimems")
    private long mInitFirstClipPositionETimeMs;

    @TPCommonParams.TPReportParam(key = "maxstreambitratekbps")
    private long mMaxStreamBitrateKbps;

    @TPCommonParams.TPReportParam(key = "maxvideodecodecosttimems")
    private long mMaxVideoDecodeCostTimeMs;

    @TPCommonParams.TPReportParam(key = "minstreambitratekbps")
    private long mMinStreamBitrateKbps;

    @TPCommonParams.TPReportParam(key = "minvideodecodecosttimems")
    private long mMinVideoDecodeCostTimeMs;

    @TPCommonParams.TPReportParam(key = "tponpreparedtimems")
    private long mTPOnPreparedTimeMs;

    @TPCommonParams.TPReportParam(key = "tppreparetimems")
    private long mTPPrepareTimeMs;

    @TPCommonParams.TPReportParam(key = "tpsetdatasourcetimems")
    private long mTPSetDataSourceTimeMs;

    @TPCommonParams.TPReportParam(key = "videodecodeframetotalcount")
    private int mVideoDecodeFrameTotalCount;

    @TPCommonParams.TPReportParam(key = "videodecoderopenedtimems")
    private long mVideoDecoderOpenedTimeMs;

    @TPCommonParams.TPReportParam(key = "videorenderframetotalcount")
    private int mVideoRenderFrameTotalCount;

    public long getAudioDecoderOpenedTimeMs() {
        return this.mAudioDecoderOpenedTimeMs;
    }

    public long getAvgStreamBitrateKbps() {
        return this.mAvgStreamBitrateKbps;
    }

    public long getAvgVideoDecodeCostTimeMs() {
        return this.mAvgVideoDecodeCostTimeMs;
    }

    public long getConvertDataSourceETimeMs() {
        return this.mConvertDataSourceETimeMs;
    }

    public long getCoreApiPrepareTimeMs() {
        return this.mCoreApiPrepareTimeMs;
    }

    public long getCoreSchedulingThreadOnPreparedTimeMs() {
        return this.mCoreSchedulingThreadOnPreparedTimeMs;
    }

    public long getCoreSchedulingThreadPrepareTimeMs() {
        return this.mCoreSchedulingThreadPrepareTimeMs;
    }

    public long getDTCreateTaskTimeMs() {
        return this.mDTCreateTaskTimeMs;
    }

    public long getDTDataEnoughTimeMs() {
        return this.mDTDataEnoughTimeMs;
    }

    public long getDTDataRequestTimeMs() {
        return this.mDTDataRequestTimeMs;
    }

    public long getDTDataResponseTimeMs() {
        return this.mDTDataResponseTimeMs;
    }

    public long getDTGetClipUrlTimeMs() {
        return this.mDTGetClipUrlTimeMs;
    }

    public long getDTM3u8RequestTimeMs() {
        return this.mDTM3u8RequestTimeMs;
    }

    public long getDTM3u8ResponseTimeMs() {
        return this.mDTM3u8ResponseTimeMs;
    }

    public long getDTSetClipInfoTimeMs() {
        return this.mDTSetClipInfoTimeMs;
    }

    public long getDemuxerOpenFileEtimems() {
        return this.mDemuxerOpenFileEtimems;
    }

    public long getDemuxerOpenFileSTimeMs() {
        return this.mDemuxerOpenFileSTimeMs;
    }

    public long getDemuxerThreadOnpreparedTimeMs() {
        return this.mDemuxerThreadOnPreparedTimeMs;
    }

    public long getDemuxerThreadPrepareTimeMs() {
        return this.mDemuxerThreadPrepareTimeMs;
    }

    public long getFirstAudioFrameRenderETimeMs() {
        return this.mFirstAudioFrameRenderETimeMs;
    }

    public long getFirstAudioPacketReadETimeMs() {
        return this.mFirstAudioPacketReadETimeMs;
    }

    public long getFirstVideoFrameRenderETimeMs() {
        return this.mFirstVideoFrameRenderETimeMs;
    }

    public long getFirstVideoPacketReadETimeMs() {
        return this.mFirstVideoPacketReadETimeMs;
    }

    public long getInitFirstClipPositionETimeMs() {
        return this.mInitFirstClipPositionETimeMs;
    }

    public long getMaxStreamBitrateKbps() {
        return this.mMaxStreamBitrateKbps;
    }

    public long getMaxVideoDecodeCostTimeMs() {
        return this.mMaxVideoDecodeCostTimeMs;
    }

    public long getMinStreamBitrateKbps() {
        return this.mMinStreamBitrateKbps;
    }

    public long getMinVideoDecodeCostTimeMs() {
        return this.mMinVideoDecodeCostTimeMs;
    }

    public long getTPOnPreparedTimeMs() {
        return this.mTPOnPreparedTimeMs;
    }

    public long getTPPrepareTimeMs() {
        return this.mTPPrepareTimeMs;
    }

    public long getTPSetDataSourceTimeMs() {
        return this.mTPSetDataSourceTimeMs;
    }

    public long getVideoDecodeFrameTotalCount() {
        return this.mVideoDecodeFrameTotalCount;
    }

    public long getVideoDecoderOpenedTimeMs() {
        return this.mVideoDecoderOpenedTimeMs;
    }

    public long getVideoRenderFrameTotalCount() {
        return this.mVideoRenderFrameTotalCount;
    }

    public void setAudioDecoderOpenedTimeMs(long j16) {
        this.mAudioDecoderOpenedTimeMs = j16;
    }

    public void setAvgStreamBitrateKbps(long j16) {
        this.mAvgStreamBitrateKbps = j16;
    }

    public void setAvgVideoDecodeCostTimeMs(long j16) {
        this.mAvgVideoDecodeCostTimeMs = j16;
    }

    public void setConvertDataSourceETimeMs(long j16) {
        this.mConvertDataSourceETimeMs = j16;
    }

    public void setCoreApiPrepareTimeMs(long j16) {
        this.mCoreApiPrepareTimeMs = j16;
    }

    public void setCoreSchedulingThreadOnPreparedTimeMs(long j16) {
        this.mCoreSchedulingThreadOnPreparedTimeMs = j16;
    }

    public void setCoreSchedulingThreadPrepareTimeMs(long j16) {
        this.mCoreSchedulingThreadPrepareTimeMs = j16;
    }

    public void setDTCreateTaskTimeMs(long j16) {
        this.mDTCreateTaskTimeMs = j16;
    }

    public void setDTDataEnoughTimeMs(long j16) {
        this.mDTDataEnoughTimeMs = j16;
    }

    public void setDTDataRequestTimeMs(long j16) {
        this.mDTDataRequestTimeMs = j16;
    }

    public void setDTDataResponseTimeMs(long j16) {
        this.mDTDataResponseTimeMs = j16;
    }

    public void setDTGetClipUrlTimeMs(long j16) {
        this.mDTGetClipUrlTimeMs = j16;
    }

    public void setDTM3u8RequestTimeMs(long j16) {
        this.mDTM3u8RequestTimeMs = j16;
    }

    public void setDTM3u8ResponseTimeMs(long j16) {
        this.mDTM3u8ResponseTimeMs = j16;
    }

    public void setDTSetClipInfoTimeMs(long j16) {
        this.mDTSetClipInfoTimeMs = j16;
    }

    public void setDemuxerOpenFileEtimems(long j16) {
        this.mDemuxerOpenFileEtimems = j16;
    }

    public void setDemuxerOpenFileSTimeMs(long j16) {
        this.mDemuxerOpenFileSTimeMs = j16;
    }

    public void setDemuxerThreadOnPreparedTimeMs(long j16) {
        this.mDemuxerThreadOnPreparedTimeMs = j16;
    }

    public void setDemuxerThreadPrepareTimeMs(long j16) {
        this.mDemuxerThreadPrepareTimeMs = j16;
    }

    public void setFirstAudioFrameRenderETimeMs(long j16) {
        this.mFirstAudioFrameRenderETimeMs = j16;
    }

    public void setFirstAudioPacketReadETimeMs(long j16) {
        this.mFirstAudioPacketReadETimeMs = j16;
    }

    public void setFirstVideoFrameRenderETimeMs(long j16) {
        this.mFirstVideoFrameRenderETimeMs = j16;
    }

    public void setFirstVideoPacketReadETimeMs(long j16) {
        this.mFirstVideoPacketReadETimeMs = j16;
    }

    public void setInitFirstClipPositionETimeMs(long j16) {
        this.mInitFirstClipPositionETimeMs = j16;
    }

    public void setMaxStreamBitrateKbps(long j16) {
        this.mMaxStreamBitrateKbps = j16;
    }

    public void setMaxVideoDecodeCostTimeMs(long j16) {
        this.mMaxVideoDecodeCostTimeMs = j16;
    }

    public void setMinStreamBitrateKbps(long j16) {
        this.mMinStreamBitrateKbps = j16;
    }

    public void setMinVideoDecodeCostTimeMs(long j16) {
        this.mMinVideoDecodeCostTimeMs = j16;
    }

    public void setTPOnPreparedTimeMs(long j16) {
        this.mTPOnPreparedTimeMs = j16;
    }

    public void setTPPrepareTimeMs(long j16) {
        this.mTPPrepareTimeMs = j16;
    }

    public void setTPSetDataSourceTimeMs(long j16) {
        this.mTPSetDataSourceTimeMs = j16;
    }

    public void setVideoDecodeFrameTotalCount(int i16) {
        this.mVideoDecodeFrameTotalCount = i16;
    }

    public void setVideoDecoderOpenedTimeMs(long j16) {
        this.mVideoDecoderOpenedTimeMs = j16;
    }

    public void setVideoRenderFrameTotalCount(int i16) {
        this.mVideoRenderFrameTotalCount = i16;
    }
}
