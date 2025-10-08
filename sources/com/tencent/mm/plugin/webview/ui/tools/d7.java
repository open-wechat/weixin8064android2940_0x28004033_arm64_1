package com.tencent.mm.plugin.webview.ui.tools;

import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class d7 implements com.tencent.mm.ui.widget.dialog.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a6 f174036a;

    public d7(a6 a6Var) {
        this.f174036a = a6Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.z0
    public void onShow() {
        tw4.g4 g4Var;
        androidx.recyclerview.widget.d3 d3Var;
        a6 a6Var = this.f174036a;
        if (!a6Var.D) {
            ((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).ga(a6Var.E);
        }
        i7 i7Var = (i7) a6Var.f173842h.get(45);
        if (i7Var == null) {
            return;
        }
        a6Var.f173842h.remove(45);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = a6Var.f173835J;
        if (i1Var != null && i1Var.i() && (g4Var = a6Var.L) != null) {
            int iY = g4Var.y(7);
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = a6Var.f173835J;
            RecyclerView recyclerView = i1Var2.f198485x1;
            if (recyclerView != null && recyclerView.getLayoutManager() != null && (d3Var = i1Var2.W1) != null) {
                d3Var.f7684a = iY;
                i1Var2.f198485x1.getLayoutManager().startSmoothScroll(i1Var2.W1);
            }
        }
        a6Var.getClass();
        Bundle bundle = i7Var.f174788b;
        if (bundle != null && i7Var.f174787a == 45) {
            ResolveInfo resolveInfo = (ResolveInfo) bundle.getParcelable("show_browser_resolve_info");
            boolean z16 = bundle.getBoolean("show_browser_with_animation", false);
            if (resolveInfo != null) {
                zj4.x xVar = a6Var.f173840f;
                xVar.f445356c = null;
                xVar.f445355b = resolveInfo;
                WebViewUI webViewUIC = a6Var.c();
                ResolveInfo resolveInfo2 = xVar.f445355b;
                tw4.g4 g4Var2 = a6Var.L;
                String strB = zj4.r.b(webViewUIC, resolveInfo2);
                String str = String.format(webViewUIC.getString(R.string.l5g), strB);
                Drawable drawable = xVar.f445356c;
                if (drawable != null) {
                    a6Var.i(g4Var2, str, drawable, null, false, z16);
                } else {
                    new zj4.w(webViewUIC, strB, new j6(a6Var, g4Var2, str, false, z16)).execute(resolveInfo2);
                }
            }
        }
    }
}
