package com.tencent.mm.plugin.webview.model;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.l6;
import com.tencent.mm.ui.widget.MMWebView;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f173141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f173142e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f173143f;

    public y1(h2 h2Var, String str, String str2) {
        this.f173141d = h2Var;
        this.f173142e = str;
        this.f173143f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        xj4.a aVar;
        h2 h2Var = this.f173141d;
        String pageUrl = this.f173142e;
        String string = this.f173143f;
        com.tencent.mm.plugin.webview.core.n2 n2Var = (com.tencent.mm.plugin.webview.core.n2) h2Var;
        n2Var.getClass();
        kotlin.jvm.internal.o.g(pageUrl, "pageUrl");
        com.tencent.mm.plugin.webview.core.c3 c3Var = (com.tencent.mm.plugin.webview.core.c3) n2Var.f171864a.get();
        if (c3Var == null || (aVar = c3Var.Y0) == null) {
            return;
        }
        WebViewUI webViewUI = (WebViewUI) aVar;
        xj4.o oVar = webViewUI.F;
        oVar.getClass();
        if (oVar.f424325c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewSnapshotHelper", "enterSnapshotMode already in snap shot mode now", null);
            return;
        }
        w5.k(16L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewSnapshotHelper", "enterSnapshotMode pageUrl=".concat(pageUrl), null);
        oVar.f424339q = new WeakReference(webViewUI);
        if (oVar.f424326d == null) {
            oVar.f424326d = (ViewGroup) ((ViewStub) webViewUI.findViewById(R.id.f43720p25)).inflate();
        }
        if (oVar.f424326d != null) {
            oVar.f424327e = webViewUI.findViewById(R.id.n1k);
            oVar.f424328f = (FrameLayout) webViewUI.findViewById(R.id.n1j);
            oVar.f424329g = (ScrollView) webViewUI.findViewById(R.id.n1e);
            oVar.f424331i = webViewUI.findViewById(R.id.n1f);
            oVar.f424332j = webViewUI.findViewById(R.id.n1i);
            oVar.f424333k = (TextView) webViewUI.findViewById(R.id.n1h);
            oVar.f424334l = webViewUI.findViewById(R.id.n1g);
            oVar.f424335m = webViewUI.findViewById(R.id.qwq);
            oVar.f424336n = webViewUI.findViewById(R.id.qwr);
            oVar.f424337o = webViewUI.findViewById(R.id.qwt);
            View view = oVar.f424334l;
            if (view != null) {
                view.setOnClickListener(xj4.c.f424311d);
            }
            l6.a(oVar.f424332j);
            l6.a(oVar.f424337o);
            yi1.e.f437041a.g(oVar.f424327e, is4.a.b(webViewUI, 8), false, true);
            xj4.f fVar = new xj4.f(oVar);
            View view2 = oVar.f424332j;
            if (view2 != null) {
                view2.setOnClickListener(new xj4.d(fVar));
            }
            View view3 = oVar.f424337o;
            if (view3 != null) {
                view3.setOnClickListener(new xj4.e(fVar));
            }
        }
        oVar.f424325c = true;
        webViewUI.getController().E0(8);
        MMWebView mMWebView = webViewUI.f173760g;
        if (mMWebView != null) {
            mMWebView.setVisibility(8);
        }
        if (x8.K0(string)) {
            string = webViewUI.getString(R.string.l79);
        }
        TextView textView = oVar.f424333k;
        if (textView != null) {
            textView.setText(string);
        }
        MMWebView mMWebViewB = y45.d2.b(webViewUI);
        kotlin.jvm.internal.o.d(mMWebViewB);
        oVar.f424330h = mMWebViewB;
        mMWebViewB.setBackgroundColor(0);
        MMWebView mMWebView2 = oVar.f424330h;
        if (mMWebView2 != null) {
            mMWebView2.setWebViewCallbackClient(oVar.f424343u);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = oVar.f424328f;
        if (frameLayout != null) {
            frameLayout.addView(oVar.f424330h, layoutParams);
        }
        View view4 = oVar.f424331i;
        if (view4 != null) {
            view4.setOnClickListener(new xj4.b(oVar, webViewUI));
        }
        MMWebView mMWebView3 = oVar.f424330h;
        ScrollView scrollView = oVar.f424329g;
        kotlin.jvm.internal.o.d(scrollView);
        com.tencent.mm.plugin.webview.core.u3 u3Var = com.tencent.mm.plugin.webview.core.u3.f171966a;
        if (mMWebView3 != null) {
            scrollView.getViewTreeObserver().addOnScrollChangedListener(new com.tencent.mm.plugin.webview.core.t3(scrollView, mMWebView3, mMWebView3.getScale()));
        }
        MMWebView mMWebView4 = oVar.f424330h;
        kotlin.jvm.internal.o.d(mMWebView4);
        com.tencent.mm.plugin.webview.core.c3 c3Var2 = new com.tencent.mm.plugin.webview.core.c3(mMWebView4, null, new yb0.g2(null, false, false, false, false, 0, true, 63, null), ph5.r0.f327433d, null, 18, null);
        oVar.f424338p = c3Var2;
        c3Var2.q0();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", pageUrl);
        oVar.f424340r = true;
        rd5.u0 u0Var = rd5.t0.f344539d;
        xj4.j jVar = new xj4.j(oVar);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(jVar, 3000L, false);
        com.tencent.mm.plugin.webview.core.c3 c3Var3 = oVar.f424338p;
        if (c3Var3 != null) {
            c3Var3.E(oVar.f424341s);
        }
        com.tencent.mm.plugin.webview.core.c3 c3Var4 = oVar.f424338p;
        if (c3Var4 != null) {
            c3Var4.j(intent);
        }
    }
}
