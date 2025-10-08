package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.content.Context;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public final class c3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f174356e;

    public c3(int i16, int i17, int i18, l3 l3Var) {
        this.f174355d = i16;
        this.f174356e = l3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseSearchWebViewUI baseSearchWebViewUI;
        tw4.d5 d5Var;
        l3 l3Var = this.f174356e;
        BaseSearchWebViewUI baseSearchWebViewUI2 = (BaseSearchWebViewUI) l3Var.f174472b.get();
        if (baseSearchWebViewUI2 != null) {
            baseSearchWebViewUI2.H9(l3Var.D);
        }
        Context context = l3Var.f174471a;
        if (this.f174355d == 12) {
            String string = context.getString(R.string.mul);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
            r1Var.g(string);
            r1Var.a(true);
            r1Var.c(null, null);
            r1Var.o();
        } else {
            String string2 = context.getString(R.string.mum);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
            r1Var2.g(string2);
            r1Var2.a(true);
            r1Var2.c(null, null);
            r1Var2.o();
        }
        tw4.d5 d5Var2 = l3Var.f174482l;
        if (d5Var2 != null) {
            if ((d5Var2.isShowing()) && (d5Var = l3Var.f174482l) != null) {
                d5Var.dismiss();
            }
        }
        WeakReference weakReference = l3Var.f174472b;
        if (weakReference == null || (baseSearchWebViewUI = (BaseSearchWebViewUI) weakReference.get()) == null) {
            return;
        }
        baseSearchWebViewUI.y9();
    }
}
