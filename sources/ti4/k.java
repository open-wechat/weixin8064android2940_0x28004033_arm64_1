package ti4;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.g4;

/* loaded from: classes6.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f364829d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(1);
        this.f364829d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        BaseWebSearchWebView webView;
        g4 param = (g4) obj;
        kotlin.jvm.internal.o.g(param, "param");
        o oVarI = this.f364829d.i();
        if (oVarI != null && (webView = oVarI.getWebView()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedid", param.f329458a);
            jSONObject.put("playbackTime", param.f329459b);
            jSONObject.put("isPause", param.f329460c);
            jSONObject.put("playbackRate", Float.valueOf(param.f329461d));
            m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "onFeedStopPlay " + jSONObject, null);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            try {
                m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onFeedStopPlay", string);
                String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onFeedStopPlay", "onFeedStopPlay", string}, 3));
                kotlin.jvm.internal.o.f(str, "format(...)");
                ah0.v.V(new vh4.h0(webView, str));
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
            }
        }
        return oh5.f0.f319900a;
    }
}
