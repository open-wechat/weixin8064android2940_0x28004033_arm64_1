package com.tencent.mm.plugin.webview.core;

import android.view.ViewGroup;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.ui.widget.MMWebView;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class n2 implements com.tencent.mm.plugin.webview.model.h2 {

    /* renamed from: a */
    public final WeakReference f171864a;

    /* renamed from: b */
    public com.tencent.mm.ui.widget.dialog.r3 f171865b;

    /* renamed from: c */
    public com.tencent.mm.plugin.webview.model.b3 f171866c;

    public n2(WeakReference weakController) {
        kotlin.jvm.internal.o.g(weakController, "weakController");
        this.f171864a = weakController;
    }

    public void a() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f171865b;
        if (r3Var != null && r3Var.isShowing()) {
            r3Var.dismiss();
        }
        if (r3Var != null) {
            r3Var.setCancelMessage(null);
        }
        if (r3Var != null) {
            r3Var.setDismissMessage(null);
        }
        this.f171865b = null;
    }

    public void b(String url, int i16) {
        kotlin.jvm.internal.o.g(url, "url");
        c3 c3Var = (c3) this.f171864a.get();
        if (c3Var == null) {
            return;
        }
        c3Var.V0(url, true, i16);
        xj4.a aVar = c3Var.Y0;
        if (!(aVar != null && ((WebViewUI) aVar).F.f424325c) || aVar == null) {
            return;
        }
        WebViewUI webViewUI = (WebViewUI) aVar;
        xj4.o oVar = webViewUI.F;
        oVar.getClass();
        if (!oVar.f424325c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewSnapshotHelper", "exitSnapshotMode not in snap shot mode now", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewSnapshotHelper", "exitSnapshotMode", null);
        oVar.f424325c = false;
        webViewUI.getController().E0(0);
        MMWebView mMWebView = webViewUI.f173760g;
        if (mMWebView != null) {
            mMWebView.setVisibility(0);
        }
        ViewGroup viewGroup = oVar.f424326d;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        oVar.b();
    }

    public String c() {
        c3 c3Var = (c3) this.f171864a.get();
        if (c3Var == null) {
            return "";
        }
        String strA0 = c3Var.a0();
        return !(strA0 == null || wk5.n0.K(strA0)) ? c3Var.a0() : c3Var.i();
    }

    public void d() {
        c3 c3Var = (c3) this.f171864a.get();
        if (c3Var == null) {
            return;
        }
        Iterator it = c3Var.Y.iterator();
        while (it.hasNext()) {
            ((d3) it.next()).i();
        }
    }

    public boolean e() {
        c3 c3Var = (c3) this.f171864a.get();
        if (c3Var == null || c3Var.Y0 == null) {
            return false;
        }
        p1 p1Var = r1.f171936a;
        boolean z16 = s1.a().getInt("openSnapOauth", 1) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("WebViewCommand", "openSnapOauth = " + z16, null);
        return z16;
    }
}
