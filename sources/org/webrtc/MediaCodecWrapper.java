package org.webrtc;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
interface MediaCodecWrapper {
    void configure(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i16);

    Surface createInputSurface();

    int dequeueInputBuffer(long j16);

    int dequeueOutputBuffer(MediaCodec.BufferInfo bufferInfo, long j16);

    void flush();

    ByteBuffer[] getInputBuffers();

    ByteBuffer[] getOutputBuffers();

    MediaFormat getOutputFormat();

    void queueInputBuffer(int i16, int i17, int i18, long j16, int i19);

    void release();

    void releaseOutputBuffer(int i16, boolean z16);

    void setParameters(Bundle bundle);

    void start();

    void stop();
}
