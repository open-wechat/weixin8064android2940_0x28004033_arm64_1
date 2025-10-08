package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Intent;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class m7 {
    public static void a(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, Intent intent, String str) {
        o61.a aVar = (o61.a) uc.f.a(o61.a.class);
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.ReferrerHelper", "mayPutReferrer, referrerHelper is null", null);
            return;
        }
        o61.c cVarC = ((com.tencent.mm.plugin.appbrand.utils.e5) aVar).c(jSONObject, lVar);
        if (cVarC == null) {
            cVarC = com.tencent.mm.plugin.appbrand.utils.e5.f85195e;
        }
        if (o61.c.f316799e == cVarC) {
            return;
        }
        intent.putExtra("IsFromWebViewReffer", str);
    }
}
