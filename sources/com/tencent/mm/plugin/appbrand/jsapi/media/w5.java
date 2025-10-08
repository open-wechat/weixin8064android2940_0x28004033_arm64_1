package com.tencent.mm.plugin.appbrand.jsapi.media;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class w5 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1071;
    private static final String NAME = "editImage";

    /* renamed from: g */
    public final int f77268g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        if (yVar == null) {
            return;
        }
        String strOptString = jSONObject != null ? jSONObject.optString("src") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        String str = strOptString;
        com.tencent.mm.plugin.appbrand.utils.d5.a(yVar, str, null, 6, new v5(str, yVar, i16, this, jSONObject));
    }
}
