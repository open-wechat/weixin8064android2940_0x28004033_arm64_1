package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.media.MPVideoPlayFullScreenView;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class mc extends com.tencent.xweb.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.webview.modeltools.o0 f175643a = new com.tencent.mm.plugin.webview.modeltools.o0();

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f175644b = null;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f175645c;

    public mc(WebViewUI webViewUI) {
        this.f175645c = webViewUI;
    }

    @Override // com.tencent.xweb.s0
    public View a() {
        WebViewUI webViewUI = this.f175645c;
        if (webViewUI.f173791s1 == null) {
            webViewUI.f173791s1 = new ProgressBar(webViewUI);
            webViewUI.f173791s1.setIndeterminate(true);
        }
        return webViewUI.f173791s1;
    }

    @Override // com.tencent.xweb.s0
    public boolean b(ConsoleMessage consoleMessage) {
        je.m.a(consoleMessage, "MicroMsg.WebViewUI", false);
        return false;
    }

    @Override // com.tencent.xweb.s0
    public boolean c(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        MMWebView mMWebView;
        this.f175645c.u8(true);
        ji1.h0.a(true, true, false);
        if (this.f175645c.m7().f270532b) {
            MPVideoPlayFullScreenView mPVideoPlayFullScreenViewV7 = this.f175645c.v7();
            Context context = mPVideoPlayFullScreenViewV7.getContext();
            if ((context instanceof WebViewUI) && (mMWebView = ((WebViewUI) context).f173760g) != null) {
                mPVideoPlayFullScreenViewV7.f175668y = mMWebView.w0(new com.tencent.mm.plugin.webview.ui.tools.media.r(mPVideoPlayFullScreenViewV7));
            }
            if (mPVideoPlayFullScreenViewV7.f175668y != null) {
                this.f175645c.f173749b3 = customViewCallback;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onEnterFullscreen view", null);
                if (view.getParent() == null) {
                    MPVideoPlayFullScreenView mPVideoPlayFullScreenViewV72 = this.f175645c.v7();
                    synchronized (mPVideoPlayFullScreenViewV72) {
                        mPVideoPlayFullScreenViewV72.l();
                        mPVideoPlayFullScreenViewV72.f175651g.removeAllViews();
                        Context context2 = mPVideoPlayFullScreenViewV72.getContext();
                        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
                        ((WebViewUI) context2).setMMOrientation();
                        mPVideoPlayFullScreenViewV72.i(true);
                        View view2 = mPVideoPlayFullScreenViewV72.f175649e;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Float.valueOf(1.0f));
                        Collections.reverse(arrayList);
                        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "addVideoView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "addVideoView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        mPVideoPlayFullScreenViewV72.f175649e.setBackgroundColor(-16777216);
                        mPVideoPlayFullScreenViewV72.setVisibility(0);
                        FrameLayout frameLayout = new FrameLayout(mPVideoPlayFullScreenViewV72.getContext());
                        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -2));
                        mPVideoPlayFullScreenViewV72.f175652h = frameLayout;
                        ViewGroup viewGroup = mPVideoPlayFullScreenViewV72.f175651g;
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                        layoutParams.addRule(15);
                        viewGroup.addView(frameLayout, layoutParams);
                        mPVideoPlayFullScreenViewV72.h();
                        mPVideoPlayFullScreenViewV72.T = false;
                        mPVideoPlayFullScreenViewV72.P = true;
                        mPVideoPlayFullScreenViewV72.e();
                    }
                }
                return true;
            }
        }
        if (this.f175645c.m7().f270532b) {
            this.f175645c.m7().a(false);
        }
        return false;
    }

    @Override // com.tencent.xweb.s0
    public boolean d() {
        this.f175645c.u8(false);
        ji1.h0.a(false, true, false);
        return false;
    }

    @Override // com.tencent.xweb.s0
    public void e(Bitmap bitmap) {
        com.tencent.mm.ui.tools.n3 n3Var;
        WebViewUI webViewUI = this.f175645c;
        if (webViewUI.f173806x0 != null && webViewUI.m7().f270532b && webViewUI.v7().getVisibility() == 0) {
            WebChromeClient.CustomViewCallback customViewCallback = webViewUI.f173749b3;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
            }
            webViewUI.m7().a(false);
            MPVideoPlayFullScreenView mPVideoPlayFullScreenViewV7 = webViewUI.v7();
            boolean z16 = mPVideoPlayFullScreenViewV7.T;
            String str = mPVideoPlayFullScreenViewV7.f175648d;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "isRunningExitAnimation", null);
            } else if (mPVideoPlayFullScreenViewV7.f175666x == null) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "runExitAnimation mpShareVideoInfo is null, just exit", null);
                mPVideoPlayFullScreenViewV7.f();
            } else {
                mPVideoPlayFullScreenViewV7.o();
                if (bitmap != null && !bitmap.isRecycled()) {
                    ImageView imageView = new ImageView(mPVideoPlayFullScreenViewV7.getContext());
                    ViewGroup viewGroup = mPVideoPlayFullScreenViewV7.f175652h;
                    if (viewGroup != null) {
                        viewGroup.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                    }
                    imageView.setImageBitmap(bitmap);
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "runExitAnimation", null);
                mPVideoPlayFullScreenViewV7.p();
                View view = mPVideoPlayFullScreenViewV7.f175649e;
                int width = view.getWidth();
                int height = view.getHeight();
                com.tencent.mm.ui.tools.n3 n3Var2 = mPVideoPlayFullScreenViewV7.C;
                if (n3Var2 != null) {
                    n3Var2.f197277f = width;
                    n3Var2.f197278g = height;
                }
                if (n3Var2 != null) {
                    rn0.g1 g1Var = mPVideoPlayFullScreenViewV7.f175666x;
                    kotlin.jvm.internal.o.d(g1Var);
                    int i16 = g1Var.f347278u;
                    rn0.g1 g1Var2 = mPVideoPlayFullScreenViewV7.f175666x;
                    kotlin.jvm.internal.o.d(g1Var2);
                    int i17 = g1Var2.f347279v;
                    rn0.g1 g1Var3 = mPVideoPlayFullScreenViewV7.f175666x;
                    kotlin.jvm.internal.o.d(g1Var3);
                    int i18 = g1Var3.f347280w;
                    rn0.g1 g1Var4 = mPVideoPlayFullScreenViewV7.f175666x;
                    kotlin.jvm.internal.o.d(g1Var4);
                    n3Var2.e(i16, i17, i18, g1Var4.f347281x);
                }
                float f16 = mPVideoPlayFullScreenViewV7.S;
                if (!(((double) f16) == 1.0d) && (n3Var = mPVideoPlayFullScreenViewV7.C) != null) {
                    n3Var.f197285n = 1 / f16;
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                com.tencent.mm.ui.tools.n3 n3Var3 = mPVideoPlayFullScreenViewV7.C;
                if (n3Var3 != null) {
                    n3Var3.d(mPVideoPlayFullScreenViewV7.f175652h, mPVideoPlayFullScreenViewV7.f175649e, false, new com.tencent.mm.plugin.webview.ui.tools.media.c0(mPVideoPlayFullScreenViewV7, null, layoutParams), null);
                }
            }
            ed edVar = webViewUI.f173777n2;
            if (edVar != null) {
                edVar.n();
            }
        }
    }

    @Override // com.tencent.xweb.s0
    public void g(String str, GeolocationPermissions.Callback callback) {
        com.tencent.mm.plugin.webview.modeltools.o0 o0Var = this.f175643a;
        WebViewUI webViewUI = this.f175645c;
        o0Var.g(webViewUI, webViewUI.l7(), webViewUI.t7(), webViewUI.C1.R(), webViewUI.getIntent().getStringExtra("geta8key_username"), str, callback);
    }

    @Override // com.tencent.xweb.s0
    public void h() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onHideCustomView, sdk int = " + Build.VERSION.SDK_INT, null);
        WebViewUI webViewUI = this.f175645c;
        webViewUI.getContext().getWindow().clearFlags(128);
        if (webViewUI.f173782p1 == null) {
            return;
        }
        try {
            webViewUI.w8(webViewUI.f8());
            if (webViewUI.f173760g.isXWalkKernel()) {
                webViewUI.fullScreenNoTitleBar(false);
                webViewUI.B8(webViewUI.getResources().getColor(R.color.f36345a70));
                if (webViewUI.L2 != null) {
                    webViewUI.x8(webViewUI.r7());
                }
            } else {
                webViewUI.f173760g.setVisibility(0);
                webViewUI.setTitleVisibility(0);
            }
            FrameLayout frameLayout = webViewUI.f173813z;
            if (frameLayout != null) {
                frameLayout.removeView(webViewUI.f173782p1);
            }
            webViewUI.f173782p1 = null;
            WebChromeClient.CustomViewCallback customViewCallback = webViewUI.f173772l1;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
            }
            webViewUI.u8(false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "onHideCustomView error " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.xweb.s0
    public boolean i(WebView webView, String str, String str2, com.tencent.xweb.z zVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onJsAlert", null);
        PBool pBool = new PBool();
        pBool.value = false;
        WebViewUI webViewUI = this.f175645c;
        if (webViewUI.isFinishing() || webViewUI.activityHasDestroyed()) {
            zVar.a();
            return true;
        }
        webViewUI.U1++;
        if (webViewUI.U1 > 2) {
            this.f175644b = tw4.e1.A(webViewUI, str2, "", webViewUI.getString(R.string.lao), webViewUI.getString(R.string.f46478x1), new ic(this, str, zVar), new jc(this, pBool, zVar), R.color.f36137vo);
        } else {
            this.f175644b = tw4.e1.x(webViewUI, str2, "", webViewUI.getString(R.string.f46478x1), new kc(this, pBool, zVar));
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f175644b;
        if (g0Var == null) {
            return false;
        }
        g0Var.setOnDismissListener(new lc(this, pBool, zVar));
        this.f175644b.setCanceledOnTouchOutside(false);
        this.f175644b.l(false);
        return true;
    }

    @Override // com.tencent.xweb.s0
    public boolean j(WebView webView, String str, String str2, com.tencent.xweb.z zVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onJsConfirm", null);
        PBool pBool = new PBool();
        pBool.value = false;
        WebViewUI webViewUI = this.f175645c;
        if (webViewUI.isFinishing() || webViewUI.activityHasDestroyed()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onJsConfirm finish", null);
            zVar.a();
            return true;
        }
        webViewUI.U1++;
        if (webViewUI.U1 > 2) {
            this.f175644b = tw4.e1.A(webViewUI, str2, "", webViewUI.getString(R.string.lao), webViewUI.getString(R.string.f46478x1), new dc(this, str, zVar), new ec(this, pBool, zVar), R.color.f35587g4);
        } else {
            this.f175644b = tw4.e1.J(webViewUI.getContext(), false, str2, "", webViewUI.getString(R.string.f46478x1), webViewUI.getString(R.string.f46319sg), new fc(this, pBool, zVar), new gc(this, zVar));
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f175644b;
        if (g0Var == null) {
            return false;
        }
        g0Var.setOnDismissListener(new hc(this, pBool, zVar));
        this.f175644b.setCancelable(false);
        this.f175644b.setCanceledOnTouchOutside(false);
        return true;
    }

    @Override // com.tencent.xweb.s0
    public boolean k(WebView webView, String str, String str2, String str3, com.tencent.xweb.y yVar) {
        return false;
    }

    @Override // com.tencent.xweb.s0
    public void l(PermissionRequest permissionRequest) {
        WebViewUI webViewUI = this.f175645c;
        this.f175643a.h(permissionRequest, webViewUI, webViewUI.l7());
    }

    @Override // com.tencent.xweb.s0
    public void n(WebView webView, int i16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    @Override // com.tencent.xweb.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(com.tencent.xweb.WebView r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.mc.o(com.tencent.xweb.WebView, java.lang.String):void");
    }

    @Override // com.tencent.xweb.s0
    public void p(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        WebViewUI webViewUI = this.f175645c;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onShowCustomView, sdk int = " + Build.VERSION.SDK_INT, null);
        try {
            webViewUI.getContext().getWindow().addFlags(128);
            if (webViewUI.f173782p1 != null) {
                customViewCallback.onCustomViewHidden();
                return;
            }
            webViewUI.w8(false);
            webViewUI.f173782p1 = view;
            webViewUI.f173772l1 = customViewCallback;
            if (webViewUI.f173760g.isXWalkKernel()) {
                webViewUI.f173813z.addView(view, 0);
                webViewUI.fullScreenNoTitleBar(true);
                webViewUI.B8(0);
                if (webViewUI.L2 != null) {
                    webViewUI.x8(0);
                }
            } else {
                webViewUI.f173760g.setVisibility(8);
                webViewUI.f173813z.addView(view);
                webViewUI.setTitleVisibility(4);
            }
            webViewUI.u8(true);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "onShowCustomView error " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.xweb.s0
    public boolean q(WebView webView, ValueCallback valueCallback, com.tencent.xweb.r0 r0Var) {
        if (r0Var.c() != 0 && r0Var.c() != 1) {
            return false;
        }
        if (r0Var.b() == null || r0Var.b().length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onShowFileChooser, mode = MODE_OPEN, but params.getAcceptTypes is null", null);
            return true;
        }
        String[] strArrB = r0Var.b();
        String str = r0Var.d() ? "true" : "false";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onShowFileChooser mode: %d, catpure: %s", Integer.valueOf(r0Var.c()), Boolean.valueOf(r0Var.d()));
        WebViewUI webViewUI = this.f175645c;
        webViewUI.Q2.c(webViewUI, webViewUI.f173794t1, valueCallback, strArrB, str, r0Var.a(), r0Var.c());
        return true;
    }
}
