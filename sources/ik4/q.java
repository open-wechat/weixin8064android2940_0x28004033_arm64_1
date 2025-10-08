package ik4;

import android.os.Bundle;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f270661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f270662e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f270663f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f270664g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f270665h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Bundle bundle, String str, x xVar, String str2, boolean z16) {
        super(0);
        this.f270661d = bundle;
        this.f270662e = str;
        this.f270663f = xVar;
        this.f270664g = str2;
        this.f270665h = z16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObjectF;
        BaseWebSearchWebView webView;
        JSONObject jSONObjectF2;
        BaseWebSearchWebView webView2;
        String str = this.f270664g;
        String str2 = this.f270662e;
        x xVar = this.f270663f;
        Bundle bundle = this.f270661d;
        if (bundle == null || bundle.getInt("isRefresh") != 1 || bundle.getString("widgetId") == null) {
            if (str2 != null && (wk5.n0.K(str2) ^ true)) {
                jSONObjectF = xVar.g();
                jSONObjectF.put("json", str2);
            } else {
                jSONObjectF = xVar.f();
            }
            jSONObjectF.put("requestId", str);
            jSONObjectF.put("newQuery", this.f270665h);
            vh4.c cVar = xVar.f381850a;
            if (cVar != null && (webView = cVar.getWebView()) != null) {
                String string = jSONObjectF.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                try {
                    m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onSearchDataReady", string);
                    String str3 = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onSearchDataReady", "onSearchDataReady", string}, 3));
                    kotlin.jvm.internal.o.f(str3, "format(...)");
                    ah0.v.V(new vh4.h0(webView, str3));
                } catch (Exception e16) {
                    m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
                }
            }
        } else {
            if (str2 != null && (wk5.n0.K(str2) ^ true)) {
                jSONObjectF2 = xVar.g();
                jSONObjectF2.put("widgetId", bundle.getString("widgetId", ""));
                jSONObjectF2.put("data", str2);
            } else {
                jSONObjectF2 = xVar.f();
            }
            jSONObjectF2.put("requestId", str);
            vh4.c cVar2 = xVar.f381850a;
            if (cVar2 != null && (webView2 = cVar2.getWebView()) != null) {
                String string2 = jSONObjectF2.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                try {
                    m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onSearchWAWidgetReloadDataFinish", string2);
                    String str4 = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onSearchWAWidgetReloadDataFinish", "onSearchWAWidgetReloadDataFinish", string2}, 3));
                    kotlin.jvm.internal.o.f(str4, "format(...)");
                    ah0.v.V(new vh4.h0(webView2, str4));
                } catch (Exception e17) {
                    m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e17, "notifyJsEvent", new Object[0]);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
