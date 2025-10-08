package bg5;

import android.content.Context;
import com.tencent.xweb.WebView;
import com.tencent.xweb.e1;
import com.tencent.xweb.f1;
import com.tencent.xweb.o2;
import com.tencent.xweb.pinus.PSContextWrapper;
import com.tencent.xweb.pinus.PSCoreWrapper;
import gg5.b1;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class x implements zf5.i {

    /* renamed from: a, reason: collision with root package name */
    public boolean f15806a = false;

    public x(v vVar) {
    }

    @Override // zf5.i
    public zf5.g a() {
        return c.f15740a.f204326d;
    }

    @Override // zf5.i
    public zf5.f b(WebView webView) {
        if (!h()) {
            return null;
        }
        w3.f("PinusWebFactory", "createWebView, PinusWebView is available");
        return new i0(webView);
    }

    @Override // zf5.i
    public boolean c(Context context, e1 e1Var) {
        w3.f("PinusWebFactory", "initWebviewCore");
        boolean zH = h();
        if (e1Var != null) {
            if (zH) {
                e1Var.a();
            } else {
                e1Var.b();
            }
        }
        return zH;
    }

    @Override // zf5.i
    public boolean d() {
        return this.f15806a;
    }

    @Override // zf5.i
    public zf5.e e() {
        if (!o2.c() || !XWalkEnvironment.t()) {
            return new m();
        }
        w3.f("PinusWebFactory", "getWebviewStorage, profileName:" + o2.f204354c);
        zf5.c orCreateProfile = com.tencent.xweb.c0.a().getOrCreateProfile(o2.f204354c);
        if (orCreateProfile != null) {
            return orCreateProfile.getWebStorage();
        }
        w3.c("PinusWebFactory", "getWebviewStorage error, profile is null");
        dg5.l.a(6, 1, o2.c());
        return null;
    }

    @Override // zf5.i
    public void f(Context context, boolean z16) {
        zf5.e eVarE;
        zf5.b cookieManager;
        if (WebView.getCurrentModuleWebCoreType() != f1.WV_KIND_PINUS) {
            w3.g("PinusWebFactory", "clearAllWebViewCache, not pinus");
            return;
        }
        try {
            if (XWalkEnvironment.d() <= 0) {
                w3.g("PinusWebFactory", "clearAllWebViewCache, no available version");
                return;
            }
            com.tencent.xweb.pinus.sdk.WebView webView = new com.tencent.xweb.pinus.sdk.WebView(new PSContextWrapper(XWalkEnvironment.f321769c, XWalkEnvironment.d()));
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
            webView.clearCache(true);
            if (z16 && (cookieManager = getCookieManager()) != null) {
                cookieManager.e();
            }
            if (!o2.c() || (eVarE = e()) == null) {
                return;
            }
            eVarE.a();
        } catch (Throwable th6) {
            w3.d("PinusWebFactory", "clearAllWebViewCache, error", th6);
        }
    }

    @Override // zf5.i
    public zf5.h g() {
        return PSCoreWrapper.getInstance();
    }

    @Override // zf5.i
    public zf5.b getCookieManager() {
        if (!o2.c() || !XWalkEnvironment.t()) {
            return new e();
        }
        w3.f("PinusWebFactory", "getCookieManager, profileName:" + o2.f204354c);
        zf5.c orCreateProfile = com.tencent.xweb.c0.a().getOrCreateProfile(o2.f204354c);
        if (orCreateProfile != null) {
            return orCreateProfile.getCookieManager();
        }
        w3.c("PinusWebFactory", "getCookieManager error, profile is null");
        dg5.l.a(5, 1, o2.c());
        return null;
    }

    @Override // zf5.i
    public zf5.d getProfileStore() {
        b1.a();
        return new h();
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h() {
        /*
            Method dump skipped, instructions count: 1027
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bg5.x.h():boolean");
    }
}
