package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class zh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f128498d;

    public zh(kotlin.jvm.internal.h0 h0Var) {
        this.f128498d = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ym2.b0 b0Var = (ym2.b0) this.f128498d.f292782d;
        if (b0Var != null) {
            b0Var.o("FinderHDRVideoOrientationUIC", false, true);
        }
    }
}
