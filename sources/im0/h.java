package im0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import vn.i1;

/* loaded from: classes13.dex */
public final class h extends f {

    /* renamed from: u */
    public boolean f270897u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(km0.a mediaExtractorWrapper, String audioId, long j16, long j17, di5.p pVar, di5.a aVar) {
        super(mediaExtractorWrapper, audioId, j16, j17, pVar, aVar);
        kotlin.jvm.internal.o.g(mediaExtractorWrapper, "mediaExtractorWrapper");
        kotlin.jvm.internal.o.g(audioId, "audioId");
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00e2 A[Catch: Exception -> 0x00ed, TryCatch #0 {Exception -> 0x00ed, blocks: (B:94:0x0015, B:95:0x0017, B:99:0x0024, B:100:0x0025, B:102:0x0029, B:104:0x0039, B:107:0x003f, B:109:0x005e, B:110:0x0061, B:112:0x0065, B:114:0x0073, B:116:0x007c, B:119:0x0088, B:121:0x008c, B:124:0x0092, B:125:0x0095, B:127:0x0099, B:129:0x00a0, B:131:0x00bb, B:140:0x00dc, B:142:0x00e2, B:143:0x00e5, B:133:0x00c5, B:145:0x00eb, B:146:0x00ec, B:96:0x0018, B:98:0x001d), top: B:151:0x0015, inners: #1 }] */
    @Override // im0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: im0.h.d():void");
    }

    public final void f() {
        try {
            synchronized (this.f270866m) {
                try {
                    if (this.f270863j) {
                        m2.j("MicroMsg.MediaCodecAACDecoder", "drainDecoder, decoder is stop", null);
                        return;
                    }
                    i1 i1Var = this.f270861h;
                    if (i1Var != null) {
                        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                        this.f270869p = bufferInfo;
                        int iG = i1Var.g(bufferInfo, 60000L);
                        do {
                            if (iG == -2) {
                                MediaFormat mediaFormatO = i1Var.o();
                                this.f270862i = mediaFormatO;
                                if (mediaFormatO != null && mediaFormatO.containsKey("sample-rate")) {
                                    MediaFormat mediaFormat = this.f270862i;
                                    int integer = mediaFormat != null ? mediaFormat.getInteger("sample-rate") : 0;
                                    if (integer > 0) {
                                        this.f270865l = integer;
                                    }
                                }
                                m2.j("MicroMsg.MediaCodecAACDecoder", "onOutputFormatChanged:" + this.f270862i + ", aacSampleRate:" + this.f270865l + ", audioId:" + this.f270855b, null);
                            } else if (iG >= 0) {
                                ByteBuffer byteBuffer = i1Var.n()[iG];
                                if (byteBuffer == null) {
                                    m2.e("MicroMsg.MediaCodecAACDecoder", "ERROR, retrieve decoderOutputBuffer is null!!", null);
                                    return;
                                }
                                long j16 = this.f270869p.presentationTimeUs;
                                m2.j("MicroMsg.MediaCodecAACDecoder", "presentationTimeUs : " + j16, null);
                                long j17 = (long) 1000;
                                if (j16 < this.f270856c * j17 && (this.f270869p.flags & 4) == 0) {
                                    i1Var.s(iG, false);
                                    m2.j("MicroMsg.MediaCodecAACDecoder", "decoder pts: " + j16 + ", not reach start: " + (this.f270856c * j17), null);
                                    return;
                                }
                                MediaCodec.BufferInfo bufferInfo2 = this.f270869p;
                                if (bufferInfo2.size > 0) {
                                    c(byteBuffer, bufferInfo2);
                                }
                                i1Var.s(iG, false);
                                long j18 = this.f270857d;
                                if (j18 * j17 != 1 && j16 >= j18 * j17) {
                                    m2.e("MicroMsg.MediaCodecAACDecoder", "exceed endTimeMs", null);
                                    e();
                                    return;
                                } else if ((this.f270869p.flags & 4) != 0) {
                                    m2.j("MicroMsg.MediaCodecAACDecoder", "receive EOS!", null);
                                    e();
                                    return;
                                }
                            }
                            iG = i1Var.g(this.f270869p, 60000L);
                        } while (iG >= 0);
                    }
                } finally {
                }
            }
        } catch (Exception e16) {
            this.f270897u = true;
            m2.n("MicroMsg.MediaCodecAACDecoder", e16, "", new Object[0]);
        }
    }
}
