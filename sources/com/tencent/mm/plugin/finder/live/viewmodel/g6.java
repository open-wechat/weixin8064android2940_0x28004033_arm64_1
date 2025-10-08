package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;

/* loaded from: classes3.dex */
public final class g6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w7 f110666d;

    public g6(w7 w7Var) {
        this.f110666d = w7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f110666d.f111039v;
        if (view != null) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
        }
    }
}
