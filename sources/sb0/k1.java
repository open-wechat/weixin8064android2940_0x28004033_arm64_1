package sb0;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f354333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseWebSearchWebView f354334e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(JSONObject jSONObject, BaseWebSearchWebView baseWebSearchWebView) {
        super(0);
        this.f354333d = jSONObject;
        this.f354334e = baseWebSearchWebView;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("onCallLiteAppConnectEvent, event->");
        JSONObject jSONObject = this.f354333d;
        sb6.append(jSONObject);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", sb6.toString(), null);
        vh4.l0 l0Var = vh4.l0.f381858a;
        BaseWebSearchWebView it = this.f354334e;
        kotlin.jvm.internal.o.f(it, "$it");
        l0Var.a(it, "onCallLiteAppConnectEvent", jSONObject);
        return oh5.f0.f319900a;
    }
}
