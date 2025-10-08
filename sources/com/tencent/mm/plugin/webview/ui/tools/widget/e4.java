package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.widget.ScrollView;

/* loaded from: classes6.dex */
public final class e4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f177036d;

    public e4(n4 n4Var) {
        this.f177036d = n4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4 n4Var = this.f177036d;
        ScrollView scrollView = n4Var.L;
        if (scrollView != null) {
            scrollView.scrollTo(n4Var.f().getWebScrollX(), n4Var.f().getWebScrollY());
        }
    }
}
