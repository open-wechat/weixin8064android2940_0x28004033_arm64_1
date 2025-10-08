package im0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import vn.i1;

/* loaded from: classes13.dex */
public final class i extends MediaCodec.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f270898a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f270899b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f270900c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ km0.a f270901d;

    public i(l lVar, String str, long j16, km0.a aVar) {
        this.f270898a = lVar;
        this.f270899b = str;
        this.f270900c = j16;
        this.f270901d = aVar;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec codec, MediaCodec.CodecException e16) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(e16, "e");
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec codec, int i16) {
        long j16;
        int i17;
        km0.a aVar = this.f270901d;
        String str = this.f270899b;
        l lVar = this.f270898a;
        kotlin.jvm.internal.o.g(codec, "codec");
        try {
            m2.j(lVar.f270904u, "onInputBufferAvailable, index:" + i16 + ", audioId:" + str, null);
            boolean z16 = x8.f182599a;
            lVar.f270867n = SystemClock.elapsedRealtime();
            if (i16 < 0) {
                return;
            }
            i1 i1Var = lVar.f270861h;
            ByteBuffer byteBufferJ = i1Var != null ? i1Var.j(i16) : null;
            if (byteBufferJ != null) {
                byteBufferJ.clear();
            }
            if (byteBufferJ == null) {
                return;
            }
            lVar.f270907x = false;
            if (!km0.a.c(aVar, byteBufferJ, 0, 2, null)) {
                m2.j(lVar.f270904u, "read sample end", null);
                lVar.f270907x = true;
            }
            if (lVar.f270907x) {
                j16 = 0;
                i17 = 0;
            } else {
                int i18 = aVar.f291474i;
                byteBufferJ.position(0);
                long jA = aVar.a();
                m2.j(lVar.f270904u, "sampleTime : " + jA + ", sampleSize:" + i18 + ", audioId:" + str, null);
                if (i18 < 0 || jA >= lVar.f270906w * 1000) {
                    lVar.f270907x = true;
                    m2.j(lVar.f270904u, "sawInputEOS, audioId:" + str, null);
                }
                i17 = i18;
                j16 = jA;
            }
            i1 i1Var2 = lVar.f270861h;
            if (i1Var2 != null) {
                i1Var2.p(i16, 0, i17, j16, lVar.f270907x ? 4 : 0);
            }
            if (lVar.f270907x) {
                final di5.a aVar2 = lVar.f270908y;
                x3.l(new Runnable(aVar2) { // from class: im0.j

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ di5.a f270902d;

                    {
                        kotlin.jvm.internal.o.g(aVar2, "function");
                        this.f270902d = aVar2;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f270902d.invoke();
                    }
                });
                x3.i(new Runnable(aVar2) { // from class: im0.j

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ di5.a f270902d;

                    {
                        kotlin.jvm.internal.o.g(aVar2, "function");
                        this.f270902d = aVar2;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f270902d.invoke();
                    }
                }, 3000L);
            }
        } catch (Exception e16) {
            m2.n(lVar.f270904u, e16, "", new Object[0]);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec codec, int i16, MediaCodec.BufferInfo bufferInfo) {
        String str = this.f270899b;
        l lVar = this.f270898a;
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        try {
            m2.j(lVar.f270904u, "onOutputBufferAvailable, index:" + i16 + ", bufferInfo:" + bufferInfo + " size:" + bufferInfo.size + ", audioId:" + str, null);
            if (i16 < 0) {
                i1 i1Var = lVar.f270861h;
                if (i1Var != null) {
                    i1Var.s(i16, false);
                    return;
                }
                return;
            }
            long j16 = bufferInfo.presentationTimeUs;
            m2.j(lVar.f270904u, "presentationTimeUs : " + j16, null);
            long j17 = 1000;
            long j18 = this.f270900c;
            if (j16 < j18 * j17 && (bufferInfo.flags & 4) == 0) {
                i1 i1Var2 = lVar.f270861h;
                if (i1Var2 != null) {
                    i1Var2.s(i16, false);
                }
                m2.j(lVar.f270904u, "decoder pts: " + j16 + ", not reach start: " + (j18 * j17) + ", audioId:" + str, null);
                return;
            }
            if (bufferInfo.size == 0) {
                m2.j(lVar.f270904u, "decode zero size:" + str + ", zeroCount:" + lVar.f270905v, null);
                lVar.f270905v = lVar.f270905v + 1;
                i1 i1Var3 = lVar.f270861h;
                if (i1Var3 != null) {
                    i1Var3.s(i16, false);
                    return;
                }
                return;
            }
            i1 i1Var4 = lVar.f270861h;
            lVar.c(i1Var4 != null ? i1Var4.m(i16) : null, bufferInfo);
            i1 i1Var5 = lVar.f270861h;
            if (i1Var5 != null) {
                i1Var5.s(i16, false);
            }
            long j19 = lVar.f270906w;
            if (j19 * j17 != 1 && j16 >= j19 * j17) {
                m2.e(lVar.f270904u, "exceed endTimeMs, audioId:" + str, null);
                lVar.e();
                return;
            }
            if ((bufferInfo.flags & 4) != 0) {
                m2.j(lVar.f270904u, "receive eos! audioId:" + str, null);
                lVar.e();
            }
        } catch (Exception e16) {
            m2.n(lVar.f270904u, e16, "", new Object[0]);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec codec, MediaFormat format) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(format, "format");
        l lVar = this.f270898a;
        lVar.f270862i = format;
        if (format.containsKey("sample-rate")) {
            MediaFormat mediaFormat = lVar.f270862i;
            int integer = mediaFormat != null ? mediaFormat.getInteger("sample-rate") : 0;
            if (integer > 0) {
                lVar.f270865l = integer;
            }
        }
        m2.j(lVar.f270904u, "onOutputFormatChanged:" + lVar.f270862i + ", aacSampleRate:" + lVar.f270865l + ", audioId:" + this.f270899b, null);
    }
}
