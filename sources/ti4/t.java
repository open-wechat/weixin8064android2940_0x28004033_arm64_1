package ti4;

import android.webkit.JavascriptInterface;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class t extends l {

    /* renamed from: e, reason: collision with root package name */
    public final String f364839e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(m imageUIComponent) {
        super(imageUIComponent);
        kotlin.jvm.internal.o.g(imageUIComponent, "imageUIComponent");
        this.f364839e = "MicroMsg.WebSearch.WebSearchImageJSApi";
    }

    @JavascriptInterface
    public String getSearchAvatarList(String str) {
        s sVarD;
        try {
            String strOptString = new JSONObject(str).optString("data", "");
            vh4.c cVar = this.f381850a;
            m mVar = cVar instanceof m ? (m) cVar : null;
            if (mVar != null && (sVarD = mVar.d()) != null) {
                kotlin.jvm.internal.o.d(strOptString);
                sVarD.c(strOptString);
            }
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public String getSearchImageList(String str) {
        s sVarD;
        m2.j(this.f364839e, "getSearchImageList " + str, null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("requestType", 0);
            String strOptString = jSONObject.optString("data", "");
            vh4.c cVar = this.f381850a;
            m mVar = cVar instanceof m ? (m) cVar : null;
            if (mVar != null && (sVarD = mVar.d()) != null) {
                kotlin.jvm.internal.o.d(strOptString);
                sVarD.d(iOptInt, strOptString);
            }
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    public final void n(int i16, String data) {
        BaseWebSearchWebView webView;
        kotlin.jvm.internal.o.g(data, "data");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ret", i16);
            jSONObject.put("data", data);
        } catch (Exception unused) {
        }
        vh4.c cVar = this.f381850a;
        if (cVar == null || (webView = cVar.getWebView()) == null) {
            return;
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onSearchImageListReady", string);
            String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onSearchImageListReady", "onSearchImageListReady", string}, 3));
            kotlin.jvm.internal.o.f(str, "format(...)");
            ah0.v.V(new vh4.h0(webView, str));
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
        }
    }
}
