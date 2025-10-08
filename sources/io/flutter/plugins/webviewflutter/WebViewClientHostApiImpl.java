package io.flutter.plugins.webviewflutter;

import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.webkit.HttpAuthHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.webkit.WebViewClientCompat;
import io.flutter.plugins.webviewflutter.GeneratedAndroidWebView;
import java.util.Objects;
import r5.k;

/* loaded from: classes15.dex */
public class WebViewClientHostApiImpl implements GeneratedAndroidWebView.WebViewClientHostApi {
    private final WebViewClientFlutterApiImpl flutterApi;
    private final InstanceManager instanceManager;
    private final WebViewClientCreator webViewClientCreator;

    public static class WebViewClientCompatImpl extends WebViewClientCompat {
        private final WebViewClientFlutterApiImpl flutterApi;
        private boolean returnValueForShouldOverrideUrlLoading = false;

        public WebViewClientCompatImpl(WebViewClientFlutterApiImpl webViewClientFlutterApiImpl) {
            this.flutterApi = webViewClientFlutterApiImpl;
        }

        public static /* synthetic */ void lambda$doUpdateVisitedHistory$6(Void r06) {
        }

        public static /* synthetic */ void lambda$onPageFinished$1(Void r06) {
        }

        public static /* synthetic */ void lambda$onPageStarted$0(Void r06) {
        }

        public static /* synthetic */ void lambda$onReceivedError$2(Void r06) {
        }

        public static /* synthetic */ void lambda$onReceivedError$3(Void r06) {
        }

        public static /* synthetic */ void lambda$onReceivedHttpAuthRequest$7(Void r06) {
        }

        public static /* synthetic */ void lambda$shouldOverrideUrlLoading$4(Void r06) {
        }

        public static /* synthetic */ void lambda$shouldOverrideUrlLoading$5(Void r06) {
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView webView, String str, boolean z16) {
            this.flutterApi.doUpdateVisitedHistory(this, webView, str, z16, new WebViewClientHostApiImpl$WebViewClientCompatImpl$$b());
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            this.flutterApi.onPageFinished(this, webView, str, new WebViewClientHostApiImpl$WebViewClientCompatImpl$$c());
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            this.flutterApi.onPageStarted(this, webView, str, new WebViewClientHostApiImpl$WebViewClientCompatImpl$$h());
        }

        @Override // androidx.webkit.WebViewClientCompat
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, k kVar) {
            this.flutterApi.onReceivedRequestError(this, webView, webResourceRequest, kVar, new WebViewClientHostApiImpl$WebViewClientCompatImpl$$d());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            this.flutterApi.onReceivedHttpAuthRequest(this, webView, httpAuthHandler, str, str2, new WebViewClientHostApiImpl$WebViewClientCompatImpl$$a());
        }

