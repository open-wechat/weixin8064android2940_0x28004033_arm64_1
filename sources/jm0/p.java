package jm0;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.view.Surface;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;
import vn.i1;

/* loaded from: classes13.dex */
public final class p extends b {

    /* renamed from: j, reason: collision with root package name */
    public final String f280989j;

    /* renamed from: k, reason: collision with root package name */
    public final i1 f280990k;

    /* renamed from: l, reason: collision with root package name */
    public long f280991l;

    /* renamed from: m, reason: collision with root package name */
    public final HandlerThread f280992m;

    /* renamed from: n, reason: collision with root package name */
    public final Handler f280993n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(hm0.d videoCodecConfig, di5.l lVar) throws Exception {
        super(videoCodecConfig, lVar);
        kotlin.jvm.internal.o.g(videoCodecConfig, "videoCodecConfig");
        this.f280989j = "MicroMsg.MediaCodecTransEncoderAsync";
        i1 i1VarB = i1.b(videoCodecConfig.f263315h);
        this.f280990k = i1VarB;
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("MediaCodecTransEncoder_encodeThread", 5);
        this.f280992m = handlerThreadA;
        m mVar = new m(this);
        m2.j("MicroMsg.MediaCodecTransEncoderAsync", "MediaCodecTransEncoderAsync start", null);
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(985L, 165L, 1L, false);
        g0Var.idkeyStat(985L, 143L, 1L, false);
        i1VarB.a(videoCodecConfig.b(), null, null, 1);
        if (a3.q() && kotlin.jvm.internal.o.b(j1.u().d().m(y2.USERINFO_LOCAL_SIGHT_REMUX_THROW_ERROR_INT_SYNC, -1), 1)) {
            co.a.makeText(a3.f181960a, "remuxer \u629b\u51fa\u5f02\u5e38", 0).show();
            throw new IllegalStateException("leex test error");
        }
        m2.j("MicroMsg.MediaCodecTransEncoderAsync", "MediaCodecTransEncoderAsync end", null);
        g0Var.idkeyStat(985L, 144L, 1L, false);
        boolean zC = eo.h.c(23);
        MediaCodec mediaCodec = i1VarB.f384831a;
        if (zC) {
            handlerThreadA.start();
            Handler handler = new Handler(handlerThreadA.getLooper());
            this.f280993n = handler;
            mediaCodec.setCallback(mVar, handler);
        } else {
            mediaCodec.setCallback(mVar);
        }
        Surface surfaceE = i1VarB.e();
        kotlin.jvm.internal.o.f(surfaceE, "createInputSurface(...)");
        this.f280956b = surfaceE;
        i1VarB.x();
        if (lVar != null) {
            lVar.invoke(this);
        }
    }

    @Override // jm0.b
    public void a(long j16) {
        if (0 == this.f280991l) {
            boolean z16 = x8.f182599a;
            this.f280991l = SystemClock.elapsedRealtime();
        }
    }

    @Override // jm0.b
    public void b() {
        Handler handler = this.f280993n;
        try {
            if (handler == null) {
                kotlin.jvm.internal.o.o("encodeHandler");
                throw null;
            }
            handler.removeCallbacksAndMessages(null);
            if (handler != null) {
                handler.post(new n(this));
            } else {
                kotlin.jvm.internal.o.o("encodeHandler");
                throw null;
            }
        } catch (Exception e16) {
            m2.n(this.f280989j, e16, "finishEncode " + hashCode() + " \n signalEndOfInputStream error:" + e16.getMessage(), new Object[0]);
        }
    }

    @Override // jm0.b
    public void e() {
        try {
            Handler handler = this.f280993n;
            if (handler != null) {
                handler.post(new o(this));
            } else {
                kotlin.jvm.internal.o.o("encodeHandler");
                throw null;
            }
        } catch (Exception e16) {
            m2.e(this.f280989j, "release encoder error " + e16.getMessage(), null);
        }
    }
}
