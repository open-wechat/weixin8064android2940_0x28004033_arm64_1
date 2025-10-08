package com.tencent.mm.plugin.game.luggage.page;

import android.app.Activity;
import android.webkit.ConsoleMessage;
import android.webkit.PermissionRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class z extends com.tencent.mm.plugin.webview.luggage.d0 {

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.webview.modeltools.o0 f131538b = new com.tencent.mm.plugin.webview.modeltools.o0();

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f131539c;

    public z(b0 b0Var) {
        this.f131539c = b0Var;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.d0, com.tencent.xweb.s0
    public boolean b(ConsoleMessage consoleMessage) {
        JSONObject jSONObjectOptJSONObject;
        kk4.d0 d0VarC;
        cm4.x xVar = this.f131539c.N;
        if (xVar != null) {
            xVar.f(consoleMessage);
        }
        String strMessage = consoleMessage != null ? consoleMessage.message() : "";
        if (strMessage.contains("luggage_err") || strMessage.contains("luggageBridge is not defined")) {
            m2.j("MicroMsg.GameWebCoreImpl", "luggage bridge error", null);
            this.f131539c.f131460y0.P = strMessage;
        } else if (strMessage.startsWith("WXGAMEPERF:")) {
            if (strMessage.contains("first-contentful-paint")) {
                try {
                    kk4.d0.f(this.f131539c.T, (long) new JSONObject(strMessage.replaceFirst("WXGAMEPERF:", "").trim()).optDouble("startTime", 0.0d));
                } catch (JSONException | Exception unused) {
                }
            } else if (strMessage.contains("timing") && (jSONObjectOptJSONObject = new JSONObject(strMessage.replaceFirst("WXGAMEPERF:", "").trim()).optJSONObject("timing")) != null && (d0VarC = kk4.d0.c(this.f131539c.T)) != null) {
                d0VarC.f291035l = jSONObjectOptJSONObject.optLong("domainLookupEnd") - jSONObjectOptJSONObject.optLong("domainLookupStart");
                d0VarC.f291036m = jSONObjectOptJSONObject.optLong("connectEnd") - jSONObjectOptJSONObject.optLong("connectStart");
                d0VarC.f291037n = jSONObjectOptJSONObject.optLong("responseEnd") - jSONObjectOptJSONObject.optLong("requestStart");
                d0VarC.f291038o = jSONObjectOptJSONObject.optLong("domInteractive") - jSONObjectOptJSONObject.optLong("domLoading");
                d0VarC.f291040q = jSONObjectOptJSONObject.optLong("domContentLoadedEventEnd") - jSONObjectOptJSONObject.optLong("responseEnd");
                d0VarC.f291041r = jSONObjectOptJSONObject.optLong("domComplete") - jSONObjectOptJSONObject.optLong("responseEnd");
                d0VarC.f291042s = jSONObjectOptJSONObject.optLong("navigationStart");
            }
            ((rd5.t0) rd5.t0.f344539d).g(new y(this, strMessage));
        }
        return super.b(consoleMessage);
    }

    @Override // com.tencent.xweb.s0
    public void l(PermissionRequest permissionRequest) {
        m2.j("LuggageGameWebChromeClientProxy", "onPermissionRequest", null);
        b0 b0Var = this.f131539c;
        Activity activityA = mt4.a.a(b0Var.getContext());
        if (activityA == null) {
            m2.e("MicroMsg.GameWebCoreImpl", "onPermissionRequest NULL activity", null);
        } else {
            this.f131538b.h(permissionRequest, activityA, b0Var.getUrl());
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.d0, com.tencent.xweb.s0
    public void o(WebView webView, String str) {
        m2.j("MicroMsg.GameWebCoreImpl", "onReceivedTitle, title = %s", str);
        if (!com.tencent.mm.plugin.webview.luggage.util.g.d(str)) {
            this.f131539c.Q = str;
        }
        super.o(webView, str);
    }
}
