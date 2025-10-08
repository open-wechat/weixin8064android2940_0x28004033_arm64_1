package com.tencent.mm.plugin.appbrand.utils;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e5 implements o61.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e5 f85194d = new e5();

    /* renamed from: e, reason: collision with root package name */
    public static final o61.c f85195e = o61.c.f316799e;

    public o61.c a(String referrerPolicyStr) {
        kotlin.jvm.internal.o.g(referrerPolicyStr, "referrerPolicyStr");
        o61.c cVar = kotlin.jvm.internal.o.b(referrerPolicyStr, oa.b.ORIGIN) ? o61.c.f316798d : kotlin.jvm.internal.o.b(referrerPolicyStr, "no-referrer") ? o61.c.f316799e : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaReferrerHelper", "parseReferrerPolicy, referrerPolicy: " + cVar, null);
        return cVar;
    }

    public o61.c b(com.tencent.mm.plugin.appbrand.jsapi.l component) {
        kotlin.jvm.internal.o.g(component, "component");
        ia1.a aVar = (ia1.a) component.b(ia1.a.class);
        if (aVar != null) {
            return aVar.C;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.WxaReferrerHelper", "parseReferrerPolicyFallback, networkConfig is null", null);
        return null;
    }

    public o61.c c(JSONObject data, com.tencent.mm.plugin.appbrand.jsapi.l component) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(component, "component");
        String strD = d(data);
        if (strD == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaReferrerHelper", "parseReferrerPolicyOrFallback, referrerPolicyStr is null", null);
            return b(component);
        }
        o61.c cVarA = a(strD);
        return cVarA == null ? b(component) : cVarA;
    }

    public String d(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (!data.has("referrerPolicy")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaReferrerHelper", "parseReferrerPolicyStr, referrerPolicy does not exist", null);
            return null;
        }
        String strOptString = data.optString("referrerPolicy");
        kotlin.jvm.internal.o.d(strOptString);
        if (!(strOptString.length() == 0)) {
            return strOptString;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.WxaReferrerHelper", "parseReferrerPolicyStr, referrerPolicyStr is empty", null);
        return null;
    }

    public String e(com.tencent.mm.plugin.appbrand.jsapi.l component) {
        kotlin.jvm.internal.o.g(component, "component");
        ia1.a aVar = (ia1.a) component.b(ia1.a.class);
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.WxaReferrerHelper", "provideReferrer, networkConfig is null", null);
            return null;
        }
        String str = aVar.D;
        kotlin.jvm.internal.o.d(str);
        if (str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.WxaReferrerHelper", "provideReferrer, referrer is empty", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaReferrerHelper", "provide, referrer: ".concat(str), null);
        return str;
    }
}
