package com.tencent.mm.plugin.appbrand.jsapi.webview;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class d0 extends c41.h {
    public static final int CTRL_INDEX = 300;
    public static final String NAME = "updateHTMLWebView";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("htmlId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c41.h
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public boolean K(h7 h7Var, int i16, View view, JSONObject jSONObject) {
        if (jSONObject.has("backgroundColor")) {
            try {
                view.setBackgroundColor(zc1.z.l(jSONObject.getString("backgroundColor")));
            } catch (Exception unused) {
            }
        }
        if (jSONObject.has("adjustResizeOnKeyboardStateChanged")) {
            ((o) view).setAdjustResizeOnKeyboardStateChanged(jSONObject.optBoolean("adjustResizeOnKeyboardStateChanged", true));
        }
        ((o) view).setAudioMuted(jSONObject.optBoolean("muted", false));
        String strOptString = jSONObject.optString("src", "");
        m2.j("MicroMsg.AppBrand.JsApiUpdateHTMLWebView", "onUpdateView appId[%s] viewId[%d] viewHash[%d] src[%s]", h7Var.getAppId(), Integer.valueOf(i16), Integer.valueOf(view.hashCode()), strOptString);
        if (TextUtils.isEmpty(strOptString)) {
            return true;
        }
        ((o) view).getController().a(strOptString);
        return true;
    }
}
