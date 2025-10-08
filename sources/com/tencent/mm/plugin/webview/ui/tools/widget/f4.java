package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.widget.ScrollView;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class f4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f177051d;

    public f4(n4 n4Var) {
        this.f177051d = n4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4 n4Var = this.f177051d;
        MMWebView mMWebViewF = n4Var.f();
        ScrollView scrollView = n4Var.L;
        kotlin.jvm.internal.o.d(scrollView);
        com.tencent.mm.plugin.webview.core.u3 u3Var = com.tencent.mm.plugin.webview.core.u3.f171966a;
        scrollView.getViewTreeObserver().addOnScrollChangedListener(new com.tencent.mm.plugin.webview.core.t3(scrollView, mMWebViewF, mMWebViewF.getScale()));
    }
}
