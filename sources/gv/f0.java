package gv;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import cv.g2;

@cv4.b
/* loaded from: classes8.dex */
public final class f0 extends i1 implements fv.r {

    /* renamed from: q, reason: collision with root package name */
    public final String f256267q = "MagicAdBrandService";

    @Override // gv.i1
    public String Ca() {
        return this.f256267q;
    }

    @Override // gv.i1
    public lk0.a0 Fa() {
        return ((z1) ((fv.w) bv4.n0.c(fv.w.class))).da();
    }

    @Override // gv.i1
    public int Ia() {
        return 1;
    }

    @Override // gv.i1
    public boolean Na() {
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_magic_adbrandservice, 1) == 1;
        m2.j("MagicAdBrandServiceFeatureService", "openAdBrandServiceCard " + z16, null);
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
            ((y33.i) bv4.n0.c(y33.i.class)).xb("MagicAdBrandServiceFrameSetNameEmpty", 1, null, 1.0f);
            return;
        }
        if (frameSetData.length() == 0) {
            m2.j("MagicBrandServiceFeatureService", "notifyFrameSetInfo frameSetData null", null);
            ((y33.i) bv4.n0.c(y33.i.class)).xb("MagicAdBrandServiceFrameSetDataEmpty", 1, null, 1.0f);
            return;
        }
        m2.j("MagicAdBrandServiceFeatureService", "notifyFrameSetInfo frameSetName:" + frameSetName + " frameSetDataLen:" + frameSetData.length() + " inBox:" + com.tencent.mm.storage.i1.f183474d, null);
        if (!Ka()) {
            m2.e("MagicAdBrandServiceFeatureService", "notifyFrameSetInfo not open!", null);
            return;
        }
        ah0.v.V(new b0(this, frameSetName));
        tk0.l0 l0Var = tk0.l0.f365117a;
        boolean z16 = com.tencent.mm.storage.i1.f183474d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.MagicSclBrandReporter", "markCardReceive " + frameSetName + ' ' + jCurrentTimeMillis + ' ' + z16, null);
        ((r4) ((oh5.n) tk0.l0.f365120d).getValue()).putLong(frameSetName, jCurrentTimeMillis);
        if (z16) {
            tk0.l0.f365121e.add(frameSetName);
        }
        super.Pa(j16, frameSetName, frameSetData);
    }

    @Override // gv.i1
    public void Ra(String eventName) {
        kotlin.jvm.internal.o.g(eventName, "eventName");
        m2.j("MagicAdBrandServiceFeatureService", "notifyStateChange eventName:".concat(eventName), null);
        super.Ra(eventName);
        ((rd5.t0) rd5.t0.f344539d).p(new d0(eventName, this));
    }

    @Override // gv.i1
    public void Sa() {
        synchronized (this) {
        }
        ((z1) ((fv.w) bv4.n0.c(fv.w.class))).da().g("notifyBizRecreate", null, lk0.u.f298573d);
    }

    @Override // gv.i1
    public boolean cb() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_magicad_brandservice_preinit_num, 1) == 1;
    }

    public void lb(int i16, String adInfo) {
        kotlin.jvm.internal.o.g(adInfo, "adInfo");
        m2.j("MagicAdBrandServiceFeatureService", "notifyAdServerInfoEvent feedsType:" + i16 + " adInfo:" + adInfo, null);
        if (Ka()) {
            ah0.v.V(new a0(this, i16, adInfo));
        } else {
            m2.e("MagicAdBrandServiceFeatureService", "notifyAdServerInfoEvent not open!", null);
        }
    }

    @Override // gv.i1
    public synchronized v0 ma(int i16) {
        x xVar;
        m2.j("MagicAdBrandServiceFeatureService", "createAdBrandServiceBiz", null);
        ev.a aVarDa = ((z1) ((fv.w) bv4.n0.c(fv.w.class))).da();
        xVar = new x(aVarDa);
        xVar.B = new z(this);
        xVar.f327894q = aVarDa;
        xVar.P();
        ((rd5.t0) rd5.t0.f344539d).p(new g1(i16));
        return xVar;
    }

    public void ob(long j16, int i16, fv.x event, g2 resortStartInfo) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(resortStartInfo, "resortStartInfo");
        m2.j("MagicAdBrandServiceFeatureService", "notifyResortStatus taskId: " + j16 + ", event: " + event, null);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_open_udr_ad_onnx, 0) == 1) {
            ah0.v.V(new c0(event, this, resortStartInfo, i16));
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).p(new e0(event, this));
    }

    @Override // gv.i1, bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MagicAdBrandServiceFeatureService", "onAccountReleased", null);
        super.onAccountReleased(context);
    }

    @Override // gv.i1
    public synchronized void sa(int i16) {
        m2.j("MagicAdBrandServiceFeatureService", "destroyAdBrandServiceBiz", null);
        super.sa(i16);
    }

    @Override // gv.i1
    public String ya() {
        return "MagicAdBrandServiceFeatureService";
    }
}
