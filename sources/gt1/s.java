package gt1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import b43.x0;
import bv4.n0;
import bv4.w;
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
import yr.n3;

@cv4.b
/* loaded from: classes7.dex */
public final class s extends w implements k, ok0.s {

    /* renamed from: d, reason: collision with root package name */
    public final List f255734d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f255735e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f255736f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f255737g;

    /* renamed from: h, reason: collision with root package name */
    public qk0.c f255738h;

    /* renamed from: i, reason: collision with root package name */
    public int f255739i;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference f255740m;

    public s() {
        bv4.m mVarC = n0.c(h4.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        h4 h4Var = (h4) mVarC;
        r3 r3Var = (r3) n0.c(r3.class);
        j0 j0VarAb = h4Var.Ab(764);
        kotlin.jvm.internal.o.e(j0VarAb, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        this.f255734d = c0.k(((r4) r3Var).fa((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb, "MagicEcsKFDynamicCard"));
        ((yj0.k) ((yj0.i) n0.c(yj0.i.class))).getClass();
        new o8();
        String name = o8.class.getName();
        ((xr.k) ((n3) n0.c(n3.class))).getClass();
        new ua();
        this.f255735e = p1.b(name, ua.class.getName(), h4Var.Ab(251).getClass().getName(), h4Var.Ab(969).getClass().getName(), h4Var.Ab(970).getClass().getName(), h4Var.Ab(984).getClass().getName(), h4Var.Ab(1065).getClass().getName(), h4Var.Ab(com.tencent.mm.plugin.appbrand.jsapi.channels.r.CTRL_INDEX).getClass().getName(), g0.class.getName(), h4Var.Ab(m0.CTRL_INDEX).getClass().getName());
        this.f255737g = true;
    }

    @Override // ok0.s
    public void A5() {
        m2.j("MicroMsg.MagicEcsKFDynamicCardService", "notifyDestroyBiz", null);
        this.f255738h = null;
        this.f255740m = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0100  */
    @Override // ok0.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C3(java.lang.String r10, java.util.HashMap r11, di5.q r12) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gt1.s.C3(java.lang.String, java.util.HashMap, di5.q):void");
    }

    @Override // ok0.s
    public j23.i G6(String containerTag) {
        kotlin.jvm.internal.o.g(containerTag, "containerTag");
        return new n(this);
    }

    @Override // ok0.s
    public void X1(String frameSetId) {
        j jVar;
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        m2.j("MicroMsg.MagicEcsKFDynamicCardService", "notifyFrameSetRemove,frameSetId:" + frameSetId + ", isBizConnect:" + this.f255737g, null);
        String strB = bl0.a.b(frameSetId);
        WeakReference weakReference = this.f255736f;
        if (weakReference == null || (jVar = (j) weakReference.get()) == null) {
            return;
        }
        boolean z16 = this.f255737g;
        com.tencent.mm.ui.chatting.component.j jVar2 = (com.tencent.mm.ui.chatting.component.j) jVar;
        m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "markViewUpdate: framesetname:" + strB + ", refresh:true, isBizConn:" + z16, null);
        com.tencent.mm.ui.chatting.viewitems.g0 g0Var = (com.tencent.mm.ui.chatting.viewitems.g0) jVar2.f187557e.get(strB);
        if (g0Var == null) {
            m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "framesetname:" + strB + " holder is null", null);
            return;
        }
        jVar2.l0(g0Var, true);
        m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "markview update isForeGround:" + jVar2.f187558f + ", refresh:true", null);
        if (jVar2.f187558f && z16) {
            jVar2.f186947d.h().a(hy4.m.ACTION_UPDATE, false, new Bundle());
        }
    }

