package com.tencent.mm.plugin.appbrand;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class cc extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "highlightTitleForSinglePage";

    /* renamed from: g, reason: collision with root package name */
    public boolean f72751g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = (com.tencent.mm.plugin.appbrand.page.h7) lVar;
        if (h7Var == null || h7Var.R1 == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHighlightTitleForSinglePage", NAME, null);
        ah0.v.V(new bc(this, h7Var));
        h7Var.a(i16, o("ok"));
    }
}
