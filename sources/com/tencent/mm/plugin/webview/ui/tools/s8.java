package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class s8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f176694d;

    /* renamed from: e */
    public final /* synthetic */ boolean f176695e;

    /* renamed from: f */
    public final /* synthetic */ n7 f176696f;

    public s8(n7 n7Var, boolean z16, boolean z17) {
        this.f176696f = n7Var;
        this.f176694d = z16;
        this.f176695e = z17;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        n7 n7Var = this.f176696f;
        if (n7Var.f175795e.get() == null || ((WebViewUI) n7Var.f175795e.get()).isFinishing()) {
            return;
        }
        if (this.f176694d) {
            if (((WebViewUI) n7Var.f175795e.get()).f173760g != null && !com.tencent.mm.sdk.platformtools.x8.K0(((WebViewUI) n7Var.f175795e.get()).f173760g.getUrl())) {
                ((WebViewUI) n7Var.f175795e.get()).E1.put(((WebViewUI) n7Var.f175795e.get()).f173760g.getUrl(), Boolean.FALSE);
            }
            ((WebViewUI) n7Var.f175795e.get()).M7(false);
            return;
        }
        MMWebView mMWebView = ((WebViewUI) n7Var.f175795e.get()).f173760g;
        boolean z16 = this.f176695e;
        if (mMWebView != null && !com.tencent.mm.sdk.platformtools.x8.K0(((WebViewUI) n7Var.f175795e.get()).f173760g.getUrl())) {
            ((WebViewUI) n7Var.f175795e.get()).E1.put(((WebViewUI) n7Var.f175795e.get()).f173760g.getUrl(), Boolean.valueOf(z16));
        }
        ((WebViewUI) n7Var.f175795e.get()).M7(z16);
    }
}
