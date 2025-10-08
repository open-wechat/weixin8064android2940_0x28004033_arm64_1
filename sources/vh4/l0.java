package vh4;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.x2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class l0 {

    /* renamed from: a */
    public static final l0 f381858a = new l0();

    public final void a(BaseWebSearchWebView webView, String funcName, JSONObject paramsObj) {
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(funcName, "funcName");
        kotlin.jvm.internal.o.g(paramsObj, "paramsObj");
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent " + funcName + ' ' + paramsObj, null);
            String str = String.format("javascript:window['" + funcName + "'] && " + funcName + '(' + paramsObj + ')', Arrays.copyOf(new Object[0], 0));
            kotlin.jvm.internal.o.f(str, "format(...)");
            ah0.v.V(new i0(webView, str));
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
        }
    }

    public final void b(BaseWebSearchWebView webView, String funcName, JSONObject paramsObj) {
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(funcName, "funcName");
        kotlin.jvm.internal.o.g(paramsObj, "paramsObj");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = paramsObj.keys();
        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            kotlin.jvm.internal.o.d(next);
            linkedHashMap.put(next, paramsObj.opt(next));
        }
        ah0.v.V(new k0(funcName, x2.c(funcName, linkedHashMap, false, webView.getRandomStr()), webView));
    }
}
