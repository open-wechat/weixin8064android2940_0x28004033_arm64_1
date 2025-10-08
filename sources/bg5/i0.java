package bg5;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.http.SslCertificate;
import android.os.Looper;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.textclassifier.TextClassifier;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import com.tencent.xweb.GetImageBitmapToFileFinishedCallback;
import com.tencent.xweb.VideoJsCallback;
import com.tencent.xweb.WebView;
import com.tencent.xweb.XWebKeyEventHandler;
import com.tencent.xweb.b3;
import com.tencent.xweb.c3;
import com.tencent.xweb.d1;
import com.tencent.xweb.g1;
import com.tencent.xweb.g3;
import com.tencent.xweb.h1;
import com.tencent.xweb.internal.ProxyWebViewClientExtension;
import com.tencent.xweb.l1;
import com.tencent.xweb.m1;
import com.tencent.xweb.o0;
import com.tencent.xweb.pinus.PSContextWrapper;
import com.tencent.xweb.pinus.PSCoreWrapper;
import com.tencent.xweb.s0;
import com.tencent.xweb.t0;
import com.tencent.xweb.u0;
import com.tencent.xweb.z0;
import gg5.o3;
import gg5.w3;
import gg5.x3;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.xwalk.core.XWalkEnvironment;
import yf5.c1;

/* loaded from: classes6.dex */
public class i0 implements zf5.f, b3 {
    public static volatile boolean C;
    public final Looper A;
    public final ProxyWebViewClientExtension B;

    /* renamed from: d */
    public final WebView f15762d;

    /* renamed from: e */
    public final j0 f15763e;

    /* renamed from: f */
    public final h0 f15764f;

    /* renamed from: g */
    public final AbsoluteLayout f15765g;

    /* renamed from: h */
    public h1 f15766h;

    /* renamed from: i */
    public s0 f15767i;

    /* renamed from: m */
    public g1 f15768m;

    /* renamed from: n */
    public final int f15769n;

    /* renamed from: t */
    public final g3 f15775t;

    /* renamed from: u */
    public yf5.a f15776u;

    /* renamed from: v */
    public final c3 f15777v;

    /* renamed from: o */
    public long f15770o = 0;

    /* renamed from: p */
    public boolean f15771p = false;

    /* renamed from: q */
    public boolean f15772q = false;

    /* renamed from: r */
    public int f15773r = 0;

    /* renamed from: s */
    public ProxyWebViewClientExtension f15774s = new ProxyWebViewClientExtension();

    /* renamed from: w */
    public WebChromeClient.CustomViewCallback f15778w = null;

    /* renamed from: x */
    public boolean f15779x = false;

    /* renamed from: y */
    public boolean f15780y = false;

    /* renamed from: z */
    public boolean f15781z = false;

    public i0(WebView webView) {
        b0 b0Var = new b0(this);
        d0 d0Var = new d0(this);
        e0 e0Var = new e0(this);
        this.B = e0Var;
        this.A = Looper.myLooper();
        C = webView.getContext().getApplicationInfo().targetSdkVersion >= 18;
        int iD = XWalkEnvironment.d();
        this.f15769n = iD;
        PSContextWrapper pSContextWrapper = new PSContextWrapper(webView.getContext(), iD);
        h0 h0Var = new h0(this, pSContextWrapper);
        this.f15764f = h0Var;
        AbsoluteLayout absoluteLayout = new AbsoluteLayout(pSContextWrapper);
        this.f15765g = absoluteLayout;
        h0Var.getContentView().addView(absoluteLayout);
        h0Var.setCustomOnScrollChangedListener(new y(this));
        h0Var.setCustomOnOverScrolledListener(new z(this));
        h0Var.setBackgroundColor(0);
        this.f15762d = webView;
        this.f15763e = new j0(h0Var);
        h0Var.setWebChromeClient(b0Var);
        h0Var.setWebViewClient(d0Var);
        this.f15775t = new g3(this);
        h0Var.setProxyWebViewClientExtension(e0Var);
        this.f15777v = new c3(webView, this);
        Context context = h0Var.getContext();
        w3.f("PinusWebView", "initFullscreenVideo, kind:" + getFullscreenVideoKind() + ", activity:" + context);
        this.f15776u = c1.a(webView.getCurrentInstanceWebCoreType(), context, webView, h0Var, yf5.g.a());
        if (getFullscreenVideoKind() == com.tencent.xweb.c1.HOOK_EVALUTE_JS) {
            this.f15776u.j(h0Var);
        }
    }

