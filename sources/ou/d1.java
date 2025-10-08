package ou;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import cv.l1;

@cv4.b
/* loaded from: classes8.dex */
public final class d1 extends o0 implements ey.n {

    /* renamed from: q, reason: collision with root package name */
    public final String f322377q = "MagicEcsTimelineSubscribe";

    @Override // ou.o0
    public lk0.a0 Ba() {
        return ((j1) ((nu.j) bv4.n0.c(nu.j.class))).fa();
    }

    @Override // ou.o0
    public boolean Fa() {
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_magic_brandservice, 1) == 1;
        m2.j("MagicEcsTLFeatureService", "openBrandServiceCard " + z16, null);
        return z16;
    }

    @Override // ou.o0
    public boolean Ia() {
        l1 l1Var = l1.f206256a;
        return l1.f206258c;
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

    public boolean Sa() {
        oh5.g gVar = lu.e.f300530a;
        return ((Boolean) ((oh5.n) lu.e.f300531b).getValue()).booleanValue();
    }

    @Override // ou.o0
    public synchronized c0 ga(int i16) {
        a1 a1Var;
        mu.w wVarFa = ((j1) ((nu.j) bv4.n0.c(nu.j.class))).fa();
        a1Var = new a1(wVarFa);
        a1Var.B = new c1(this);
        a1Var.f327894q = wVarFa;
        a1Var.P();
        ((rd5.t0) rd5.t0.f344539d).p(m0.f322412d);
        return a1Var;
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
        return this.f322377q;
    }
}
