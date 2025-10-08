package gv;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

@cv4.b
/* loaded from: classes8.dex */
public final class s1 extends i1 implements fv.v {

    /* renamed from: q, reason: collision with root package name */
    public final String f256330q = "MagicBrandService";

    @Override // gv.i1
    public String Ca() {
        return this.f256330q;
    }

    @Override // gv.i1
    public lk0.a0 Fa() {
        return ((z1) ((fv.w) bv4.n0.c(fv.w.class))).fa();
    }

    @Override // gv.i1
    public int Ia() {
        return 2;
    }

    @Override // gv.i1
    public boolean Na() {
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_magic_brandservice, 1) == 1;
        m2.j("MagicBrandServiceFeatureService", "openBrandServiceCard " + z16, null);
        return z16;
    }

    @Override // gv.i1
    public void Pa(long j16, String frameSetName, String frameSetData) {
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        kotlin.jvm.internal.o.g(frameSetData, "frameSetData");
        if (!Ka()) {
            m2.e("MagicAdBrandServiceFeatureService", "notifyFrameSetInfo not open!", null);
            return;
        }
        if (frameSetName.length() == 0) {
            m2.j("MagicBrandServiceFeatureService", "notifyFrameSetInfo frameSetName null", null);
            ((y33.i) bv4.n0.c(y33.i.class)).xb("MagicBrandServiceFrameSetNameEmpty", 1, null, 1.0f);
            return;
        }
        if (frameSetData.length() == 0) {
            m2.j("MagicBrandServiceFeatureService", "notifyFrameSetInfo frameSetData null", null);
            ((y33.i) bv4.n0.c(y33.i.class)).xb("MagicBrandServiceFrameSetDataEmpty", 1, null, 1.0f);
            return;
        }
        m2.j("MagicBrandServiceFeatureService", "notifyFrameSetInfo frameSetName:" + frameSetName + " frameSetData len:" + frameSetData.length(), null);
        ah0.v.V(new r1(this));
        super.Pa(j16, frameSetName, frameSetData);
    }

    @Override // gv.i1
    public void Ra(String eventName) {
        kotlin.jvm.internal.o.g(eventName, "eventName");
        m2.j("MagicBrandServiceFeatureService", "notifyStateChange eventName:".concat(eventName), null);
        super.Ra(eventName);
    }

    @Override // gv.i1
    public void Sa() {
        synchronized (this) {
        }
        ((z1) ((fv.w) bv4.n0.c(fv.w.class))).fa().g("notifyBizRecreate", null, lk0.u.f298573d);
    }

    @Override // gv.i1
    public boolean cb() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_magic_brandservice_preinit_num, 1) == 1;
    }

    @Override // gv.i1
    public synchronized v0 ma(int i16) {
        o1 o1Var;
        ev.b bVarFa = ((z1) ((fv.w) bv4.n0.c(fv.w.class))).fa();
        o1Var = new o1(bVarFa);
        o1Var.B = new q1(this);
        o1Var.f327894q = bVarFa;
        o1Var.P();
        ((rd5.t0) rd5.t0.f344539d).p(new g1(i16));
        return o1Var;
    }

    @Override // gv.i1, bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MagicBrandServiceFeatureService", "onAccountReleased", null);
        super.onAccountReleased(context);
    }

    @Override // gv.i1
    public synchronized void sa(int i16) {
        m2.j("MagicBrandServiceFeatureService", "destroyBrandServiceBiz", null);
        super.sa(i16);
    }

    @Override // gv.i1
    public String ya() {
        return "MagicBrandServiceFeatureService";
    }
}
