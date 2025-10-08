package nm4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import b43.x0;
import bv4.n0;
import bv4.w;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.g0;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.o8;
import com.tencent.mm.plugin.appbrand.jsapi.ua;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.magicbrush.r3;
import com.tencent.mm.plugin.magicbrush.r4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;
import ph5.c0;
import ph5.p1;
import rd5.t0;
import rd5.u0;
import yr.n3;

@cv4.b
/* loaded from: classes7.dex */
public final class r extends w implements i, ok0.s {

    /* renamed from: d, reason: collision with root package name */
    public final List f312788d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f312789e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f312790f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f312791g;

    /* renamed from: h, reason: collision with root package name */
    public WeakReference f312792h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f312793i;

    /* renamed from: m, reason: collision with root package name */
    public qk0.c f312794m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f312795n;

    public r() {
        bv4.m mVarC = n0.c(h4.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        h4 h4Var = (h4) mVarC;
        r3 r3Var = (r3) n0.c(r3.class);
        j0 j0VarAb = h4Var.Ab(764);
        kotlin.jvm.internal.o.e(j0VarAb, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        this.f312788d = c0.k(((r4) r3Var).fa((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb, "MagicWxGameDynamicCard"));
        ((yj0.k) ((yj0.i) n0.c(yj0.i.class))).getClass();
        new o8();
        String name = o8.class.getName();
        ((xr.k) ((n3) n0.c(n3.class))).getClass();
        new ua();
        this.f312789e = p1.b(name, ua.class.getName(), h4Var.Ab(251).getClass().getName(), h4Var.Ab(969).getClass().getName(), h4Var.Ab(970).getClass().getName(), h4Var.Ab(984).getClass().getName(), h4Var.Ab(1065).getClass().getName(), h4Var.Ab(com.tencent.mm.plugin.appbrand.jsapi.channels.r.CTRL_INDEX).getClass().getName(), g0.class.getName(), h4Var.Ab(m0.CTRL_INDEX).getClass().getName());
        this.f312790f = oh5.h.a(l.f312782d);
        this.f312791g = oh5.h.a(q.f312787d);
        this.f312793i = true;
        this.f312795n = oh5.h.a(m.f312783d);
    }

    @Override // ok0.s
    public void A5() {
        m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "notifyDestroyBiz", null);
        this.f312794m = null;
    }

    public void Ba(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        ma(str, str2, new Rect(0, 0, aa(), 0), pk0.n0.f327925d);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c6  */
    @Override // ok0.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C3(java.lang.String r11, java.util.HashMap r12, di5.q r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nm4.r.C3(java.lang.String, java.util.HashMap, di5.q):void");
    }

    public void Ca() {
        qk0.c cVarGa = ga();
        bv4.m mVarC = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ok0.t.b3((ok0.t) mVarC, cVarGa, null, 2, null);
    }

    @Override // ok0.s
    public j23.i G6(String containerTag) {
        kotlin.jvm.internal.o.g(containerTag, "containerTag");
        return null;
    }

    @Override // ok0.s
    public void X1(String frameSetId) {
        j jVar;
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "notifyFrameSetRemove,frameSetId:" + frameSetId + ", isBizConnect:" + this.f312793i, null);
        String strB = bl0.a.b(frameSetId);
        WeakReference weakReference = this.f312792h;
        if (weakReference == null || (jVar = (j) weakReference.get()) == null) {
            return;
        }
        boolean z16 = this.f312793i;
        com.tencent.mm.ui.chatting.component.o oVar = (com.tencent.mm.ui.chatting.component.o) jVar;
        m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "markview update framesetname:".concat(strB), null);
        com.tencent.mm.ui.chatting.viewitems.g0 g0Var = (com.tencent.mm.ui.chatting.viewitems.g0) oVar.f187863f.get(strB);
        if (g0Var == null) {
            m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "framesetname:" + strB + " holder is null", null);
            return;
        }
        oVar.l0(g0Var, true);
        m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "markview update isForeGround:" + oVar.f187864g + ", refresh:true", null);
        if (oVar.f187864g && z16) {
            oVar.f186947d.h().a(hy4.m.ACTION_UPDATE, false, new Bundle());
        }
    }

    public final int aa() throws Resources.NotFoundException {
        float dimension = a3.f181960a.getResources().getDimension(R.dimen.f36677hf);
        x0 x0Var = x0.f11923a;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Point pointA = x0Var.a(context);
        return fi5.d.b(Math.min(pointA.x, pointA.y) - (dimension * 2));
    }

    @Override // ok0.s
    public void b6() {
        this.f312793i = false;
        m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "notifyConnException", null);
    }

    public boolean da(String bizName, String str) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        if (str == null) {
            m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "checkPkgVersion, minPkgversion is null", null);
            return false;
        }
        bv4.m mVarC = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        this.f312794m = ok0.t.Q5((ok0.t) mVarC, new n(this), null, 2, null);
        String strGa = ((uk0.m) ((ok0.t) n0.c(ok0.t.class))).ga(ga());
        if (wk5.n0.K(strGa)) {
            m2.e("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "pkgConfig is null", null);
            return false;
        }
        try {
            String strOptString = new JSONObject(strGa).optString(ProviderConstants.API_COLNAME_FEATURE_VERSION, "");
            String strOptString2 = new JSONObject(strGa).optString("requiredMinLibVersion", "");
            String strIa = ((w33.e) ((x33.i) n0.c(x33.i.class))).Ia("MagicSclPublicService");
            m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "bizname: " + bizName + ", pkgVersion#" + strOptString + ", minPkgVersion#" + str + ", requiredMinLibVersion:" + strOptString2 + ", sclVersion:" + strIa, null);
            if (strOptString.compareTo(str) >= 0) {
                kotlin.jvm.internal.o.d(strOptString2);
                if (strIa.compareTo(strOptString2) >= 0) {
                    m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "bizname: " + bizName + ", pkgversion success", null);
                    return true;
                }
            }
            m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "bizname: " + bizName + ", pkgversion failed", null);
        } catch (Throwable unused) {
        }
        return false;
    }

    public void fa() {
        m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "createBiz and active", null);
        bv4.m mVarC = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        this.f312794m = ok0.t.Q5((ok0.t) mVarC, new n(this), null, 2, null);
        qk0.c cVarGa = ga();
        bv4.m mVarC2 = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ok0.t.Rg((ok0.t) mVarC2, cVarGa, null, 2, null);
    }

    public final qk0.c ga() {
        qk0.c cVar = this.f312794m;
        if (cVar != null) {
            return cVar;
        }
        bv4.m mVarC = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        return ok0.t.Q5((ok0.t) mVarC, new n(this), null, 2, null);
    }

    public final void ma(String str, String str2, Rect rect, pk0.n0 n0Var) {
        bv4.m mVarC = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        this.f312794m = ok0.t.Q5((ok0.t) mVarC, new n(this), null, 2, null);
        bv4.m mVarC2 = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ok0.t.n7((ok0.t) mVarC2, ga(), null, str, str2, new Rect(0, 0, aa(), 0), pk0.n0.f327925d, 2, null);
    }

    @Override // ok0.s
    public void q0(JSONObject data, di5.l callback) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        callback.invoke(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void sa() {
        /*
            r4 = this;
            java.lang.String r0 = "MicroMsg.MagicWxGameDynamicCardServiceFeatureService"
            java.lang.String r1 = "onExitChattingRoom"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            qk0.c r1 = r4.ga()
            java.lang.Class<ok0.t> r3 = ok0.t.class
            bv4.m r3 = bv4.n0.c(r3)
            ok0.t r3 = (ok0.t) r3
            uk0.m r3 = (uk0.m) r3
            r3.fa(r1)
            r4.Ca()
            java.lang.ref.WeakReference r1 = r4.f312792h
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r1.get()
            nm4.j r1 = (nm4.j) r1
            if (r1 == 0) goto L2d
            com.tencent.mm.ui.chatting.component.o r1 = (com.tencent.mm.ui.chatting.component.o) r1
            r1.j0()
        L2d:
            java.lang.ref.WeakReference r1 = r4.f312792h
            if (r1 == 0) goto L41
            java.lang.Object r1 = r1.get()
            nm4.j r1 = (nm4.j) r1
            if (r1 == 0) goto L41
            com.tencent.mm.ui.chatting.component.o r1 = (com.tencent.mm.ui.chatting.component.o) r1
            boolean r1 = r1.f187864g
            r3 = 1
            if (r1 != r3) goto L41
            goto L42
        L41:
            r3 = 0
        L42:
            if (r3 == 0) goto L49
            java.lang.String r1 = "destroyBiz, ignore, isInGameChattingRoom"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r2)
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nm4.r.sa():void");
    }

    public void ya() {
        m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "onMainSessionExposed, preloadCountWhenMainSessionExposed: " + ((Number) ((oh5.n) this.f312791g).getValue()).intValue(), null);
        u0 u0Var = t0.f344539d;
        p pVar = new p(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(pVar, 500L, false);
    }

    @Override // ok0.s
    public void z4() {
        j jVar;
        m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "notifyRecreateBiz", null);
        this.f312793i = true;
        WeakReference weakReference = this.f312792h;
        if (weakReference == null || (jVar = (j) weakReference.get()) == null) {
            return;
        }
        ((com.tencent.mm.ui.chatting.component.o) jVar).j0();
    }
}
