package wd2;

import android.view.View;

/* loaded from: classes.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390946d;

    public l0(x3 x3Var) {
        this.f390946d = x3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x3 x3Var = this.f390946d;
        x3Var.V3().smoothScrollTo(0, ((View) ((oh5.n) x3Var.f391160n).getValue()).getTop());
    }
}