    public boolean aa(Integer num) {
        oh5.l lVar;
        if (num == null) {
            m2.e("MicroMsg.MagicEcsKFDynamicCardService", "checkPkgVersion, minUpdateUnixTimeStamp is null", null);
            return false;
        }
        int iIntValue = num.intValue();
        bv4.m mVarC = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        this.f255738h = ok0.t.Q5((ok0.t) mVarC, new o(this), null, 2, null);
        String strGa = ((uk0.m) ((ok0.t) n0.c(ok0.t.class))).ga(fa());
        if (!(!wk5.n0.K(strGa))) {
            strGa = null;
        }
        if (strGa == null) {
            m2.e("MicroMsg.MagicEcsKFDynamicCardService", "pkgConfig is null", null);
            return false;
        }
        try {
            int iOptInt = new JSONObject(strGa).optInt("updateUnixTimeStamp", 0);
            if (iOptInt >= iIntValue) {
                lVar = new oh5.l(Boolean.TRUE, "PkgUpdateTime is valid, updateUnixTimeStamp: " + iOptInt + ", minUpdateUnixTimeStamp: " + iIntValue);
            } else {
                lVar = new oh5.l(Boolean.FALSE, "Package is out of date, updateUnixTimeStamp: " + iOptInt + ", minUpdateUnixTimeStamp: " + iIntValue);
            }
        } catch (Throwable th6) {
            lVar = new oh5.l(Boolean.FALSE, "PkgUpdateTime is invalid, error: " + th6.getMessage());
        }
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        String str = (String) lVar.f319908e;
        if (zBooleanValue) {
            m2.j("MicroMsg.MagicEcsKFDynamicCardService", str, null);
            return true;
        }
        m2.e("MicroMsg.MagicEcsKFDynamicCardService", str, null);
        return false;
    }

    @Override // ok0.s
    public void b6() {
        this.f255737g = false;
        m2.j("MicroMsg.MagicEcsKFDynamicCardService", "notifyConnException", null);
    }

    public void da() {
        m2.j("MicroMsg.MagicEcsKFDynamicCardService", "createBiz and active", null);
        bv4.m mVarC = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        this.f255738h = ok0.t.Q5((ok0.t) mVarC, new o(this), null, 2, null);
        qk0.c cVarFa = fa();
        bv4.m mVarC2 = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ok0.t.Rg((ok0.t) mVarC2, cVarFa, null, 2, null);
    }

    public final qk0.c fa() {
        qk0.c cVar = this.f255738h;
        if (cVar != null) {
            return cVar;
        }
        bv4.m mVarC = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        return ok0.t.Q5((ok0.t) mVarC, new o(this), null, 2, null);
    }

    public void ga(String str, String str2) throws Resources.NotFoundException {
        m2.j("MicroMsg.MagicEcsKFDynamicCardService", "onReceiveNewMsg, frameSetName:" + str + ", frameSetData:" + str2, null);
        if (str == null || str2 == null) {
            return;
        }
        bv4.m mVarC = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        this.f255738h = ok0.t.Q5((ok0.t) mVarC, new o(this), null, 2, null);
        bv4.m mVarC2 = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        qk0.c cVarFa = fa();
        float dimension = a3.f181960a.getResources().getDimension(R.dimen.f36677hf);
        x0 x0Var = x0.f11923a;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Point pointA = x0Var.a(context);
        ok0.t.n7((ok0.t) mVarC2, cVarFa, null, str, str2, new Rect(0, 0, fi5.d.b(Math.min(pointA.x, pointA.y) - (dimension * 2)), 0), pk0.n0.f327925d, 2, null);
    }

    public void ma() {
        m2.j("MicroMsg.MagicEcsKFDynamicCardService", "removeAllFrameSetView", null);
        qk0.c cVarFa = fa();
        bv4.m mVarC = n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ok0.t.b3((ok0.t) mVarC, cVarFa, null, 2, null);
    }

    @Override // ok0.s
    public void q0(JSONObject data, di5.l callback) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        callback.invoke(null);
    }

    @Override // ok0.s
    public void z4() {
        j jVar;
        m2.j("MicroMsg.MagicEcsKFDynamicCardService", "notifyRecreateBiz", null);
        this.f255737g = true;
        WeakReference weakReference = this.f255736f;
        if (weakReference == null || (jVar = (j) weakReference.get()) == null) {
            return;
        }
        ((com.tencent.mm.ui.chatting.component.j) jVar).j0();
    }
}
