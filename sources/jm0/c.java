package jm0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class c extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MediaFormat mediaFormat, di5.q frameEncodeCallback, di5.a frameEncodeEndCallback) {
        super(mediaFormat, frameEncodeCallback, frameEncodeEndCallback);
        kotlin.jvm.internal.o.g(mediaFormat, "mediaFormat");
        kotlin.jvm.internal.o.g(frameEncodeCallback, "frameEncodeCallback");
        kotlin.jvm.internal.o.g(frameEncodeEndCallback, "frameEncodeEndCallback");
        this.f280949c.x();
    }

    @Override // jm0.a
    public void c(byte[] data, long j16, boolean z16) {
        boolean z17;
        kotlin.jvm.internal.o.g(data, "data");
        try {
            synchronized (this.f280954h) {
                if (this.f280951e) {
                    m2.j("MicroMsg.MediaCodecAACEncoder", "sendDataToEncoder end now", null);
                    return;
                }
                boolean z18 = x8.f182599a;
                this.f280952f = SystemClock.elapsedRealtime();
                m2.j("MicroMsg.MediaCodecAACEncoder", "sendDataToEncoder, pcmData size:" + data.length + ", pts:" + j16 + ", isLast:" + z16, null);
                int iF = this.f280949c.f(100L);
                if (iF < 0) {
                    d();
                }
                if (iF >= 0) {
                    ByteBuffer byteBuffer = this.f280949c.k()[iF];
                    if (byteBuffer != null) {
                        byteBuffer.clear();
                    }
                    if (byteBuffer != null) {
                        byteBuffer.position(0);
                    }
                    if (byteBuffer != null) {
                        byteBuffer.put(data);
                    }
                    if (z16) {
                        m2.j("MicroMsg.MediaCodecAACEncoder", "last, send EOS and try delay stop encoder", null);
                        b();
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        m2.j("MicroMsg.MediaCodecAACEncoder", "EOS received in sendAudioToEncoder", null);
                        this.f280949c.p(iF, 0, data.length, j16, 4);
                    } else {
                        this.f280949c.p(iF, 0, data.length, j16, 0);
                    }
                }
                d();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecAACEncoder", e16, "", new Object[0]);
        }
    }

    public final void d() {
        try {
            synchronized (this.f280954h) {
                try {
                    if (this.f280951e) {
                        m2.j("MicroMsg.MediaCodecAACEncoder", "drainEncoder end now", null);
                        return;
                    }
                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                    while (true) {
                        int iG = this.f280949c.g(bufferInfo, 100L);
                        if (iG == -1) {
                            return;
                        }
                        if (iG == -2) {
                            MediaFormat mediaFormatO = this.f280949c.o();
                            kotlin.jvm.internal.o.f(mediaFormatO, "getOutputFormat(...)");
                            this.f280950d = mediaFormatO;
                            m2.j("MicroMsg.MediaCodecAACEncoder", "dstMediaFormat change: %s", mediaFormatO);
                        } else if (iG < 0) {
                            m2.e("MicroMsg.MediaCodecAACEncoder", "unexpected encoderOutputBufferIndex: %s", Integer.valueOf(iG));
                        } else {
                            if ((bufferInfo.flags & 2) != 0) {
                                bufferInfo.size = 0;
                            }
                            ByteBuffer byteBuffer = this.f280949c.n()[iG];
                            if (byteBuffer == null) {
                                m2.e("MicroMsg.MediaCodecAACEncoder", "ERROR, retrieve encoderOutputBuffer is null!!", null);
                                return;
                            }
                            if (bufferInfo.size > 0) {
                                a(byteBuffer, bufferInfo);
                            }
                            this.f280949c.s(iG, false);
                            if ((bufferInfo.flags & 4) != 0) {
                                m2.j("MicroMsg.MediaCodecAACEncoder", "receive EOS!", null);
                                this.f280949c.y();
                                this.f280949c.q();
                                return;
                            }
                        }
                    }
                } finally {
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecAACEncoder", e16, "drainEncoder error: %s", e16.getMessage());
        }
    }
}
