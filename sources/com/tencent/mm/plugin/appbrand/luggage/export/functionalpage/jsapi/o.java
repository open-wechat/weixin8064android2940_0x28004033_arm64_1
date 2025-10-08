package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class o implements com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g {

    /* renamed from: a */
    public final /* synthetic */ JSONObject f80724a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f80725b;

    /* renamed from: c */
    public final /* synthetic */ int f80726c;

    /* renamed from: d */
    public final /* synthetic */ p f80727d;

    public o(JSONObject jSONObject, com.tencent.mm.plugin.appbrand.y yVar, int i16, p pVar) {
        this.f80724a = jSONObject;
        this.f80725b = yVar;
        this.f80726c = i16;
        this.f80727d = pVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g
    public final void a(boolean z16, String str) {
        m2.j("MicroMsg.AppBrand.FunctionalJsApiNavigateToMiniProgram", "onNavigateResult, navigateToAppId:" + this.f80724a.optString("appId") + " ok:" + z16 + ", reason:" + str, null);
        if (z16) {
            return;
        }
        if (str == null) {
            str = "";
        }
        this.f80725b.a(this.f80726c, this.f80727d.o("fail: navigate error ".concat(str)));
    }
}
