package com.tencent.mm.plugin.finder.webview;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class f0 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f128667d;

    public f0(l0 l0Var) {
        this.f128667d = l0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        androidx.lifecycle.o lifecycle;
        l0 l0Var = this.f128667d;
        l0Var.getClass();
        m2.j("Finder.AdCenterDialog", "onDismiss", null);
        l0.f128681n = false;
        DialogInterface.OnDismissListener onDismissListener = l0Var.f128691j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(l0Var.f128683b);
        }
        MMWebView mMWebView = l0Var.f128692k.f222940d;
        if (mMWebView != null) {
            mMWebView.setWebViewCallbackClient(null);
        }
        MMActivity mMActivity = l0Var.f128689h;
        if (mMActivity != null && (lifecycle = mMActivity.getLifecycle()) != null) {
            lifecycle.c(l0Var.f128694m);
        }
        l0Var.f128687f = false;
        p0 p0Var = l0Var.f128693l;
        if (p0Var != null) {
            p0Var.release();
        }
    }
}
