package com.tencent.mm.plugin.appbrand.jsapi.media;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g5 extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = 36;

    @Deprecated
    public static final String NAME = "chooseVideo";

    /* renamed from: g, reason: collision with root package name */
    public final y4 f76974g;

    public g5() {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_choosevideo_new, 1) > 0) {
            return;
        }
        this.f76974g = new y4();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        kotlin.jvm.internal.o.d(lVar);
        kotlin.jvm.internal.o.d(jSONObject);
        y4 y4Var = this.f76974g;
        if (y4Var != null) {
            kotlin.jvm.internal.o.d(y4Var);
            y4Var.A(lVar, jSONObject, i16);
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("compressed", true);
        k7.f77065e.getClass();
        int i17 = h7.f77012u0;
        StringBuilder sb6 = new StringBuilder();
        String lowerCase = "ALBUM".toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        sb6.append(lowerCase);
        sb6.append(", ");
        String lowerCase2 = "CAMERA".toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase2, "toLowerCase(...)");
        sb6.append(lowerCase2);
        String string = sb6.toString();
        k7[] enums = k7.values();
        kotlin.jvm.internal.o.g(string, "default");
        kotlin.jvm.internal.o.g(enums, "enums");
        String strOptString = jSONObject.optString("sourceType", string);
        int iH = 0;
        for (k7 k7Var : enums) {
            kotlin.jvm.internal.o.d(strOptString);
            String lowerCase3 = k7Var.getName().toLowerCase();
            kotlin.jvm.internal.o.f(lowerCase3, "toLowerCase(...)");
            if (wk5.n0.y(strOptString, lowerCase3, false)) {
                iH |= k7Var.h();
            }
        }
        g7.f76976e.getClass();
        int i18 = h7.f77012u0;
        String lowerCase4 = "BACK".toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase4, "toLowerCase(...)");
        g7[] enums2 = g7.values();
        kotlin.jvm.internal.o.g(enums2, "enums");
        String strOptString2 = jSONObject.optString("camera", lowerCase4);
        int iH2 = 0;
        for (g7 g7Var : enums2) {
            kotlin.jvm.internal.o.d(strOptString2);
            String lowerCase5 = g7Var.getName().toLowerCase();
            kotlin.jvm.internal.o.f(lowerCase5, "toLowerCase(...)");
            if (wk5.n0.y(strOptString2, lowerCase5, false)) {
                iH2 |= g7Var.h();
            }
        }
        i7[] i7VarArr = i7.f77030e;
        int iOptInt = jSONObject.optInt("maxDuration", 60);
        if (iOptInt <= 0) {
            lVar.a(i16, o("fail invalid maxDuration"));
            return;
        }
        ma5.g gVarS = ma5.h.a().s(new q0(new r0(lVar, iH, iH2, 2, !zOptBoolean, iOptInt, 1)));
        kotlin.jvm.internal.o.f(gVarS, "$ui(...)");
        gVarS.K(new e5(lVar, i16, this, zOptBoolean));
        gVarS.p(new f5(lVar, i16, this));
    }
}
