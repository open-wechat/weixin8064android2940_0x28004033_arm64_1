package com.tencent.mm.plugin.finder.webview;

import android.webkit.JavascriptInterface;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public float f128733a;

    /* renamed from: b, reason: collision with root package name */
    public float f128734b;

    /* renamed from: c, reason: collision with root package name */
    public float f128735c;

    /* renamed from: d, reason: collision with root package name */
    public String f128736d = "";

    @JavascriptInterface
    public final String getEnv() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("peekHeight", Float.valueOf(this.f128733a));
        jSONObject.put("maxHeight", Float.valueOf(this.f128734b));
        jSONObject.put("currHeight", Float.valueOf(this.f128735c));
        String str = this.f128736d;
        if (str == null) {
            str = "";
        }
        jSONObject.put("jumperExtInfo", str);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m2.j("Finder.WebViewEnv", "getEnv ", null);
        return string;
    }
}
