package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class af extends f {

    @Deprecated
    public static final int CTRL_INDEX = 644;

    @Deprecated
    public static final String NAME = "preloadMiniProgramEnv";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        ye yeVar;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        if (yVar == null || jSONObject == null) {
            return;
        }
        xe xeVar = ye.f79015e;
        String strOptString = jSONObject.optString("type");
        xeVar.getClass();
        boolean z16 = true;
        if (strOptString != null) {
            ye[] yeVarArrValues = ye.values();
            int length = yeVarArrValues.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length) {
                    yeVar = ye.f79016f;
                    break;
                }
                ye yeVar2 = yeVarArrValues[i17];
                if (wk5.i0.n(strOptString, yeVar2.name(), true)) {
                    yeVar = yeVar2;
                    break;
                }
                i17++;
            }
        } else {
            yeVar = ye.f79016f;
        }
        com.tencent.mm.plugin.appbrand.task.v0 v0Var = yeVar.f79018d;
        if (v0Var == com.tencent.mm.plugin.appbrand.task.v0.WAGAME) {
            if ((!AppBrandRuntimeWCAccessible.c(yVar) || d31.m.a()) && !com.tencent.mm.plugin.appbrand.jsruntime.f2.f79071a.b() && (AppBrandRuntimeWCAccessible.c(yVar) || !com.tencent.mm.plugin.appbrand.ui.s7.h() || !ym5.l.a(com.tencent.mm.plugin.appbrand.task.x0.f84002n, com.tencent.mm.app.z.f51272c))) {
                z16 = false;
            }
            if (z16) {
                com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, IPCVoid.f64407d, we.class, null);
                String str = TextUtils.isEmpty(null) ? "ok" : null;
                if (str == null) {
                    str = "";
                }
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 0);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                yVar.a(i16, u(str, jSONObject2));
                return;
            }
        }
        if (!com.tencent.mm.plugin.appbrand.task.q.b(v0Var)) {
            if (com.tencent.mm.plugin.appbrand.task.q.m(v0Var)) {
                yVar.a(i16, r("ok", ph5.b1.d(new oh5.l("alreadyExist", Boolean.TRUE))));
                return;
            } else {
                yVar.a(i16, o("fail internal error"));
                return;
            }
        }
        boolean zC = AppBrandRuntimeWCAccessible.c(yVar);
        com.tencent.mm.plugin.appbrand.task.preload.w wVar = com.tencent.mm.plugin.appbrand.task.preload.x.f83949a;
        int i18 = zC ? 1539 : 1144;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        com.tencent.mm.plugin.appbrand.service.r5 r5Var = com.tencent.mm.plugin.appbrand.service.r5.f83594r;
        g0Var.y(i18, 39);
        com.tencent.mm.plugin.appbrand.task.q.j(v0Var, new ze(v0Var, i18, yVar, i16, this), true, null, r5Var, 2);
    }
}