    @Override // zf5.f
    public boolean J() {
        int scrollBarStyle = this.f15764f.getScrollBarStyle();
        return scrollBarStyle == 0 || scrollBarStyle == 33554432;
    }

    @Override // zf5.f
    public void X(boolean z16) {
        yf5.a aVar = this.f15776u;
        if (aVar != null) {
            aVar.i(z16);
        }
    }

    @Override // zf5.f
    public boolean Z() {
        return v(1042);
    }

    @Override // zf5.f
    public void addJavascriptInterface(Object obj, String str) {
        this.f15764f.addJavascriptInterface(obj, str);
    }

    @Override // zf5.f
    public boolean canGoBack() {
        if (this.f15771p) {
            return false;
        }
        return this.f15764f.canGoBack();
    }

    @Override // zf5.f
    public boolean canGoForward() {
        return this.f15764f.canGoForward();
    }

    @Override // zf5.f
    public void captureLongScreenshot(Rect rect, ValueCallback valueCallback) {
        Objects.toString(rect);
        Objects.toString(valueCallback);
        if (rect == null || valueCallback == null) {
            Objects.toString(rect);
            Objects.toString(valueCallback);
        } else {
            this.f15764f.captureLongScreenshot(rect, new f0(this, valueCallback));
        }
    }

    @Override // zf5.f
    public void clearHistory() {
        this.f15764f.clearHistory();
    }

    @Override // zf5.f
    public void clearMatches() {
        this.f15764f.clearMatches();
    }

    @Override // zf5.f
    public void clearSslPreferences() {
        this.f15764f.clearSslPreferences();
    }

    @Override // zf5.f
    public void clearView() {
        this.f15764f.clearView();
    }

    @Override // zf5.f
    public void destroy() {
        this.f15764f.destroy();
    }

