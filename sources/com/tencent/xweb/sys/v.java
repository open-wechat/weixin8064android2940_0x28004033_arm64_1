package com.tencent.xweb.sys;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.textclassifier.TextClassifier;
import android.webkit.ConsoleMessage;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.tencent.xweb.GetImageBitmapToFileFinishedCallback;
import com.tencent.xweb.VideoJsCallback;
import com.tencent.xweb.WebView;
import com.tencent.xweb.XWebKeyEventHandler;
import com.tencent.xweb.c1;
import com.tencent.xweb.d1;
import com.tencent.xweb.f1;
import com.tencent.xweb.g1;
import com.tencent.xweb.h1;
import com.tencent.xweb.internal.ProxyWebViewClientExtension;
import com.tencent.xweb.l1;
import com.tencent.xweb.m1;
import com.tencent.xweb.n1;
import com.tencent.xweb.n2;
import com.tencent.xweb.o0;
import com.tencent.xweb.o2;
import com.tencent.xweb.s0;
import com.tencent.xweb.u0;
import com.tencent.xweb.z0;
import com.tencent.xwebsdk.R;
import gg5.k0;
import gg5.t0;
import gg5.w3;
import gg5.x3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.util.Features;
import s5.e0;
import s5.g0;
import yf5.a1;

/* loaded from: classes6.dex */
public class v implements zf5.f {

    /* renamed from: t, reason: collision with root package name */
    public static volatile boolean f204566t;

    /* renamed from: d, reason: collision with root package name */
    public final WebView f204567d;

    /* renamed from: e, reason: collision with root package name */
    public final u f204568e;

    /* renamed from: f, reason: collision with root package name */
    public h1 f204569f;

    /* renamed from: g, reason: collision with root package name */
    public s0 f204570g;

    /* renamed from: h, reason: collision with root package name */
    public g1 f204571h;

    /* renamed from: i, reason: collision with root package name */
    public w f204572i;

    /* renamed from: o, reason: collision with root package name */
    public yf5.a f204575o;

    /* renamed from: q, reason: collision with root package name */
    public final Looper f204577q;

    /* renamed from: m, reason: collision with root package name */
    public long f204573m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f204574n = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f204576p = -1;

    /* renamed from: r, reason: collision with root package name */
    public WebChromeClient.CustomViewCallback f204578r = null;

    /* renamed from: s, reason: collision with root package name */
    public boolean f204579s = false;

