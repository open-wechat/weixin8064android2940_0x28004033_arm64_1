package ti4;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class h extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f364820d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f364821e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, l lVar) {
        super(3);
        this.f364820d = str;
        this.f364821e = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        BaseWebSearchWebView webView;
        String str = (String) obj;
        int iIntValue = ((Number) obj3).intValue();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("ret", Integer.valueOf(iIntValue));
            jSONObject.putOpt("url", str);
            jSONObject.putOpt("requestId", this.f364820d);
        } catch (JSONException e16) {
            m2.s("MicroMsg.WebSearch.BaseWebSearchJSApi", "getFinderLivePreviewUrl " + e16.getMessage(), null);
        }
        o oVarI = this.f364821e.i();
        if (oVarI != null && (webView = oVarI.getWebView()) != null) {
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            try {
                m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onGetFinderLivePreviewUrl", string);
                String str2 = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onGetFinderLivePreviewUrl", "onGetFinderLivePreviewUrl", string}, 3));
                kotlin.jvm.internal.o.f(str2, "format(...)");
                ah0.v.V(new vh4.h0(webView, str2));
            } catch (Exception e17) {
                m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e17, "notifyJsEvent", new Object[0]);
            }
        }
        return oh5.f0.f319900a;
    }
}
