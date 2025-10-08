package io.flutter.plugins.webviewflutter;

import android.os.Build;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugins.webviewflutter.GeneratedAndroidWebView;
import java.util.Objects;

/* loaded from: classes6.dex */
public class CookieManagerHostApiImpl implements GeneratedAndroidWebView.CookieManagerHostApi {
    private final BinaryMessenger binaryMessenger;
    private final InstanceManager instanceManager;
    private final CookieManagerProxy proxy;
    private final AndroidSdkChecker sdkChecker;

    public interface AndroidSdkChecker {
        boolean sdkIsAtLeast(int i16);
    }

    public static class CookieManagerProxy {
        public CookieManager getInstance() {
            return CookieManager.getInstance();
        }
    }

    public CookieManagerHostApiImpl(BinaryMessenger binaryMessenger, InstanceManager instanceManager) {
        this(binaryMessenger, instanceManager, new CookieManagerProxy());
    }

    private CookieManager getCookieManagerInstance(Long l16) {
        CookieManager cookieManager = (CookieManager) this.instanceManager.getInstance(l16.longValue());
        Objects.requireNonNull(cookieManager);
        return cookieManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$0(int i16) {
        return Build.VERSION.SDK_INT >= i16;
    }

    private boolean removeCookiesPreL(CookieManager cookieManager) {
        boolean zHasCookies = cookieManager.hasCookies();
        if (zHasCookies) {
            cookieManager.removeAllCookie();
        }
        return zHasCookies;
    }

    @Override // io.flutter.plugins.webviewflutter.GeneratedAndroidWebView.CookieManagerHostApi
    public void attachInstance(Long l16) {
        this.instanceManager.addDartCreatedInstance(this.proxy.getInstance(), l16.longValue());
    }

    @Override // io.flutter.plugins.webviewflutter.GeneratedAndroidWebView.CookieManagerHostApi
    public void removeAllCookies(Long l16, final GeneratedAndroidWebView.Result<Boolean> result) {
        if (!this.sdkChecker.sdkIsAtLeast(21)) {
            result.success(Boolean.valueOf(removeCookiesPreL(getCookieManagerInstance(l16))));
            return;
        }
        CookieManager cookieManagerInstance = getCookieManagerInstance(l16);
        Objects.requireNonNull(result);
        cookieManagerInstance.removeAllCookies(new ValueCallback() { // from class: io.flutter.plugins.webviewflutter.CookieManagerHostApiImpl$$a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                result.success((Boolean) obj);
            }
        });
    }

    @Override // io.flutter.plugins.webviewflutter.GeneratedAndroidWebView.CookieManagerHostApi
    public void setAcceptThirdPartyCookies(Long l16, Long l17, Boolean bool) {
        if (!this.sdkChecker.sdkIsAtLeast(21)) {
            throw new UnsupportedOperationException("`setAcceptThirdPartyCookies` is unsupported on versions below `Build.VERSION_CODES.LOLLIPOP`.");
        }
        CookieManager cookieManagerInstance = getCookieManagerInstance(l16);
        WebView webView = (WebView) this.instanceManager.getInstance(l17.longValue());
        Objects.requireNonNull(webView);
        cookieManagerInstance.setAcceptThirdPartyCookies(webView, bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.GeneratedAndroidWebView.CookieManagerHostApi
    public void setCookie(Long l16, String str, String str2) {
        getCookieManagerInstance(l16).setCookie(str, str2);
    }

    public CookieManagerHostApiImpl(BinaryMessenger binaryMessenger, InstanceManager instanceManager, CookieManagerProxy cookieManagerProxy) {
        this(binaryMessenger, instanceManager, cookieManagerProxy, new CookieManagerHostApiImpl$$b());
    }

    public CookieManagerHostApiImpl(BinaryMessenger binaryMessenger, InstanceManager instanceManager, CookieManagerProxy cookieManagerProxy, AndroidSdkChecker androidSdkChecker) {
        this.binaryMessenger = binaryMessenger;
        this.instanceManager = instanceManager;
        this.proxy = cookieManagerProxy;
        this.sdkChecker = androidSdkChecker;
    }
}
