package com.tencent.tav.decoder;

import android.media.MediaFormat;
import com.tencent.tav.core.ExportConfig;
import com.tencent.tav.decoder.muxer.IMediaMuxer;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public interface AssetWriterAudioEncoder {
    boolean endWriteAudioSample();

    MediaFormat getEncodeFormat();

    long getEncodePresentationTimeUs();

    boolean isEncodeToEndOfStream();

    boolean prepare(ExportConfig exportConfig, MediaFormat mediaFormat);

    void release();

    void setMediaMuxer(IMediaMuxer iMediaMuxer);

    boolean start();

    void stop();

    boolean writeAudioFrame(boolean z16);

    long writeAudioSample(long j16, ByteBuffer byteBuffer);
}
