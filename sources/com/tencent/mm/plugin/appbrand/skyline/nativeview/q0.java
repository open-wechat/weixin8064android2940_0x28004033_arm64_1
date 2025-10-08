package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import gl.d4;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.j0 f83738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f83739e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ze.f f83740f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f83741g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f83742h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ JSONObject f83743i;

    public q0(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, r0 r0Var, ze.f fVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, JSONObject jSONObject) {
        this.f83738d = j0Var;
        this.f83739e = r0Var;
        this.f83740f = fVar;
        this.f83741g = lVar;
        this.f83742h = i16;
        this.f83743i = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        HashMap map;
        boolean z16;
        ga1.e eVar;
        String str;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f83738d;
        if (!(j0Var instanceof f)) {
            if (j0Var instanceof i) {
                int iOptInt = this.f83743i.optInt("viewId");
                k0 k0Var = k0.f83707a;
                String string = this.f83743i.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                ga1.g gVarB = k0Var.b(iOptInt);
                if (gVarB != null) {
                    gVarB.d(string);
                    return;
                }
                String str2 = z9.f182649a;
                Bundle bundle = new Bundle();
                bundle.putInt(d4.COL_ID, iOptInt);
                bundle.putString("params", string);
                com.tencent.mm.ipcinvoker.d0.d(str2, bundle, g0.f83700d.getClass(), h0.f83701d);
                return;
            }
            if (!(j0Var instanceof g)) {
                if (j0Var instanceof h) {
                    r0 r0Var = this.f83739e;
                    r0Var.f83747i = null;
                    r0Var.f83745g = null;
                    int iOptInt2 = this.f83743i.optInt("viewId");
                    k0 k0Var2 = k0.f83707a;
                    String string2 = this.f83743i.toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    k0Var2.d(iOptInt2, string2);
                    return;
                }
                return;
            }
            int iOptInt3 = this.f83743i.optInt("viewId");
            k0 k0Var3 = k0.f83707a;
            String string3 = this.f83743i.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            ga1.g gVarB2 = k0Var3.b(iOptInt3);
            if (gVarB2 != null) {
                gVarB2.b(string3);
                return;
            }
            String str3 = z9.f182649a;
            Bundle bundle2 = new Bundle();
            bundle2.putInt(d4.COL_ID, iOptInt3);
            bundle2.putString("params", string3);
            com.tencent.mm.ipcinvoker.d0.d(str3, bundle2, x.f83759d.getClass(), y.f83760d);
            return;
        }
        this.f83739e.f83747i = this.f83740f;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f83741g;
        kotlin.jvm.internal.o.d(lVar);
        r11.b appState = lVar.getAppState();
        kotlin.jvm.internal.o.f(appState, "getAppState(...)");
        if (appState != r11.b.FOREGROUND) {
            m2.e("SkylineNativeViewPluginHandler", "id:" + this.f83739e.f298014d + " insertNativeView fail, state:" + appState, null);
            com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = this.f83741g;
            if (lVar2 != null) {
                int i16 = this.f83742h;
                com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var2 = this.f83738d;
                j0Var2.getClass();
                str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                if (str == null) {
                    str = "";
                }
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errno", 4);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                lVar2.a(i16, j0Var2.u(str, jSONObject));
                return;
            }
            return;
        }
        int iOptInt4 = this.f83743i.optInt("viewId");
        String strOptString = this.f83743i.optString("nativeViewType");
        m2.j("SkylineNativeViewPluginHandler", "id:" + iOptInt4 + " insertNativeView", null);
        ze.f fVar = this.f83739e.f83747i;
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = fVar != null ? fVar.l() : null;
        h7 h7Var = lVarL instanceof h7 ? (h7) lVarL : null;
        k0 k0Var4 = k0.f83707a;
        kotlin.jvm.internal.o.d(h7Var);
        ViewGroup viewGroup = h7Var.F;
        kotlin.jvm.internal.o.d(strOptString);
        String string4 = this.f83743i.toString();
        kotlin.jvm.internal.o.f(string4, "toString(...)");
        re.b bVar = this.f83739e.f83745g;
        kotlin.jvm.internal.o.d(bVar);
        r0 invoker = this.f83739e;
        kotlin.jvm.internal.o.g(invoker, "invoker");
        k0Var4.c();
        synchronized (k0Var4) {
            map = k0.f83708b;
            t tVar = (t) map.get(strOptString);
            z16 = tVar != null ? tVar.f83751a : false;
        }
        if (z16) {
            synchronized (k0Var4) {
                k0.f83709c.put(Integer.valueOf(iOptInt4), invoker);
            }
            String str5 = z9.f182649a;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(d4.COL_ID, iOptInt4);
            bundle3.putString("processName", com.tencent.mm.app.z.f51272c);
            bundle3.putString("viewType", strOptString);
            bundle3.putString("params", string4);
            bundle3.putParcelable("surface", new Surface(bVar));
            com.tencent.mm.ipcinvoker.d0.d(str5, bundle3, v.f83757d.getClass(), w.f83758d);
        } else {
            synchronized (k0Var4) {
                t tVar2 = (t) map.get(strOptString);
                eVar = tVar2 != null ? tVar2.f83752b : null;
            }
            ga1.g gVarA = eVar != null ? eVar.a(viewGroup, iOptInt4, string4, bVar, invoker) : null;
            m2.j("SkylineNativeViewManager", "createSkylineNativeView factory:" + eVar + " receiver:" + gVarA, null);
            if (gVarA != null) {
                synchronized (k0Var4) {
                    k0.f83710d.put(Integer.valueOf(iOptInt4), gVarA);
                }
            }
        }
        re.b bVar2 = this.f83739e.f83745g;
        if (bVar2 != null) {
            bVar2.f344556c = new m0(iOptInt4);
        }
        p0 p0Var = new p0(iOptInt4);
        h7Var.A(p0Var);
        o0 o0Var = new o0(iOptInt4);
        h7Var.x(o0Var);
        h7Var.f(new n0(iOptInt4, h7Var, o0Var, p0Var, this.f83739e));
        com.tencent.mm.plugin.appbrand.jsapi.l lVar3 = this.f83741g;
        if (lVar3 != null) {
            int i17 = this.f83742h;
            com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var3 = this.f83738d;
            j0Var3.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            if (str == null) {
                str = "";
            }
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar3.a(i17, j0Var3.u(str, jSONObject2));
        }
    }
}
