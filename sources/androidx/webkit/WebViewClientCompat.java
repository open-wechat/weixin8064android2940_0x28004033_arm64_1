package androidx.webkit;

import android.app.PendingIntent;
import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewClientBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;
import org.chromium.support_lib_boundary.util.Features;
import r5.f;
import r5.k;
import r5.n;
import s5.b0;
import s5.e0;
import s5.f0;
import s5.k0;
import s5.p;
import s5.w;

/* loaded from: classes6.dex */
public abstract class WebViewClientCompat extends WebViewClient implements WebViewClientBoundaryInterface {
    private static final String[] sSupportedFeatures = {Features.VISUAL_STATE_CALLBACK, Features.RECEIVE_WEB_RESOURCE_ERROR, Features.RECEIVE_HTTP_ERROR, Features.SHOULD_OVERRIDE_WITH_REDIRECTS, Features.SAFE_BROWSING_HIT};

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return sSupportedFeatures;
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public void onPageCommitVisible(WebView webView, String str) {
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, InvocationHandler invocationHandler) {
        onReceivedError(webView, webResourceRequest, new b0(invocationHandler));
    }

    public abstract void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, k kVar);

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i16, InvocationHandler invocationHandler) throws IllegalArgumentException {
        onSafeBrowsingHit(webView, webResourceRequest, i16, new w(invocationHandler));
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public boolean onWebAuthnIntent(WebView webView, PendingIntent pendingIntent, InvocationHandler invocationHandler) {
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        onReceivedError(webView, webResourceRequest, new b0(webResourceError));
    }

    @Override // android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i16, SafeBrowsingResponse safeBrowsingResponse) throws IllegalArgumentException {
        onSafeBrowsingHit(webView, webResourceRequest, i16, new w(safeBrowsingResponse));
    }

    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i16, f fVar) throws IllegalArgumentException {
        if (n.a(Features.SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL)) {
            w wVar = (w) fVar;
            wVar.getClass();
            s5.f fVar2 = e0.f351879c;
            if (fVar2.a()) {
                if (wVar.f351896a == null) {
                    k0 k0Var = f0.f351884a;
                    wVar.f351896a = (SafeBrowsingResponse) k0Var.f351890a.convertSafeBrowsingResponse(Proxy.getInvocationHandler(wVar.f351897b));
                }
                p.e(wVar.f351896a, true);
                return;
            }
            if (fVar2.b()) {
                if (wVar.f351897b == null) {
                    k0 k0Var2 = f0.f351884a;
                    wVar.f351897b = (SafeBrowsingResponseBoundaryInterface) BoundaryInterfaceReflectionUtil.castToSuppLibClass(SafeBrowsingResponseBoundaryInterface.class, k0Var2.f351890a.convertSafeBrowsingResponse(wVar.f351896a));
                }
                wVar.f351897b.showInterstitial(true);
                return;
            }
            throw e0.a();
        }
        throw e0.a();
    }
}
