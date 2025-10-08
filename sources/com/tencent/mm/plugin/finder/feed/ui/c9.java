package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes6.dex */
public final class c9 implements pj0.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCreateVisitorModeUI f104005a;

    public c9(FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI) {
        this.f104005a = finderLiveCreateVisitorModeUI;
    }

    @Override // pj0.p
    public void a(pj0.d task, pj0.u status) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        im2.l0 l0Var = (im2.l0) task;
        pj0.u uVar = pj0.u.f327774f;
        FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI = this.f104005a;
        if (status == uVar && !com.tencent.mm.sdk.platformtools.x8.K0(l0Var.f271001h)) {
            finderLiveCreateVisitorModeUI.G = l0Var.f271001h;
            FinderLiveCreateVisitorModeUI.U6(finderLiveCreateVisitorModeUI);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(finderLiveCreateVisitorModeUI.f103558s, "upload avatar fail,status:" + status, null);
        finderLiveCreateVisitorModeUI.V6(true);
        ah0.v.V(new b9(finderLiveCreateVisitorModeUI));
    }
}
