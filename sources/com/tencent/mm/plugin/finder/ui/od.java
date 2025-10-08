package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes13.dex */
public final class od implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121886d;

    public od(FinderSelectCoverUI finderSelectCoverUI) {
        this.f121886d = finderSelectCoverUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.ui.tools.z3 z3Var = this.f121886d.f121030s1;
        if (z3Var != null) {
            z3Var.d();
        } else {
            kotlin.jvm.internal.o.o("keyboardHeightProvider");
            throw null;
        }
    }
}
