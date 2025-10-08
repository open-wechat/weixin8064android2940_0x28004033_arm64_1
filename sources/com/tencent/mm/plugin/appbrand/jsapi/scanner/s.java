package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class s extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 869;
    private static final String NAME = "scanItem";

    /* renamed from: g */
    public c0 f78073g;

    /* renamed from: h */
    public String f78074h = "";

    /* renamed from: i */
    public int f78075i;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        if (jSONObject != null) {
            jSONObject.toString();
        }
        if (c0Var == null) {
            return;
        }
        this.f78073g = c0Var;
        String strOptString = jSONObject != null ? jSONObject.optString("data") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        this.f78074h = strOptString;
        this.f78075i = i16;
        if (!(strOptString.length() == 0)) {
            new JsApiScanItem$CheckScanItemTask(this).d();
        } else {
            m2.e("MicroMsg.JsApiScanItem", "scanItem data is empty", null);
            c0Var.a(i16, o("fail:invalid data"));
        }
    }
}
