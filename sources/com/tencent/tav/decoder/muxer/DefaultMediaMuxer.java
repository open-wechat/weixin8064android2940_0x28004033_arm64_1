package com.tencent.tav.decoder.muxer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.tencent.tav.core.ExportConfig;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.logger.Logger;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class DefaultMediaMuxer implements IMediaMuxer {
    private MediaMuxer muxer;
    private final String TAG = "DefaultMediaMuxer";
    private boolean isStarted = false;
    private int videoTrackIndex = -1;
    private int audioTrackIndex = -1;

    public DefaultMediaMuxer(String str, int i16) {
        this.muxer = new MediaMuxer(str, i16);
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public int addTrack(MediaFormat mediaFormat) {
        int iAddTrack = this.muxer.addTrack(mediaFormat);
        if (mediaFormat.containsKey("mime")) {
            String string = mediaFormat.getString("mime");
            Logger.i("DefaultMediaMuxer", "add track mime:" + string);
            if (string.contains("video")) {
                this.videoTrackIndex = iAddTrack;
            } else if (string.contains("audio")) {
                this.audioTrackIndex = iAddTrack;
            }
        }
        return iAddTrack;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public int audioTrackIndex() {
        return this.audioTrackIndex;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void clearResource() {
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public ExportConfig getExportConfig() {
        return null;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public boolean ignoreHeader() {
        return true;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public boolean isMuxerStarted() {
        return this.isStarted;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void prepareParallelSegmentInfo(int i16, CMTimeRange cMTimeRange, CMTimeRange cMTimeRange2) {
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void release() {
        this.muxer.release();
        this.isStarted = false;
        Logger.i("DefaultMediaMuxer", "release muxer");
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void setExportConfig(ExportConfig exportConfig) {
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void start() {
        this.muxer.start();
        this.isStarted = true;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public boolean stop(boolean z16) {
        this.muxer.stop();
        this.isStarted = false;
        Logger.i("DefaultMediaMuxer", "stop muxer");
        return true;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public int videoTrackIndex() {
        return this.videoTrackIndex;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void writeSampleData(int i16, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        this.muxer.writeSampleData(i16, byteBuffer, bufferInfo);
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void writeSampleDataTime(boolean z16, CMTime cMTime) {
    }
}
