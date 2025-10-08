package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes13.dex */
public final class pd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121922d;

    public pd(FinderSelectCoverUI finderSelectCoverUI) {
        this.f121922d = finderSelectCoverUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.ui.tools.z3 z3Var = this.f121922d.f121030s1;
        if (z3Var != null) {
            z3Var.e();
        } else {
            kotlin.jvm.internal.o.o("keyboardHeightProvider");
            throw null;
        }
    }
}
