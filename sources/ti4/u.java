package ti4;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f364840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f364841e;

    public u(v vVar, JSONObject jSONObject) {
        this.f364840d = vVar;
        this.f364841e = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseWebSearchWebView webView;
        o oVar = this.f364840d.f364784d;
        if (oVar == null || (webView = oVar.getWebView()) == null) {
            return;
        }
        String string = this.f364841e.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onTeachSearchDataReady", string);
            String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onTeachSearchDataReady", "onTeachSearchDataReady", string}, 3));
            kotlin.jvm.internal.o.f(str, "format(...)");
            ah0.v.V(new vh4.h0(webView, str));
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
        }
    }
}
