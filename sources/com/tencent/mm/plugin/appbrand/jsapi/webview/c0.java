package com.tencent.mm.plugin.appbrand.jsapi.webview;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.h7;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c0 extends d0 {
    public static final int CTRL_INDEX = 1165;
    public static final String NAME = "updateGameHTMLWebView";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.d0, c41.h
    public /* bridge */ /* synthetic */ boolean K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        K((h7) tVar, i16, view, jSONObject);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.d0
    /* renamed from: M */
    public boolean K(h7 h7Var, int i16, View view, JSONObject jSONObject) {
        super.K(h7Var, i16, view, jSONObject);
        String strOptString = jSONObject.optString("evaluateJavascript", "");
        if (TextUtils.isEmpty(strOptString)) {
            return true;
        }
        ((o) view).getController().H0(strOptString);
        return true;
    }
}
