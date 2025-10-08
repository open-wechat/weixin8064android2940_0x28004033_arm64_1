package jm0;

import android.media.MediaCodec;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.view.Surface;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.nio.ByteBuffer;
import rg0.j1;
import vn.i1;

/* loaded from: classes13.dex */
public final class l extends b {

    /* renamed from: j, reason: collision with root package name */
    public final String f280978j;

    /* renamed from: k, reason: collision with root package name */
    public final i1 f280979k;

    /* renamed from: l, reason: collision with root package name */
    public final long f280980l;

    /* renamed from: m, reason: collision with root package name */
    public final MediaCodec.BufferInfo f280981m;

    /* renamed from: n, reason: collision with root package name */
    public final HandlerThread f280982n;

    /* renamed from: o, reason: collision with root package name */
    public final q3 f280983o;

    /* renamed from: p, reason: collision with root package name */
    public long f280984p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f280985q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(hm0.d videoCodecConfig, di5.l lVar) throws Exception {
        super(videoCodecConfig, lVar);
        kotlin.jvm.internal.o.g(videoCodecConfig, "videoCodecConfig");
        this.f280978j = "MicroMsg.MediaCodecTransEncoder";
        this.f280980l = 50000L;
        this.f280981m = new MediaCodec.BufferInfo();
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("MediaCodecTransEncoder_encodeThread", 0);
        this.f280982n = handlerThreadA;
        g0.INSTANCE.idkeyStat(985L, 163L, 1L, false);
        m2.j("MicroMsg.MediaCodecTransEncoder", "create mp4encoder " + hashCode(), null);
        i1 i1VarB = i1.b(videoCodecConfig.f263315h);
        this.f280979k = i1VarB;
        i1VarB.a(videoCodecConfig.b(), null, null, 1);
        if (a3.q() && kotlin.jvm.internal.o.b(j1.u().d().m(y2.USERINFO_LOCAL_SIGHT_RECORD_THROW_ERROR_INT_SYNC, -1), 1)) {
            co.a.makeText(a3.f181960a, "remuxer \u629b\u51fa\u5f02\u5e38", 0).show();
            throw new IllegalStateException("leex test error");
        }
        Surface surfaceE = i1VarB.e();
        kotlin.jvm.internal.o.f(surfaceE, "createInputSurface(...)");
        this.f280956b = surfaceE;
        i1VarB.x();
        handlerThreadA.start();
        this.f280983o = new q3(handlerThreadA.getLooper());
        m2.j("MicroMsg.MediaCodecTransEncoder", "create mp4encoder finish " + hashCode(), null);
        if (lVar != null) {
            lVar.invoke(this);
        }
    }

    public static final void f(l lVar) {
        lVar.getClass();
        try {
            int iG = lVar.f280979k.g(lVar.f280981m, lVar.f280980l);
            m2.j(lVar.f280978j, "drainEncoder  outputBufferIndex : " + iG, null);
            int i16 = 0;
            while (true) {
                if (iG == -1) {
                    m2.j(lVar.f280978j, "outputBuffer try again later", null);
                } else if (iG == -2) {
                    m2.j(lVar.f280978j, "encoder output format changed " + lVar.f280979k.o(), null);
                } else if (iG != -3) {
                    if (iG < 0) {
                        m2.e(lVar.f280978j, "outputBufferIndex " + iG + ", ignore", null);
                    } else {
                        ByteBuffer[] byteBufferArrN = lVar.f280979k.n();
                        String str = lVar.f280978j;
                        ByteBuffer byteBuffer = byteBufferArrN[iG];
                        if (byteBuffer == null) {
                            throw new RuntimeException("encoderOutputBuffer " + iG + " was null");
                        }
                        if ((lVar.f280981m.flags & 2) != 0) {
                            m2.j(str, "codec config!", null);
                        }
                        m2.j(lVar.f280978j, "bufferInfo.flags : " + (lVar.f280981m.flags & 4), null);
                        MediaCodec.BufferInfo bufferInfo = lVar.f280981m;
                        if (bufferInfo.size != 0) {
                            byteBuffer.position(bufferInfo.offset);
                            MediaCodec.BufferInfo bufferInfo2 = lVar.f280981m;
                            byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                            lVar.d(byteBuffer, lVar.f280981m);
                            lVar.f280979k.s(iG, true);
                        } else if ((bufferInfo.flags & 4) != 0) {
                            lVar.f280985q = true;
                            m2.j(lVar.f280978j, "encode end of stream", null);
                            lVar.e();
                            break;
                        }
                    }
                }
                iG = lVar.f280979k.g(lVar.f280981m, lVar.f280980l);
                m2.j(lVar.f280978j, "dequeueOutputBuffer start  outputBufferIndex:" + iG + "  timeout:" + i16 + "  " + lVar.hashCode(), null);
                i16 = iG < 0 ? i16 + 1 : 0;
                if (iG < 0 && i16 >= 3) {
                    break;
                }
            }
            if (!lVar.f280961g || i16 < 3) {
                return;
            }
            m2.j(lVar.f280978j, "isFinishEncode && timeout >= 3", null);
            lVar.e();
        } catch (Exception e16) {
            m2.n(lVar.f280978j, e16, "drainEncoder error " + lVar.hashCode() + ", \n " + e16.getMessage(), new Object[0]);
            if (lVar.f280960f) {
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxEncodeFrameFailed", null);
                g0.INSTANCE.B(986L, 77L, 1L);
            }
        }
    }

    @Override // jm0.b
    public void a(long j16) {
        if (0 == this.f280984p) {
            boolean z16 = x8.f182599a;
            this.f280984p = SystemClock.elapsedRealtime();
        }
        this.f280983o.post(new i(this));
    }

    @Override // jm0.b
    public void b() {
        if (this.f280985q) {
            m2.e(this.f280978j, "has received eos", null);
            return;
        }
        q3 q3Var = this.f280983o;
        q3Var.removeCallbacksAndMessages(null);
        q3Var.post(new j(this));
    }

    @Override // jm0.b
    public void e() {
        m2.j(this.f280978j, "try to release " + hashCode(), null);
        this.f280983o.post(new k(this));
    }

    public final void finalize() {
        m2.j(this.f280978j, "finalize", null);
        if (this.f280962h) {
            return;
        }
        this.f280979k.q();
    }
}
