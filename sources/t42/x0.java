package t42;

import com.tencent.mm.plugin.finder.video.FinderHorizontalLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import java.lang.reflect.Proxy;
import wq4.q04;
import xm2.ha;
import xm2.u8;

/* loaded from: classes2.dex */
public final class x0 implements u8 {

    /* renamed from: d */
    public final /* synthetic */ u8 f361360d;

    /* renamed from: e */
    public final /* synthetic */ f1 f361361e;

    /* renamed from: f */
    public final /* synthetic */ sf2.b f361362f;

    public x0(f1 f1Var, sf2.b bVar) throws IllegalArgumentException {
        this.f361361e = f1Var;
        this.f361362f = bVar;
        if (!u8.class.isInterface()) {
            throw new IllegalArgumentException("T must be an interface".toString());
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(u8.class.getClassLoader(), new Class[]{u8.class}, ah0.v.f3297b);
        if (objNewProxyInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.FinderVideoPlayLifecycle");
        }
        this.f361360d = (u8) objNewProxyInstance;
    }

    @Override // xm2.pa
    public void A(ha haVar, b74.a aVar) {
        this.f361360d.A(haVar, aVar);
    }

    @Override // xm2.pa
    public void C(q04 q04Var, long j16) {
        this.f361360d.C(q04Var, j16);
    }

    @Override // xm2.pa
    public void E(q04 q04Var) {
        this.f361360d.E(q04Var);
    }

    @Override // xm2.pa
    public void G(q04 q04Var, b74.a aVar) {
        this.f361360d.G(q04Var, aVar);
    }

    @Override // xm2.pa
    public void H(q04 q04Var, long j16, aq2.a aVar) {
        this.f361360d.H(q04Var, j16, aVar);
    }

    @Override // xm2.pa
    public void b(float f16) {
        this.f361360d.b(f16);
    }

    @Override // xm2.u8
    public void c(b74.i data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f361360d.c(data);
    }

    @Override // xm2.pa
    public void d(q04 q04Var) {
        this.f361360d.d(q04Var);
    }

    @Override // xm2.pa
    public void g(q04 q04Var, ha haVar, int i16, b74.d dVar) {
        this.f361360d.g(q04Var, haVar, i16, dVar);
    }

    @Override // xm2.u8
    public void i(b74.c data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f361360d.i(data);
    }

    @Override // xm2.pa
    public void j(q04 q04Var, b74.s sVar) {
        this.f361360d.j(q04Var, sVar);
    }

    @Override // xm2.pa
    public void p(q04 q04Var, ha haVar, int i16) {
        this.f361360d.p(q04Var, haVar, i16);
    }

    @Override // xm2.pa
    public void s(q04 q04Var, long j16, long j17) {
        f1 f1Var = this.f361361e;
        FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar = f1Var.T;
        if (finderHorizontalLongVideoPlayerSeekBar != null) {
            finderHorizontalLongVideoPlayerSeekBar.B(j16);
        }
        f1Var.f360897r1 = j16;
        f1Var.f360896q1 = j17;
    }

    @Override // xm2.pa
    public void t(q04 q04Var, ha haVar, int i16) {
        this.f361360d.t(q04Var, haVar, i16);
    }

    @Override // xm2.pa
    public void u(long j16, long j17, int i16, int i17, long j18, int i18, float f16, String specFormat) {
        kotlin.jvm.internal.o.g(specFormat, "specFormat");
        this.f361360d.u(j16, j17, i16, i17, j18, i18, f16, specFormat);
    }

    @Override // xm2.u8
    public void w(b74.p data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f361360d.w(data);
    }

    @Override // xm2.pa
    public void x(q04 q04Var) {
        FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar;
        Long l16;
        Long l17;
        sf2.b bVar = this.f361362f;
        long jLongValue = (bVar == null || (l17 = bVar.f355266d) == null) ? 0L : l17.longValue();
        boolean z16 = false;
        f1 f1Var = this.f361361e;
        if (jLongValue > 0) {
            FinderThumbPlayerProxy finderThumbPlayerProxy = f1Var.f360900w;
            if (finderThumbPlayerProxy != null) {
                finderThumbPlayerProxy.b0((bVar == null || (l16 = bVar.f355266d) == null) ? 0L : l16.longValue(), false, 3);
            }
            if (bVar != null) {
                bVar.f355266d = 0L;
            }
        }
        long j16 = q04Var != null ? q04Var.getLong(24) : 0L;
        FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar2 = f1Var.T;
        if (finderHorizontalLongVideoPlayerSeekBar2 != null && finderHorizontalLongVideoPlayerSeekBar2.getV() == j16) {
            z16 = true;
        }
        if (z16 || (finderHorizontalLongVideoPlayerSeekBar = f1Var.T) == null) {
            return;
        }
        finderHorizontalLongVideoPlayerSeekBar.setVideoTotalTimeMs(q04Var != null ? q04Var.getLong(24) : 0L);
    }

    @Override // xm2.pa
    public void y(q04 q04Var, int i16, int i17, b74.q qVar) {
        this.f361360d.y(q04Var, i16, i17, qVar);
    }
}
