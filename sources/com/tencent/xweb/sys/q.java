package com.tencent.xweb.sys;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.CookieSyncManager;
import android.webkit.WebIconDatabase;
import android.webkit.WebViewDatabase;
import com.tencent.xweb.WebView;
import com.tencent.xweb.c0;
import com.tencent.xweb.e1;
import com.tencent.xweb.o2;
import gg5.b1;
import gg5.w3;
import gg5.x3;
import org.chromium.support_lib_boundary.util.Features;

/* loaded from: classes6.dex */
public class q implements zf5.i {
    public q(l lVar) {
    }

    @Override // zf5.i
    public zf5.g a() {
        return null;
    }

    @Override // zf5.i
    public zf5.f b(WebView webView) {
        try {
            return new v(webView);
        } catch (Throwable th6) {
            String message = th6.getMessage();
            if (message != null && message.contains("Calling View methods on another thread than the UI thread.")) {
                w3.c("SysWebFactory", "createWebView error:" + th6);
                boolean z16 = o.f204557a;
                x3.a("SysWebFactory.PreIniter", false).edit().putBoolean("isEnforceMainLooper", true).apply();
            }
            throw th6;
        }
    }

    @Override // zf5.i
    public boolean c(Context context, e1 e1Var) {
        w3.f("SysWebFactory", "initWebviewCore");
        boolean z16 = o.f204557a;
        synchronized (o.class) {
            if (o.f204557a) {
                w3.f("SysWebFactory.PreIniter", "preInit, has already init");
            } else if (!o.b()) {
                w3.f("SysWebFactory.PreIniter", "preInit, not enforce main looper");
                o.f204557a = true;
                if (e1Var != null) {
                    e1Var.a();
                }
            } else if (o.f204559c.get()) {
                w3.f("SysWebFactory.PreIniter", "preInit, enforce main looper & already called");
                if (e1Var != null) {
                    e1Var.a();
                }
            } else {
                w3.f("SysWebFactory.PreIniter", "preInit, enforce main looper & not yet called");
                n nVar = new n(e1Var);
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    nVar.run();
                } else {
                    new Handler(Looper.getMainLooper()).post(nVar);
                }
            }
        }
        return true;
    }

    @Override // zf5.i
    public boolean d() {
        return o.f204557a;
    }

    @Override // zf5.i
    public zf5.e e() {
        boolean z16 = o2.c() && r5.n.a(Features.MULTI_PROFILE);
        if ((!o.b() ? true : o.f204559c.get()) && !z16) {
            w3.f("SysWebFactory", "getWebviewStorage, already init");
            return i();
        }
        try {
            return (zf5.e) b1.e(new m(this));
        } catch (Throwable th6) {
            w3.d("SysWebFactory", "getCookieManager error", th6);
            dg5.l.a(4, 1, z16);
            return i();
        }
    }

    @Override // zf5.i
    public void f(Context context, boolean z16) {
        try {
            android.webkit.WebView webView = new android.webkit.WebView(context);
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
            webView.clearCache(true);
            WebViewDatabase.getInstance(context).clearUsernamePassword();
            WebViewDatabase.getInstance(context).clearHttpAuthUsernamePassword();
            WebViewDatabase.getInstance(context).clearFormData();
            WebIconDatabase.getInstance().removeAllIcons();
            if (z16) {
                CookieSyncManager.createInstance(context);
                zf5.b cookieManager = getCookieManager();
                if (cookieManager != null) {
                    cookieManager.e();
                }
            }
            zf5.e eVarE = e();
            if (eVarE != null) {
                eVarE.a();
            }
        } catch (Throwable th6) {
            w3.d("SysWebFactory", "clearAllWebViewCache error", th6);
        }
    }

    @Override // zf5.i
    public zf5.h g() {
        return null;
    }

    @Override // zf5.i
    public zf5.b getCookieManager() {
        boolean z16 = o2.c() && r5.n.a(Features.MULTI_PROFILE);
        if ((!o.b() ? true : o.f204559c.get()) && !z16) {
            w3.f("SysWebFactory", "getCookieManager, already init");
            return h();
        }
        try {
            return (zf5.b) b1.e(new l(this));
        } catch (Throwable th6) {
            w3.d("SysWebFactory", "getCookieManager error", th6);
            dg5.l.a(3, 1, z16);
            return h();
        }
    }

    @Override // zf5.i
    public zf5.d getProfileStore() {
        b1.a();
        return new c();
    }

    public final zf5.b h() {
        boolean z16 = o2.c() && r5.n.a(Features.MULTI_PROFILE);
        if (z16) {
            w3.f("SysWebFactory", "getCookieManagerInner, profileName:" + o2.f204354c);
            zf5.c orCreateProfile = c0.a().getOrCreateProfile(o2.f204354c);
            if (orCreateProfile != null) {
                return orCreateProfile.getCookieManager();
            }
            w3.c("SysWebFactory", "getCookieManagerInner error, profile is null, Name: " + o2.f204354c);
            dg5.l.a(3, 1, z16);
            return null;
        }
        w3.f("SysWebFactory", "getCookieManagerInner, isSupportMultiProfile: " + o2.c() + ", isFeatureSupported: " + r5.n.a(Features.MULTI_PROFILE));
        try {
            return new a();
        } catch (Exception e16) {
            w3.c("SysWebFactory", "getCookieManager error, sys CookieManager#getInstance error: " + e16);
            dg5.l.a(3, 1, z16);
            return null;
        }
    }

    public final zf5.e i() {
        boolean z16 = o2.c() && r5.n.a(Features.MULTI_PROFILE);
        if (z16) {
            w3.f("SysWebFactory", "getWebviewStorageInner, profileName:" + o2.f204354c);
            zf5.c orCreateProfile = c0.a().getOrCreateProfile(o2.f204354c);
            if (orCreateProfile != null) {
                return orCreateProfile.getWebStorage();
            }
            w3.c("SysWebFactory", "getWebviewStorage error, profile is null, Name: " + o2.f204354c);
            dg5.l.a(4, 1, z16);
            return null;
        }
        w3.f("SysWebFactory", "getWebviewStorage, isSupportMultiProfile: " + o2.c() + ", isFeatureSupported: " + r5.n.a(Features.MULTI_PROFILE));
        try {
            return new r();
        } catch (Exception e16) {
            w3.c("SysWebFactory", "getWebviewStorage error, sys WebStorage#getInstance error: " + e16);
            dg5.l.a(4, 1, z16);
            return null;
        }
    }
}
