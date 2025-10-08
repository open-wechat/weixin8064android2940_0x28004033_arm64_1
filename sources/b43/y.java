package b43;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.InputStream;
import s65.a1;

/* loaded from: classes6.dex */
public final class y extends WebViewClient {

    /* renamed from: a */
    public final /* synthetic */ z f11924a;

    public y(z zVar) {
        this.f11924a = zVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        m2.j("MBInspectorImpl", "webView page finished", null);
        z zVar = this.f11924a;
        zVar.f11934j = true;
        a1.f(new s(zVar));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) throws IOException {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(request, "request");
        String string = request.getUrl().toString();
        z zVar = this.f11924a;
        if (!kotlin.jvm.internal.o.b(string, zVar.f11927c)) {
            return null;
        }
        try {
            InputStream inputStreamOpen = a3.f181960a.getAssets().open("wxa_library/" + zVar.f11926b, 3);
            kotlin.jvm.internal.o.f(inputStreamOpen, "open(...)");
            String strC = mt4.g.c(zVar.f11926b);
            m2.j("MBInspectorImpl", "fetch WAGameVConsole.html ok", null);
            return new WebResourceResponse(strC, rv.f32703b, inputStreamOpen);
        } catch (IOException unused) {
            m2.e("MBInspectorImpl", "read WAGameVConsole.html failed...", null);
            return null;
        }
    }
}
