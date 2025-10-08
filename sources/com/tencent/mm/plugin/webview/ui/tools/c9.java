package com.tencent.mm.plugin.webview.ui.tools;

import android.widget.ImageView;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class c9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n7 f173997d;

    public c9(n7 n7Var) {
        this.f173997d = n7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n7 n7Var = this.f173997d;
        if (n7Var.f175795e.get() != null) {
            WeakReference weakReference = n7Var.f175795e;
            if (((WebViewUI) weakReference.get()).isFinishing()) {
                return;
            }
            WebViewUI webViewUI = (WebViewUI) weakReference.get();
            webViewUI.getClass();
            ha haVar = new ha(webViewUI);
            l7 l7Var = webViewUI.P2;
            l7Var.f175581a = haVar;
            l7Var.f175585e = true;
            LogoWebViewWrapper logoWebViewWrapper = l7Var.f175583c;
            if (logoWebViewWrapper != null) {
                logoWebViewWrapper.setVisibility(0);
                l7Var.f175583c.setMMOverScrollOffsetListener(l7Var);
                l7Var.f175583c.setFastScrollBack(true);
                LogoWebViewWrapper logoWebViewWrapper2 = l7Var.f175583c;
                logoWebViewWrapper2.f173563p = false;
                logoWebViewWrapper2.setReleaseTargetHeight(l7Var.f175584d);
            }
            ImageView imageView = l7Var.f175582b;
            if (imageView != null) {
                imageView.setWillNotDraw(true);
                l7Var.f175582b.setImageResource(R.drawable.ci6);
                l7Var.f175582b.setVisibility(0);
                l7Var.f175582b.setAlpha(0.0f);
                l7Var.f175582b.setWillNotDraw(false);
                l7Var.f175582b.invalidate();
            }
            l7Var.b();
        }
    }
}
