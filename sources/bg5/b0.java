package bg5;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import com.tencent.xweb.c1;
import com.tencent.xweb.c3;
import com.tencent.xweb.f1;
import com.tencent.xweb.internal.ProxyWebViewClientExtension;
import com.tencent.xweb.n1;
import com.tencent.xweb.pinus.sdk.WebChromeClient;
import com.tencent.xweb.pinus.sdk.WebView;
import com.tencent.xweb.s0;
import com.tencent.xwebsdk.R;
import gg5.t0;
import gg5.w3;
import java.util.HashMap;
import java.util.Map;
import yf5.a1;

/* loaded from: classes6.dex */
public class b0 extends WebChromeClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f15739a;

    public b0(i0 i0Var) {
        this.f15739a = i0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public View getVideoLoadingProgressView() {
        i0 i0Var = this.f15739a;
        s0 s0Var = i0Var.f15767i;
        return s0Var != null ? s0Var.a() : LayoutInflater.from(i0Var.f15762d.getContext()).inflate(R.layout.xweb_video_progress, (ViewGroup) null);
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        ConsoleMessage.MessageLevel messageLevel = ConsoleMessage.MessageLevel.ERROR;
        ConsoleMessage.MessageLevel messageLevel2 = consoleMessage.messageLevel();
        i0 i0Var = this.f15739a;
        if (messageLevel == messageLevel2) {
            i0Var.getClass();
        }
        s0 s0Var = i0Var.f15767i;
        return s0Var != null ? s0Var.b(consoleMessage) : super.onConsoleMessage(consoleMessage);
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z16, boolean z17, Message message) {
        i0 i0Var = this.f15739a;
        s0 s0Var = i0Var.f15767i;
        if (s0Var == null) {
            return super.onCreateWindow(webView, z16, z17, message);
        }
        com.tencent.xweb.WebView webView2 = i0Var.f15762d;
        s0Var.getClass();
        return false;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public void onExitFullscreenVideo(Bitmap bitmap) {
        w3.f("PinusWebView", "onExitFullscreenVideo");
        s0 s0Var = this.f15739a.f15767i;
        if (s0Var != null) {
            s0Var.e(bitmap);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
        w3.f("PinusWebView", "onGeolocationPermissionsHidePrompt");
        s0 s0Var = this.f15739a.f15767i;
        if (s0Var != null) {
            s0Var.f();
        } else {
            super.onGeolocationPermissionsHidePrompt();
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        w3.f("PinusWebView", "onGeolocationPermissionsShowPrompt");
        s0 s0Var = this.f15739a.f15767i;
        if (s0Var != null) {
            s0Var.g(str, callback);
        } else {
            super.onGeolocationPermissionsShowPrompt(str, callback);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public void onGetSampleString(WebView webView, Map map) {
        c3 c3Var = this.f15739a.f15777v;
        c3Var.getClass();
        Bundle bundle = new Bundle();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        w3.b("XWebTranslateLogic", "translate: OnGetSampleString orgHashMap size = " + map.size() + " resultHashMap size = " + map2.size());
        bundle.putSerializable("sample_hashmap", map2);
        ProxyWebViewClientExtension proxyWebViewClientExtension = ((i0) c3Var.f204223a).f15774s;
        if (proxyWebViewClientExtension != null) {
            proxyWebViewClientExtension.onMiscCallBack("onGetSampleString", bundle);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public void onGetTranslateString(WebView webView, Map map) {
        c3 c3Var = this.f15739a.f15777v;
        c3Var.getClass();
        Bundle bundle = new Bundle();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        w3.b("XWebTranslateLogic", "translate: onGetTranslateString orgHashMap size = " + map.size() + " resultHashMap size = " + map2.size());
        map2.size();
        bundle.putSerializable("translate_hashmap", map2);
        ProxyWebViewClientExtension proxyWebViewClientExtension = ((i0) c3Var.f204223a).f15774s;
        if (proxyWebViewClientExtension != null) {
            proxyWebViewClientExtension.onMiscCallBack("onGetTranslateString", bundle);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public void onHideCustomView() {
        w3.f("PinusWebView", "onHideCustomView");
        i0 i0Var = this.f15739a;
        i0Var.f15778w = null;
        if (i0Var.f15779x) {
            i0Var.f15779x = false;
            w3.f("PinusWebView", "onHideCustomView, mIsMediaPlaybackRequiresUserGesture:" + i0Var.f15780y + ", mIsVideoPlaybackRequiresUserGesture:" + i0Var.f15781z);
            ((com.tencent.xweb.pinus.sdk.v) i0Var.f15764f.getSettings()).a(i0Var.f15780y);
            ((com.tencent.xweb.pinus.sdk.v) i0Var.f15764f.getSettings()).b(i0Var.f15781z);
        }
        s0 s0Var = i0Var.f15767i;
        if (s0Var != null ? s0Var.d() : false) {
            w3.f("PinusWebView", "onHideCustomView isHandled:true");
            return;
        }
        i0Var.f15765g.setVisibility(0);
        yf5.a aVar = i0Var.f15776u;
        if (aVar != null) {
            aVar.e();
            return;
        }
        s0 s0Var2 = i0Var.f15767i;
        if (s0Var2 != null) {
            s0Var2.h();
        } else {
            super.onHideCustomView();
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, com.tencent.xweb.pinus.sdk.i iVar) {
        w3.f("PinusWebView", "onJsAlert, message:" + str2);
        i0 i0Var = this.f15739a;
        s0 s0Var = i0Var.f15767i;
        return s0Var != null ? s0Var.i(i0Var.f15762d, str, str2, new r(iVar)) : super.onJsAlert(webView, str, str2, iVar);
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public boolean onJsAlertInner(WebView webView, String str, String str2, Object obj) {
        return onJsAlert(webView, str, str2, new com.tencent.xweb.pinus.sdk.j(obj));
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, com.tencent.xweb.pinus.sdk.i iVar) {
        w3.f("PinusWebView", "onJsConfirm, message:" + str2);
        i0 i0Var = this.f15739a;
        s0 s0Var = i0Var.f15767i;
        return s0Var != null ? s0Var.j(i0Var.f15762d, str, str2, new r(iVar)) : super.onJsConfirm(webView, str, str2, iVar);
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public boolean onJsConfirmInner(WebView webView, String str, String str2, Object obj) {
        return onJsConfirm(webView, str, str2, new com.tencent.xweb.pinus.sdk.j(obj));
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, com.tencent.xweb.pinus.sdk.i iVar) {
        w3.f("PinusWebView", "onJsPrompt, message:" + str2);
        i0 i0Var = this.f15739a;
        s0 s0Var = i0Var.f15767i;
        return s0Var != null ? s0Var.k(i0Var.f15762d, str, str2, str3, new q(iVar)) : super.onJsPrompt(webView, str, str2, str3, iVar);
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public boolean onJsPromptInner(WebView webView, String str, String str2, String str3, Object obj) {
        return onJsPrompt(webView, str, str2, str3, new com.tencent.xweb.pinus.sdk.j(obj));
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        s0 s0Var = this.f15739a.f15767i;
        if (s0Var != null) {
            s0Var.l(permissionRequest);
        } else {
            super.onPermissionRequest(permissionRequest);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        s0 s0Var = this.f15739a.f15767i;
        if (s0Var != null) {
            s0Var.m(permissionRequest);
        } else {
            super.onPermissionRequestCanceled(permissionRequest);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public void onProgressChanged(WebView webView, int i16) {
        i0 i0Var = this.f15739a;
        s0 s0Var = i0Var.f15767i;
        if (s0Var != null) {
            s0Var.n(i0Var.f15762d, i16);
        } else {
            super.onProgressChanged(webView, i16);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        w3.f("PinusWebView", "onReceivedTitle: " + str);
        i0 i0Var = this.f15739a;
        s0 s0Var = i0Var.f15767i;
        if (s0Var != null) {
            s0Var.o(i0Var.f15762d, str);
        } else {
            super.onReceivedTitle(webView, str);
        }
        yf5.a aVar = i0Var.f15776u;
        if (aVar != null) {
            aVar.g(true, i0Var.f15762d.getFullscreenVideoKind() == c1.HOOK_EVALUTE_JS);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public void onRequestFocus(WebView webView) {
        i0 i0Var = this.f15739a;
        s0 s0Var = i0Var.f15767i;
        if (s0Var == null) {
            super.onRequestFocus(webView);
        } else {
            com.tencent.xweb.WebView webView2 = i0Var.f15762d;
            s0Var.getClass();
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        gg5.j0 j0Var;
        gg5.j0 j0Var2;
        w3.f("PinusWebView", "onShowCustomView");
        i0 i0Var = this.f15739a;
        i0Var.f15778w = customViewCallback;
        if (!i0Var.f15779x) {
            i0Var.f15779x = true;
            com.tencent.xweb.pinus.sdk.v vVar = (com.tencent.xweb.pinus.sdk.v) i0Var.f15764f.getSettings();
            vVar.getClass();
            try {
                synchronized (vVar) {
                    j0Var2 = vVar.f204466d;
                    if (j0Var2 == null) {
                        j0Var2 = new gg5.j0(vVar.f204463a, "getMediaPlaybackRequiresUserGesture", new Class[0]);
                        vVar.f204466d = j0Var2;
                    }
                }
                zBooleanValue = ((Boolean) j0Var2.b(new Object[0])).booleanValue();
            } catch (UnsupportedOperationException unused) {
                zBooleanValue = false;
            }
            i0Var.f15780y = zBooleanValue;
            i0 i0Var2 = this.f15739a;
            com.tencent.xweb.pinus.sdk.v vVar2 = (com.tencent.xweb.pinus.sdk.v) i0Var2.f15764f.getSettings();
            vVar2.getClass();
            try {
                synchronized (vVar2) {
                    j0Var = vVar2.R;
                    if (j0Var == null) {
                        j0Var = new gg5.j0(vVar2.f204463a, "getVideoPlaybackRequiresUserGesture", new Class[0]);
                        vVar2.R = j0Var;
                    }
                }
                zBooleanValue2 = ((Boolean) j0Var.b(new Object[0])).booleanValue();
            } catch (UnsupportedOperationException unused2) {
                zBooleanValue2 = false;
            }
            i0Var2.f15781z = zBooleanValue2;
            w3.f("PinusWebView", "onShowCustomView, mIsMediaPlaybackRequiresUserGesture:" + this.f15739a.f15780y + ", mIsVideoPlaybackRequiresUserGesture:" + this.f15739a.f15781z);
            ((com.tencent.xweb.pinus.sdk.v) this.f15739a.f15764f.getSettings()).a(false);
            ((com.tencent.xweb.pinus.sdk.v) this.f15739a.f15764f.getSettings()).b(false);
        }
        s0 s0Var = this.f15739a.f15767i;
        boolean zC = s0Var != null ? s0Var.c(view, customViewCallback) : false;
        n1 n1Var = t0.f247072c;
        if (n1Var != null) {
            n1Var.b(577L, 52L, 1L);
            t0.f247072c.b(1749L, 4L, 1L);
        }
        if (zC) {
            w3.f("PinusWebView", "onShowCustomView isHandled:true");
            return;
        }
        this.f15739a.f15765g.setVisibility(4);
        i0 i0Var3 = this.f15739a;
        yf5.a aVar = i0Var3.f15776u;
        if (aVar != null) {
            t0.r(f1.WV_KIND_PINUS, aVar instanceof a1, i0Var3.getUrl());
            this.f15739a.f15776u.b(view, customViewCallback);
            return;
        }
        s0 s0Var2 = i0Var3.f15767i;
        if (s0Var2 != null) {
            s0Var2.p(view, customViewCallback);
        } else {
            super.onShowCustomView(view, customViewCallback);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        w3.f("PinusWebView", "onShowFileChooser last method");
        i0 i0Var = this.f15739a;
        s0 s0Var = i0Var.f15767i;
        return s0Var != null ? s0Var.q(i0Var.f15762d, valueCallback, new o(fileChooserParams)) : super.onShowFileChooser(webView, valueCallback, fileChooserParams);
    }
}
