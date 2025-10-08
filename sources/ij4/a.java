package ij4;

import android.webkit.JavascriptInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import rg0.j1;
import rj1.f0;
import sj1.u;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a */
    public WebView f270531a = null;

    /* renamed from: b */
    public boolean f270532b = false;

    @JavascriptInterface
    public boolean _customEnterFullscreen(boolean z16) {
        m2.j("MicroMsg.CustomFullscreenApi", "_customEnterFullscreen %b", Boolean.valueOf(z16));
        return a(z16);
    }

    public boolean a(boolean z16) {
        m2.j("MicroMsg.CustomFullscreenApi", "setCustomEnterFullscreen %b", Boolean.valueOf(z16));
        WebView webView = this.f270531a;
        if (webView == null || !webView.isXWalkKernel()) {
            return false;
        }
        if (!((f0) ((u) j1.s(u.class))).o(this.f270531a.getUrl())) {
            return false;
        }
        this.f270531a.X(z16);
        this.f270532b = z16;
        return true;
    }
}
