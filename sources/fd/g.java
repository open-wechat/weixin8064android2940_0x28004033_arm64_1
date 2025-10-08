package fd;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tencent.mapsdk.internal.rv;

/* loaded from: classes6.dex */
public class g extends WebViewClient {

    /* renamed from: a */
    public final /* synthetic */ x f227834a;

    public g(h hVar, x xVar) {
        this.f227834a = xVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.f227834a.a();
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String string = webResourceRequest.getUrl().toString();
        x xVar = this.f227834a;
        ((b) xVar).getClass();
        if (!e.f227824i.equals(string)) {
            return null;
        }
        w wVarB = xVar.b("WAGameVConsole.html");
        return new WebResourceResponse(wVarB.f227859a, rv.f32703b, wVarB.f227860b);
    }
}
