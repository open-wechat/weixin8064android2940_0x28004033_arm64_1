package com.unionpay;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class y implements b0 {

    /* renamed from: a */
    public final String f204704a;

    /* renamed from: b */
    public final /* synthetic */ b f204705b;

    public y(b bVar, String str) {
        this.f204705b = bVar;
        this.f204704a = str;
    }

    public final void a(String str) {
        b bVar = this.f204705b;
        bVar.getClass();
        HashMap map = new HashMap();
        map.put("responseId", this.f204704a);
        map.put("responseData", str);
        bVar.f204672e.runOnUiThread(new x(bVar, String.format("javascript:WebViewJavascriptBridge._handleMessageFromJava('%s');", new JSONObject(map).toString().replace("\\", "\\\\").replace("\"", "\\\"").replace("'", "\\'").replace("\n", "\\n").replace("\r", "\\r").replace("\f", "\\f"))));
    }
}
