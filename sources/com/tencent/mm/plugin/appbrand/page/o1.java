package com.tencent.mm.plugin.appbrand.page;

import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes6.dex */
public final class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f81838d;

    public o1(w1 w1Var) {
        this.f81838d = w1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w1 w1Var = this.f81838d;
        ViewParent parent = w1Var.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(w1Var);
        }
    }
}