    @Override // zf5.f
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        this.f15764f.evaluateJavascript(str, valueCallback);
    }

    @Override // zf5.f
    public void findAllAsync(String str) {
        this.f15764f.findAllAsync(str);
    }

    @Override // zf5.f
    public void findNext(boolean z16) {
        this.f15764f.findNext(z16);
    }

    @Override // zf5.f
    public Bitmap g() {
        w3.f("PinusWebView", "captureBitmap, start");
        View childAt = ((ViewGroup) ((ViewGroup) this.f15764f.getChildAt(0)).getChildAt(0)).getChildAt(0);
        if (!(childAt instanceof TextureView)) {
            return null;
        }
        Bitmap bitmap = ((TextureView) childAt).getBitmap();
        w3.f("PinusWebView", "captureBitmap, bitmap:" + bitmap);
        return bitmap;
    }

    @Override // zf5.f
    public String getAbstractInfo() {
        StringBuilder sb6 = new StringBuilder("pinus, sdk ver = 20250904\napk ver = ");
        sb6.append(XWalkEnvironment.d());
        sb6.append("\ndetail = ");
        o3 o3Var = XWalkEnvironment.f321770d;
        sb6.append(o3Var != null ? o3Var.f247048b : "");
        return sb6.toString();
    }

    @Override // zf5.f
    public SslCertificate getCertificate() {
        return this.f15764f.getCertificate();
    }

    @Override // zf5.f
    public int getContentHeight() {
        return this.f15764f.getContentHeight();
    }

    @Override // zf5.f
    public Bitmap getFavicon() {
        return this.f15764f.getFavicon();
    }

    @Override // zf5.f
    public com.tencent.xweb.c1 getFullscreenVideoKind() {
        return com.tencent.xweb.b.m().l(WebView.getModuleName());
    }

    @Override // zf5.f
    public d1 getHitTestResult() {
        int iIntValue;
        String str;
        gg5.j0 j0Var;
        gg5.j0 j0Var2;
        d1 d1Var = new d1();
        com.tencent.xweb.pinus.sdk.e hitTestResult = this.f15764f.getHitTestResult();
        com.tencent.xweb.pinus.sdk.f fVar = (com.tencent.xweb.pinus.sdk.f) hitTestResult;
        fVar.getClass();
        try {
            synchronized (fVar) {
                j0Var2 = fVar.f204433c;
                if (j0Var2 == null) {
                    j0Var2 = new gg5.j0(fVar.f204431a, "getType", new Class[0]);
                    fVar.f204433c = j0Var2;
                }
            }
            iIntValue = ((Integer) j0Var2.b(new Object[0])).intValue();
        } catch (UnsupportedOperationException unused) {
            iIntValue = 0;
        }
        d1Var.f204228a = iIntValue;
        com.tencent.xweb.pinus.sdk.f fVar2 = (com.tencent.xweb.pinus.sdk.f) hitTestResult;
        try {
            synchronized (fVar2) {
                j0Var = fVar2.f204432b;
                if (j0Var == null) {
                    j0Var = new gg5.j0(fVar2.f204431a, "getExtra", new Class[0]);
                    fVar2.f204432b = j0Var;
                }
            }
            str = (String) j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused2) {
            str = null;
        }
        d1Var.f204229b = str;
        return d1Var;
    }

    @Override // zf5.f
    public void getImageFromDiskCache(String str, ValueCallback valueCallback) {
        if (valueCallback == null) {
            return;
        }
        this.f15764f.getImageFromDiskCache(str, new g0(this, valueCallback));
    }

    @Override // zf5.f
    public String getOriginalUrl() {
        return this.f15764f.getOriginalUrl();
    }

    @Override // zf5.f
    public int getProgress() {
        return this.f15764f.getProgress();
    }

    @Override // zf5.f
    public float getScale() {
        return this.f15764f.getScale();
    }

    @Override // zf5.f
    public int getScrollHeight() {
        return this.f15764f.computeVerticalScrollRange();
    }

    @Override // zf5.f
    public z0 getSettings() {
        u0 u0Var = t0.f204586a;
        if (x3.f().getBoolean("bEnableCheckThread", false) && this.A != null && Looper.myLooper() != this.A) {
            Throwable th6 = new Throwable("A WebView method was called on thread '" + Thread.currentThread().getName() + "'. All WebView methods must be called on the same thread. (Expected Looper " + this.A + " called on " + Looper.myLooper() + ", FYI main Looper is " + Looper.getMainLooper() + ")");
            String stackTraceString = Log.getStackTraceString(th6);
            StringBuilder sb6 = new StringBuilder("checkThread error:");
            sb6.append(stackTraceString);
            w3.g("PinusWebView", sb6.toString());
            dg5.g.a(3, stackTraceString, 4, "");
            if (C) {
                throw new RuntimeException(th6);
            }
        }
        return this.f15763e;
    }

    @Override // zf5.f
    public TextClassifier getTextClassifier() {
        return null;
    }

    @Override // zf5.f
    public String getTitle() {
        return this.f15764f.getTitle();
    }

    @Override // zf5.f
    public ViewGroup getTopView() {
        return this.f15765g;
    }

    @Override // zf5.f
    public String getUrl() {
        return this.f15764f.getUrl();
    }

    @Override // zf5.f
    public String getVersionInfo() {
        return "pinus, sdkver:20250904, apkver:" + this.f15769n;
    }

    @Override // zf5.f
    public View getView() {
        return this.f15764f;
    }

    @Override // zf5.f
    public int getVisibleTitleHeight() {
        return 0;
    }

    @Override // zf5.f
    public s0 getWebChromeClient() {
        return this.f15767i;
    }

    @Override // zf5.f
    public int getWebScrollX() {
        h0 h0Var = this.f15764f;
        return h0Var instanceof com.tencent.xweb.pinus.sdk.WebView ? h0Var.computeHorizontalScrollOffset() : h0Var.getScrollX();
    }

    @Override // zf5.f
    public int getWebScrollY() {
        return this.f15764f.computeVerticalScrollOffset();
    }

    @Override // zf5.f
    public g1 getWebViewCallbackClient() {
        return this.f15768m;
    }

    @Override // zf5.f
    public h1 getWebViewClient() {
        return this.f15766h;
    }

    @Override // zf5.f
    public Looper getWebViewLooper() {
        return this.A;
    }

    @Override // zf5.f
    public m1 getWebViewRenderProcessClient() {
        return null;
    }

    @Override // zf5.f
    public View getWebViewUI() {
        return this.f15764f;
    }

    @Override // zf5.f
    public void goBack() {
        this.f15764f.goBack();
    }

    @Override // zf5.f
    public void goForward() {
        this.f15764f.goForward();
    }

    @Override // zf5.f
    public void loadData(String str, String str2, String str3) {
        this.f15764f.loadData(str, str2, str3);
    }

    @Override // zf5.f
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.f15764f.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // zf5.f
    public void loadUrl(String str) {
        h0 h0Var = this.f15764f;
        if (str != null && str.trim().startsWith("javascript:")) {
            h0Var.evaluateJavascript(str, null);
        } else {
            this.f15771p = false;
            h0Var.loadUrl(str);
        }
    }

    @Override // zf5.f
    public void m() {
        WebChromeClient.CustomViewCallback customViewCallback = this.f15778w;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
    }

    @Override // zf5.f
    public void onHide() {
        this.f15764f.onHide();
    }

    @Override // zf5.f
    public void onPause() {
        this.f15764f.onPause();
    }

    @Override // zf5.f
    public void onResume() {
        this.f15764f.onResume();
    }

    @Override // zf5.f
    public void onShow() {
        this.f15764f.onShow();
    }

    @Override // zf5.f
    public void reload() {
        this.f15764f.reload();
    }

    @Override // zf5.f
    public void removeJavascriptInterface(String str) {
        this.f15764f.removeJavascriptInterface(str);
    }

    @Override // zf5.f
    public boolean s() {
        return this.f15779x;
    }

    @Override // zf5.f
    public boolean savePage(String str, String str2, int i16) {
        return this.f15764f.savePage(str, str2, i16);
    }

    @Override // zf5.f
    public void setAudioMuted(boolean z16) {
        this.f15764f.setAudioMuted(z16);
    }

    @Override // zf5.f
    public void setBottomHeight(int i16) {
        this.f15764f.setBottomHeight(i16);
    }

    @Override // zf5.f
    public void setDownloadListener(DownloadListener downloadListener) {
        this.f15764f.setDownloadListener(downloadListener);
    }

    @Override // zf5.f
    public void setFindListener(WebView.FindListener findListener) {
        this.f15764f.setFindListener(findListener);
    }

    @Override // zf5.f
    public void setHorizontalScrollBarEnabled(boolean z16) {
        this.f15764f.setHorizontalScrollBarEnable(z16);
    }

    @Override // zf5.f
    public void setHorizontalScrollbarOverlay(boolean z16) {
    }

    @Override // zf5.f
    public void setInitialScale(int i16) {
        this.f15764f.setInitialScale(i16);
    }

    @Override // zf5.f
    public void setInputOutOfKeyboardEnable(boolean z16) {
        this.f15764f.setInputOutOfKeyboardEnable(z16);
    }

    @Override // zf5.f
    public void setJSExceptionListener(l1 l1Var) {
    }

    @Override // zf5.f
    public void setNetworkAvailable(boolean z16) {
        this.f15764f.setNetworkAvailable(z16);
    }

    @Override // zf5.f
    public void setPictureListener(WebView.PictureListener pictureListener) {
    }

    @Override // zf5.f
    public void setTextClassifier(TextClassifier textClassifier) {
    }

    @Override // zf5.f
    public void setVerticalScrollBarEnabled(boolean z16) {
        this.f15764f.setVerticalScrollBarEnable(z16);
    }

    @Override // zf5.f
    public void setVerticalScrollbarOverlay(boolean z16) {
    }

    @Override // zf5.f
    public void setWebChromeClient(s0 s0Var) {
        this.f15767i = s0Var;
    }

    @Override // zf5.f
    public void setWebContentsSize(int i16, int i17) {
        this.f15764f.setWebContentsSize(i16, i17);
    }

    @Override // zf5.f
    public void setWebViewCallbackClient(g1 g1Var) {
        this.f15768m = g1Var;
    }

    @Override // zf5.f
    public void setWebViewClient(h1 h1Var) {
        this.f15766h = h1Var;
    }

    @Override // zf5.f
    public void setWebViewClientExtension(ProxyWebViewClientExtension proxyWebViewClientExtension) {
        this.f15774s = proxyWebViewClientExtension;
        this.f15764f.setProxyWebViewClientExtension(this.B);
    }

    @Override // zf5.f
    public void setXWebKeyEventHandler(XWebKeyEventHandler xWebKeyEventHandler) {
        Object bridge;
        h0 h0Var = this.f15764f;
        if (h0Var == null) {
            w3.c("PinusWebView", "getPinusBridge, mWebview is null");
            bridge = null;
        } else {
            bridge = h0Var.getBridge();
        }
        k.f15783a.g(80015, new Object[]{bridge, xWebKeyEventHandler});
    }

    @Override // zf5.f
    public void smoothScroll(int i16, int i17, long j16) {
        this.f15764f.smoothScroll(i16, i17, j16);
    }

    @Override // zf5.f
    public void stopLoading() {
        this.f15764f.stopLoading();
    }

    @Override // zf5.f
    public void u(Executor executor, m1 m1Var) {
    }

    @Override // zf5.f
    public boolean v(int i16) {
        return PSCoreWrapper.getInstance().hasFeature(i16);
    }

    @Override // zf5.f
    public o0 w0(VideoJsCallback videoJsCallback) {
        yf5.a aVar = this.f15776u;
        if (aVar != null && aVar.f(videoJsCallback)) {
            return new a0(this);
        }
        w3.f("PinusWebView", "setVideoJsCallback not support");
        return null;
    }

    @Override // zf5.f
    public boolean x0(String str, String str2, String str3, GetImageBitmapToFileFinishedCallback getImageBitmapToFileFinishedCallback) {
        return this.f15764f.getImageBitmapToFile(str, str2, str3, getImageBitmapToFileFinishedCallback);
    }

    @Override // zf5.f
    public boolean y() {
        boolean z16 = this.f15772q;
        h0 h0Var = this.f15764f;
        return (h0Var instanceof com.tencent.xweb.pinus.sdk.WebView ? h0Var.computeVerticalScrollOffset() : h0Var.getScrollY()) == 0 && z16;
    }

    @Override // zf5.f
    public boolean zoomIn() {
        return this.f15764f.zoomIn();
    }

    @Override // zf5.f
    public boolean zoomOut() {
        return this.f15764f.zoomOut();
    }

    @Override // zf5.f
    public void loadUrl(String str, Map map) {
        this.f15764f.loadUrl(str, map);
    }
}
