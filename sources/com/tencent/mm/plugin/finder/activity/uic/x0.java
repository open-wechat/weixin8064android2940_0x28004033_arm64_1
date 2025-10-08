package com.tencent.mm.plugin.finder.activity.uic;

import com.tencent.mm.ui.tools.z3;

/* loaded from: classes7.dex */
public final class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f96482d;

    public x0(c1 c1Var) {
        this.f96482d = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z3 z3Var = this.f96482d.I;
        if (z3Var != null) {
            z3Var.e();
        } else {
            kotlin.jvm.internal.o.o("keyboardHeightProvider");
            throw null;
        }
    }
}