        @Override // android.webkit.WebViewClient
        public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        }

        public void setReturnValueForShouldOverrideUrlLoading(boolean z16) {
            this.returnValueForShouldOverrideUrlLoading = z16;
        }

        @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            this.flutterApi.requestLoading(this, webView, webResourceRequest, new WebViewClientHostApiImpl$WebViewClientCompatImpl$$f());
            return this.returnValueForShouldOverrideUrlLoading;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i16, String str, String str2) {
            this.flutterApi.onReceivedError(this, webView, Long.valueOf(i16), str, str2, new WebViewClientHostApiImpl$WebViewClientCompatImpl$$g());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            this.flutterApi.urlLoading(this, webView, str, new WebViewClientHostApiImpl$WebViewClientCompatImpl$$e());
            return this.returnValueForShouldOverrideUrlLoading;
        }
    }

    public static class WebViewClientCreator {
        public WebViewClient createWebViewClient(WebViewClientFlutterApiImpl webViewClientFlutterApiImpl) {
            return new WebViewClientImpl(webViewClientFlutterApiImpl);
        }
    }

    public static class WebViewClientImpl extends WebViewClient {
        private final WebViewClientFlutterApiImpl flutterApi;
        private boolean returnValueForShouldOverrideUrlLoading = false;

        public WebViewClientImpl(WebViewClientFlutterApiImpl webViewClientFlutterApiImpl) {
            this.flutterApi = webViewClientFlutterApiImpl;
        }

        public static /* synthetic */ void lambda$doUpdateVisitedHistory$6(Void r06) {
        }

        public static /* synthetic */ void lambda$onPageFinished$1(Void r06) {
        }

        public static /* synthetic */ void lambda$onPageStarted$0(Void r06) {
        }

        public static /* synthetic */ void lambda$onReceivedError$2(Void r06) {
        }

        public static /* synthetic */ void lambda$onReceivedError$3(Void r06) {
        }

        public static /* synthetic */ void lambda$onReceivedHttpAuthRequest$7(Void r06) {
        }

        public static /* synthetic */ void lambda$shouldOverrideUrlLoading$4(Void r06) {
        }

        public static /* synthetic */ void lambda$shouldOverrideUrlLoading$5(Void r06) {
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView webView, String str, boolean z16) {
            this.flutterApi.doUpdateVisitedHistory(this, webView, str, z16, new WebViewClientHostApiImpl$WebViewClientImpl$$c());
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            this.flutterApi.onPageFinished(this, webView, str, new WebViewClientHostApiImpl$WebViewClientImpl$$b());
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            this.flutterApi.onPageStarted(this, webView, str, new WebViewClientHostApiImpl$WebViewClientImpl$$a());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            this.flutterApi.onReceivedRequestError(this, webView, webResourceRequest, webResourceError, new WebViewClientHostApiImpl$WebViewClientImpl$$g());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            this.flutterApi.onReceivedHttpAuthRequest(this, webView, httpAuthHandler, str, str2, new WebViewClientHostApiImpl$WebViewClientImpl$$h());
        }

        @Override // android.webkit.WebViewClient
        public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        }

        public void setReturnValueForShouldOverrideUrlLoading(boolean z16) {
            this.returnValueForShouldOverrideUrlLoading = z16;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            this.flutterApi.requestLoading(this, webView, webResourceRequest, new WebViewClientHostApiImpl$WebViewClientImpl$$f());
            return this.returnValueForShouldOverrideUrlLoading;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i16, String str, String str2) {
            this.flutterApi.onReceivedError(this, webView, Long.valueOf(i16), str, str2, new WebViewClientHostApiImpl$WebViewClientImpl$$d());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            this.flutterApi.urlLoading(this, webView, str, new WebViewClientHostApiImpl$WebViewClientImpl$$e());
            return this.returnValueForShouldOverrideUrlLoading;
        }
    }

    public WebViewClientHostApiImpl(InstanceManager instanceManager, WebViewClientCreator webViewClientCreator, WebViewClientFlutterApiImpl webViewClientFlutterApiImpl) {
        this.instanceManager = instanceManager;
        this.webViewClientCreator = webViewClientCreator;
        this.flutterApi = webViewClientFlutterApiImpl;
    }

    @Override // io.flutter.plugins.webviewflutter.GeneratedAndroidWebView.WebViewClientHostApi
    public void create(Long l16) {
        this.instanceManager.addDartCreatedInstance(this.webViewClientCreator.createWebViewClient(this.flutterApi), l16.longValue());
    }

    @Override // io.flutter.plugins.webviewflutter.GeneratedAndroidWebView.WebViewClientHostApi
    public void setSynchronousReturnValueForShouldOverrideUrlLoading(Long l16, Boolean bool) {
        WebViewClient webViewClient = (WebViewClient) this.instanceManager.getInstance(l16.longValue());
        Objects.requireNonNull(webViewClient);
        if (webViewClient instanceof WebViewClientCompatImpl) {
            ((WebViewClientCompatImpl) webViewClient).setReturnValueForShouldOverrideUrlLoading(bool.booleanValue());
        } else {
            if (!(webViewClient instanceof WebViewClientImpl)) {
                throw new IllegalStateException("This WebViewClient doesn't support setting the returnValueForShouldOverrideUrlLoading.");
            }
            ((WebViewClientImpl) webViewClient).setReturnValueForShouldOverrideUrlLoading(bool.booleanValue());
        }
    }
}
