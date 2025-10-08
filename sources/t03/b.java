package t03;

import android.content.Context;
import android.webkit.GeolocationPermissions;
import com.tencent.mm.plugin.webview.permission.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import com.tencent.xweb.s0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c1;

/* loaded from: classes6.dex */
public class b extends s0 {

    /* renamed from: a, reason: collision with root package name */
    public final d f360090a;

    public b(Context context, v permission, d webViewData) {
        o.g(context, "context");
        o.g(permission, "permission");
        o.g(webViewData, "webViewData");
        this.f360090a = webViewData;
        new WeakReference(context);
    }

    @Override // com.tencent.xweb.s0
    public void g(String str, GeolocationPermissions.Callback callback) {
    }

    @Override // com.tencent.xweb.s0
    public void n(WebView webView, int i16) {
        if (webView == null) {
            m2.e("LiteApp.WebViewChromeClient", "webview is null", null);
        } else {
            this.f360090a.a("progress", c1.j(new l("url", webView.getUrl().toString()), new l("progress", Integer.valueOf(i16))));
        }
    }
}