    public v(WebView webView) throws Throwable {
        WebChromeClient webChromeClient = new WebChromeClient() { // from class: com.tencent.xweb.sys.SysWebView$2
            @Override // android.webkit.WebChromeClient
            public View getVideoLoadingProgressView() {
                v vVar = this.f204534a;
                s0 s0Var = vVar.f204570g;
                return s0Var != null ? s0Var.a() : LayoutInflater.from(vVar.f204567d.getContext()).inflate(R.layout.xweb_video_progress, (ViewGroup) null);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                s0 s0Var = this.f204534a.f204570g;
                return s0Var != null ? s0Var.b(consoleMessage) : super.onConsoleMessage(consoleMessage);
            }

            @Override // android.webkit.WebChromeClient
            public void onGeolocationPermissionsHidePrompt() {
                w3.f("SysWebView", "onGeolocationPermissionsHidePrompt");
                s0 s0Var = this.f204534a.f204570g;
                if (s0Var != null) {
                    s0Var.f();
                } else {
                    super.onGeolocationPermissionsHidePrompt();
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
                w3.f("SysWebView", "onGeolocationPermissionsShowPrompt");
                s0 s0Var = this.f204534a.f204570g;
                if (s0Var != null) {
                    s0Var.g(str, callback);
                } else {
                    super.onGeolocationPermissionsShowPrompt(str, callback);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onHideCustomView() {
                w3.f("SysWebView", "onHideCustomView");
                v vVar = this.f204534a;
                vVar.f204578r = null;
                vVar.f204579s = false;
                s0 s0Var = vVar.f204570g;
                if (s0Var != null ? s0Var.d() : false) {
                    w3.f("SysWebView", "onHideCustomView, isHandled:true");
                    return;
                }
                yf5.a aVar = vVar.f204575o;
                if (aVar != null) {
                    aVar.e();
                    return;
                }
                s0 s0Var2 = vVar.f204570g;
                if (s0Var2 != null) {
                    s0Var2.h();
                } else {
                    super.onHideCustomView();
                }
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsAlert(android.webkit.WebView webView2, String str, String str2, JsResult jsResult) {
                w3.f("SysWebView", "onJsAlert");
                v vVar = this.f204534a;
                s0 s0Var = vVar.f204570g;
                return s0Var != null ? s0Var.i(vVar.f204567d, str, str2, new i(jsResult)) : super.onJsAlert(webView2, str, str2, jsResult);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsConfirm(android.webkit.WebView webView2, String str, String str2, JsResult jsResult) {
                w3.f("SysWebView", "onJsConfirm");
                v vVar = this.f204534a;
                s0 s0Var = vVar.f204570g;
                return s0Var != null ? s0Var.j(vVar.f204567d, str, str2, new i(jsResult)) : super.onJsConfirm(webView2, str, str2, jsResult);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsPrompt(android.webkit.WebView webView2, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                w3.f("SysWebView", "onJsPrompt");
                v vVar = this.f204534a;
                s0 s0Var = vVar.f204570g;
                return s0Var != null ? s0Var.k(vVar.f204567d, str, str2, str3, new h(jsPromptResult)) : super.onJsPrompt(webView2, str, str2, str3, jsPromptResult);
            }

            @Override // android.webkit.WebChromeClient
            public void onPermissionRequest(PermissionRequest permissionRequest) {
                w3.f("SysWebView", "onPermissionRequest");
                s0 s0Var = this.f204534a.f204570g;
                if (s0Var != null) {
                    s0Var.l(permissionRequest);
                } else {
                    super.onPermissionRequest(permissionRequest);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
                w3.f("SysWebView", "onPermissionRequestCanceled");
                s0 s0Var = this.f204534a.f204570g;
                if (s0Var != null) {
                    s0Var.m(permissionRequest);
                } else {
                    super.onPermissionRequestCanceled(permissionRequest);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(android.webkit.WebView webView2, int i16) {
                v vVar = this.f204534a;
                s0 s0Var = vVar.f204570g;
                if (s0Var != null) {
                    s0Var.n(vVar.f204567d, i16);
                } else {
                    super.onProgressChanged(webView2, i16);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(android.webkit.WebView webView2, String str) {
                w3.f("SysWebView", "onReceivedTitle: " + str);
                v vVar = this.f204534a;
                yf5.a aVar = vVar.f204575o;
                if (aVar != null) {
                    aVar.g(true, vVar.f204567d.getFullscreenVideoKind() == c1.HOOK_EVALUTE_JS);
                }
                s0 s0Var = vVar.f204570g;
                if (s0Var != null) {
                    s0Var.o(vVar.f204567d, str);
                } else {
                    super.onReceivedTitle(webView2, str);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                w3.f("SysWebView", "onShowCustomView");
                v vVar = this.f204534a;
                vVar.f204578r = customViewCallback;
                vVar.f204579s = true;
                s0 s0Var = vVar.f204570g;
                boolean zC = s0Var != null ? s0Var.c(view, customViewCallback) : false;
                n1 n1Var = t0.f247072c;
                if (n1Var != null) {
                    n1Var.b(577L, 56L, 1L);
                    t0.f247072c.b(1749L, 5L, 1L);
                }
                if (zC) {
                    w3.f("SysWebView", "onShowCustomView, isHandled:true");
                    return;
                }
                yf5.a aVar = vVar.f204575o;
                if (aVar != null) {
                    t0.r(f1.WV_KIND_SYS, aVar instanceof a1, vVar.getUrl());
                    vVar.f204575o.b(view, customViewCallback);
                    return;
                }
                s0 s0Var2 = vVar.f204570g;
                if (s0Var2 != null) {
                    s0Var2.p(view, customViewCallback);
                } else {
                    super.onShowCustomView(view, customViewCallback);
                }
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(android.webkit.WebView webView2, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                w3.f("SysWebView", "onShowFileChooser last method");
                v vVar = this.f204534a;
                s0 s0Var = vVar.f204570g;
                return s0Var != null ? s0Var.q(vVar.f204567d, valueCallback, new g(fileChooserParams)) : super.onShowFileChooser(webView2, valueCallback, fileChooserParams);
            }

            public void openFileChooser(ValueCallback<Uri> valueCallback) {
                w3.f("SysWebView", "openFileChooser with one param");
                s0 s0Var = this.f204534a.f204570g;
                if (s0Var != null) {
                    s0Var.r(valueCallback, null, null);
                } else {
                    valueCallback.onReceiveValue(null);
                }
            }

            public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
                w3.f("SysWebView", "openFileChooser with two param");
                s0 s0Var = this.f204534a.f204570g;
                if (s0Var != null) {
                    s0Var.r(valueCallback, str, null);
                } else {
                    valueCallback.onReceiveValue(null);
                }
            }

            public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
                w3.f("SysWebView", "openFileChooser with three param");
                s0 s0Var = this.f204534a.f204570g;
                if (s0Var != null) {
                    s0Var.r(valueCallback, str, str2);
                } else {
                    valueCallback.onReceiveValue(null);
                }
            }
        };
        t tVar = new t(this);
        this.f204567d = webView;
        this.f204577q = Looper.myLooper();
        f204566t = webView.getContext().getApplicationInfo().targetSdkVersion >= 18;
        u uVar = new u(this, webView.getContext());
        this.f204568e = uVar;
        if (r5.n.a(Features.MULTI_PROFILE) && !o2.f204354c.equals("Default")) {
            String str = o2.f204354c;
            int i16 = r5.m.f342044a;
            if (!e0.f351883g.b()) {
                throw e0.a();
            }
            g0.f351885a.createWebView(uVar).setProfile(str);
        }
        uVar.setBackgroundColor(0);
        getSettings();
        uVar.setWebChromeClient(webChromeClient);
        uVar.setWebViewClient(tVar);
        if (webView.getContext() instanceof Activity) {
            a((Activity) webView.getContext());
        } else {
            a(null);
        }
    }

    @Override // zf5.f
    public boolean J() {
        return this.f204568e.overlayHorizontalScrollbar();
    }

    @Override // zf5.f
    public void X(boolean z16) {
        yf5.a aVar = this.f204575o;
        if (aVar != null) {
            aVar.i(z16);
        }
    }

    @Override // zf5.f
    public boolean Z() {
        return false;
    }

    public final void a(Activity activity) throws Throwable {
        w3.f("SysWebView", "initFullscreenVideo, kind:" + getFullscreenVideoKind() + ", activity:" + activity);
        if (getFullscreenVideoKind() == c1.NOT_HOOK) {
            return;
        }
        WebView webView = this.f204567d;
        f1 currentInstanceWebCoreType = webView.getCurrentInstanceWebCoreType();
        String strA = yf5.g.a();
        u uVar = this.f204568e;
        this.f204575o = yf5.c1.a(currentInstanceWebCoreType, activity, webView, uVar, strA);
        if (getFullscreenVideoKind() == c1.HOOK_EVALUTE_JS) {
            this.f204575o.j(uVar);
        }
    }

    @Override // zf5.f
    public void addJavascriptInterface(Object obj, String str) {
        this.f204568e.addJavascriptInterface(obj, str);
    }

    @Override // zf5.f
    public boolean canGoBack() {
        return this.f204568e.canGoBack();
    }

    @Override // zf5.f
    public boolean canGoForward() {
        return this.f204568e.canGoForward();
    }

    @Override // zf5.f
    public void captureLongScreenshot(Rect rect, ValueCallback valueCallback) {
        if (rect == null || valueCallback == null) {
            return;
        }
        valueCallback.onReceiveValue(new n2(-1));
    }

    @Override // zf5.f
    public void clearHistory() {
        this.f204568e.clearHistory();
    }

    @Override // zf5.f
    public void clearMatches() {
        this.f204568e.clearMatches();
    }

    @Override // zf5.f
    public void clearSslPreferences() {
        this.f204568e.clearSslPreferences();
    }

    @Override // zf5.f
    public void clearView() {
        this.f204568e.clearView();
    }

    @Override // zf5.f
    public void destroy() {
        this.f204568e.destroy();
    }

    @Override // zf5.f
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        if (str == null) {
            return;
        }
        this.f204568e.evaluateJavascript(str, valueCallback);
    }

    @Override // zf5.f
    public void findAllAsync(String str) {
        this.f204568e.findAllAsync(str);
    }

    @Override // zf5.f
    public void findNext(boolean z16) {
        this.f204568e.findNext(z16);
    }

    @Override // zf5.f
    public Bitmap g() {
        u uVar = this.f204568e;
        int height = uVar.getHeight();
        int width = uVar.getWidth();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/xweb/sys/SysWebView", "captureBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/xweb/sys/SysWebView", "captureBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        uVar.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    @Override // zf5.f
    public String getAbstractInfo() {
        return getVersionInfo();
    }

    @Override // zf5.f
    public SslCertificate getCertificate() {
        return this.f204568e.getCertificate();
    }

    @Override // zf5.f
    public int getContentHeight() {
        return this.f204568e.getContentHeight();
    }

    @Override // zf5.f
    public Bitmap getFavicon() {
        return this.f204568e.getFavicon();
    }

    @Override // zf5.f
    public c1 getFullscreenVideoKind() {
        return com.tencent.xweb.b.m().l(WebView.getModuleName());
    }

    @Override // zf5.f
    public d1 getHitTestResult() {
        WebView.HitTestResult hitTestResult = this.f204568e.getHitTestResult();
        d1 d1Var = new d1();
        d1Var.f204228a = hitTestResult.getType();
        d1Var.f204229b = hitTestResult.getExtra();
        return d1Var;
    }

    @Override // zf5.f
    public void getImageFromDiskCache(String str, ValueCallback valueCallback) {
        if (valueCallback == null) {
            return;
        }
        valueCallback.onReceiveValue(null);
    }

    @Override // zf5.f
    public String getOriginalUrl() {
        return this.f204568e.getOriginalUrl();
    }

    @Override // zf5.f
    public int getProgress() {
        return this.f204568e.getProgress();
    }

    @Override // zf5.f
    public float getScale() {
        return this.f204568e.getScale();
    }

    @Override // zf5.f
    public int getScrollHeight() {
        return this.f204568e.a();
    }

    @Override // zf5.f
    public z0 getSettings() {
        u0 u0Var = com.tencent.xweb.t0.f204586a;
        if (x3.f().getBoolean("bEnableCheckThread", false) && this.f204577q != null && Looper.myLooper() != this.f204577q) {
            Throwable th6 = new Throwable("A WebView method was called on thread '" + Thread.currentThread().getName() + "'. All WebView methods must be called on the same thread. (Expected Looper " + this.f204577q + " called on " + Looper.myLooper() + ", FYI main Looper is " + Looper.getMainLooper() + ")");
            String stackTraceString = Log.getStackTraceString(th6);
            StringBuilder sb6 = new StringBuilder("checkThread error:");
            sb6.append(stackTraceString);
            w3.g("SysWebView", sb6.toString());
            dg5.g.a(3, stackTraceString, 3, "");
            if (f204566t) {
                throw new RuntimeException(th6);
            }
        }
        w wVar = this.f204572i;
        if (wVar != null) {
            return wVar;
        }
        u uVar = this.f204568e;
        if (uVar == null) {
            return null;
        }
        w wVar2 = new w(uVar);
        this.f204572i = wVar2;
        return wVar2;
    }

    @Override // zf5.f
    public TextClassifier getTextClassifier() {
        if (Build.VERSION.SDK_INT >= 27) {
            return this.f204568e.getTextClassifier();
        }
        return null;
    }

    @Override // zf5.f
    public String getTitle() {
        return this.f204568e.getTitle();
    }

    @Override // zf5.f
    public ViewGroup getTopView() {
        return this.f204568e;
    }

    @Override // zf5.f
    public String getUrl() {
        return this.f204568e.getUrl();
    }

    @Override // zf5.f
    public String getVersionInfo() {
        return "sys, sdkver:20250904, sysver:" + gg5.f.a();
    }

    @Override // zf5.f
    public View getView() {
        return this.f204568e;
    }

    @Override // zf5.f
    public int getVisibleTitleHeight() {
        Object objB = k0.b(this.f204568e, "getVisibleTitleHeight");
        if (objB == null) {
            return 0;
        }
        return ((Integer) objB).intValue();
    }

    @Override // zf5.f
    public s0 getWebChromeClient() {
        return this.f204570g;
    }

    @Override // zf5.f
    public int getWebScrollX() {
        return this.f204568e.getScrollX();
    }

    @Override // zf5.f
    public int getWebScrollY() {
        return this.f204568e.getScrollY();
    }

    @Override // zf5.f
    public g1 getWebViewCallbackClient() {
        return this.f204571h;
    }

    @Override // zf5.f
    public h1 getWebViewClient() {
        return this.f204569f;
    }

    @Override // zf5.f
    public Looper getWebViewLooper() {
        return this.f204577q;
    }

    @Override // zf5.f
    public m1 getWebViewRenderProcessClient() {
        return null;
    }

    @Override // zf5.f
    public View getWebViewUI() {
        return this.f204568e;
    }

    @Override // zf5.f
    public void goBack() {
        this.f204568e.goBack();
    }

    @Override // zf5.f
    public void goForward() {
        this.f204568e.goForward();
    }

    @Override // zf5.f
    public void loadData(String str, String str2, String str3) {
        this.f204568e.loadData(str, str2, str3);
    }

    @Override // zf5.f
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.f204568e.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // zf5.f
    public void loadUrl(String str) {
        this.f204568e.loadUrl(str);
    }

    @Override // zf5.f
    public void m() {
        WebChromeClient.CustomViewCallback customViewCallback = this.f204578r;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
    }

    @Override // zf5.f
    public void onHide() {
        this.f204568e.onPause();
    }

    @Override // zf5.f
    public void onPause() {
        this.f204568e.onPause();
    }

    @Override // zf5.f
    public void onResume() {
        this.f204568e.onResume();
    }

    @Override // zf5.f
    public void onShow() {
        this.f204568e.onPause();
    }

    @Override // zf5.f
    public void reload() {
        this.f204568e.reload();
    }

    @Override // zf5.f
    public void removeJavascriptInterface(String str) {
        this.f204568e.removeJavascriptInterface(str);
    }

    @Override // zf5.f
    public boolean s() {
        return this.f204579s;
    }

    @Override // zf5.f
    public boolean savePage(String str, String str2, int i16) {
        return false;
    }

    @Override // zf5.f
    public void setAudioMuted(boolean z16) {
    }

    @Override // zf5.f
    public void setBottomHeight(int i16) {
        w3.c("SysWebView", "setBottomHeight not implement");
    }

    @Override // zf5.f
    public void setDownloadListener(DownloadListener downloadListener) {
        this.f204568e.setDownloadListener(downloadListener);
    }

    @Override // zf5.f
    public void setFindListener(WebView.FindListener findListener) {
        this.f204568e.setFindListener(findListener);
    }

    @Override // zf5.f
    public void setHorizontalScrollBarEnabled(boolean z16) {
        this.f204568e.setHorizontalScrollBarEnabled(z16);
    }

    @Override // zf5.f
    public void setHorizontalScrollbarOverlay(boolean z16) {
        this.f204568e.setHorizontalScrollbarOverlay(z16);
    }

    @Override // zf5.f
    public void setInitialScale(int i16) {
        this.f204568e.setInitialScale(i16);
    }

    @Override // zf5.f
    public void setInputOutOfKeyboardEnable(boolean z16) {
    }

    @Override // zf5.f
    public void setJSExceptionListener(l1 l1Var) {
    }

    @Override // zf5.f
    public void setNetworkAvailable(boolean z16) {
        this.f204568e.setNetworkAvailable(z16);
    }

    @Override // zf5.f
    public void setPictureListener(WebView.PictureListener pictureListener) {
    }

    @Override // zf5.f
    public void setTextClassifier(TextClassifier textClassifier) {
        if (Build.VERSION.SDK_INT >= 27) {
            this.f204568e.setTextClassifier(textClassifier);
        }
    }

    @Override // zf5.f
    public void setVerticalScrollBarEnabled(boolean z16) {
        this.f204568e.setVerticalScrollBarEnabled(z16);
    }

    @Override // zf5.f
    public void setVerticalScrollbarOverlay(boolean z16) {
        this.f204568e.setVerticalScrollbarOverlay(z16);
    }

    @Override // zf5.f
    public void setWebChromeClient(s0 s0Var) {
        this.f204570g = s0Var;
    }

    @Override // zf5.f
    public void setWebContentsSize(int i16, int i17) {
    }

    @Override // zf5.f
    public void setWebViewCallbackClient(g1 g1Var) {
        this.f204571h = g1Var;
    }

    @Override // zf5.f
    public void setWebViewClient(h1 h1Var) {
        this.f204569f = h1Var;
    }

    @Override // zf5.f
    public void setWebViewClientExtension(ProxyWebViewClientExtension proxyWebViewClientExtension) {
    }

    @Override // zf5.f
    public void setXWebKeyEventHandler(XWebKeyEventHandler xWebKeyEventHandler) {
    }

    @Override // zf5.f
    public void smoothScroll(int i16, int i17, long j16) {
    }

    @Override // zf5.f
    public void stopLoading() {
        this.f204568e.stopLoading();
    }

    @Override // zf5.f
    public void u(Executor executor, m1 m1Var) {
    }

    @Override // zf5.f
    public boolean v(int i16) {
        return i16 == 2006 || i16 == 2012;
    }

    @Override // zf5.f
    public o0 w0(VideoJsCallback videoJsCallback) {
        yf5.a aVar = this.f204575o;
        if (aVar != null && aVar.f(videoJsCallback)) {
            return new s(this);
        }
        w3.f("SysWebView", "setVideoJsCallback not support");
        return null;
    }

    @Override // zf5.f
    public boolean x0(String str, String str2, String str3, GetImageBitmapToFileFinishedCallback getImageBitmapToFileFinishedCallback) {
        return false;
    }

    @Override // zf5.f
    public boolean y() {
        return this.f204568e.getScrollY() == 0;
    }

    @Override // zf5.f
    public boolean zoomIn() {
        return this.f204568e.zoomIn();
    }

    @Override // zf5.f
    public boolean zoomOut() {
        return this.f204568e.zoomOut();
    }

    @Override // zf5.f
    public void loadUrl(String str, Map map) {
        this.f204568e.loadUrl(str, map);
    }
}
