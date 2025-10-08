package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.Button;
import com.tencent.xweb.WebView;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class xb extends com.tencent.xweb.s0 {

    /* renamed from: a */
    public final WeakReference f104884a;

    public xb(WeakReference rLicenseUI) {
        kotlin.jvm.internal.o.g(rLicenseUI, "rLicenseUI");
        this.f104884a = rLicenseUI;
    }

    @Override // com.tencent.xweb.s0
    public void n(WebView webView, int i16) {
        FinderLivePrecheckLicenseUI finderLivePrecheckLicenseUI;
        if (md2.j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePrecheckLicenseUI", "load web progress:" + i16, null);
        }
        if (i16 != 100 || (finderLivePrecheckLicenseUI = (FinderLivePrecheckLicenseUI) this.f104884a.get()) == null) {
            return;
        }
        if (kotlin.jvm.internal.o.b(finderLivePrecheckLicenseUI.f103619y, "TYPE_STANDARD") && finderLivePrecheckLicenseUI.B) {
            finderLivePrecheckLicenseUI.A = 0;
            finderLivePrecheckLicenseUI.W6();
            Button button = finderLivePrecheckLicenseUI.f103615u;
            if (button != null) {
                button.setEnabled(true);
            }
        } else {
            com.tencent.mm.sdk.platformtools.e4 e4Var = finderLivePrecheckLicenseUI.E;
            e4Var.d();
            finderLivePrecheckLicenseUI.A = 5;
            e4Var.c(1000L, 1000L);
            Button button2 = finderLivePrecheckLicenseUI.f103615u;
            if (button2 != null) {
                button2.setEnabled(false);
            }
        }
        qp2.f fVar = finderLivePrecheckLicenseUI.f103616v;
        if (fVar != null) {
            fVar.b();
        }
        finderLivePrecheckLicenseUI.f103616v = null;
    }

    @Override // com.tencent.xweb.s0
    public void o(WebView webView, String str) {
        FinderLivePrecheckLicenseUI finderLivePrecheckLicenseUI = (FinderLivePrecheckLicenseUI) this.f104884a.get();
        if (finderLivePrecheckLicenseUI == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePrecheckLicenseUI", "licenseUI is null!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePrecheckLicenseUI", "onReceivedTitle title:" + str, null);
        if ((str == null || str.length() == 0) || kotlin.jvm.internal.o.b(finderLivePrecheckLicenseUI.f103620z, str)) {
            return;
        }
        ((xb0.f3) ((yb0.w2) bv4.n0.c(yb0.w2.class))).getClass();
        if (com.tencent.mm.plugin.webview.luggage.util.g.d(str) || wk5.i0.w(str, "about:blank", false)) {
            return;
        }
        finderLivePrecheckLicenseUI.setMMTitle(str);
    }
}
