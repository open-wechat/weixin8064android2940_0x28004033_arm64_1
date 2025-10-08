package ou;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

@cv4.b
/* loaded from: classes8.dex */
public final class v0 extends o0 implements nu.i {

    /* renamed from: q, reason: collision with root package name */
    public final String f322450q = "MagicEcsTimeline";

    @Override // ou.o0
    public lk0.a0 Ba() {
        return ((j1) ((nu.j) bv4.n0.c(nu.j.class))).da();
    }

    @Override // ou.o0
    public boolean Fa() {
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_magic_brandservice, 1) == 1;
        m2.j("MagicEcsTLFeatureService", "openBrandServiceCard " + z16, null);
        return z16;
    }

    @Override // ou.o0
    public boolean Ia() {
        gu.f0 f0Var = gu.f0.f255902a;
        return gu.f0.f255904c;
    }

    @Override // ou.o0
    public void Ka(String eventName) {
        kotlin.jvm.internal.o.g(eventName, "eventName");
        m2.j("MagicEcsTLFeatureService", "notifyStateChange eventName:".concat(eventName), null);
        super.Ka(eventName);
    }

    @Override // ou.o0
    public void Ma() {
        synchronized (this) {
        }
        ((j1) ((nu.j) bv4.n0.c(nu.j.class))).da().g("notifyBizRecreate", null, lk0.u.f298573d);
    }

    @Override // ou.o0
    public boolean Pa() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_magic_brandservice_preinit_num, 1) == 1;
    }

    @Override // ou.o0
    public synchronized c0 ga(int i16) {
        s0 s0Var;
        mu.h hVarDa = ((j1) ((nu.j) bv4.n0.c(nu.j.class))).da();
        s0Var = new s0(hVarDa);
        s0Var.B = new u0(this);
        s0Var.f327894q = hVarDa;
        s0Var.P();
        ((rd5.t0) rd5.t0.f344539d).p(m0.f322412d);
        return s0Var;
    }

    @Override // ou.o0
    public synchronized void ma(int i16) {
        m2.j("MagicEcsTLFeatureService", "destroyBrandServiceBiz", null);
        super.ma(i16);
    }

    @Override // ou.o0, bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MagicEcsTLFeatureService", "onAccountReleased", null);
        super.onAccountReleased(context);
    }

    @Override // ou.o0
    public String sa() {
        return "MagicEcsTLFeatureService";
    }

    @Override // ou.o0
    public String ya() {
        return this.f322450q;
    }
}
