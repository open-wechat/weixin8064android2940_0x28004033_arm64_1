package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class ao implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ lo f125770a;

    public ao(lo loVar) {
        this.f125770a = loVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        com.tencent.mm.plugin.finder.feed.b7 b7VarC3 = this.f125770a.C3();
        pj0.t tVar = b7VarC3.F;
        if (tVar == null) {
            return true;
        }
        tVar.b(new pj0.r(new com.tencent.mm.plugin.finder.feed.z3(b7VarC3), null, 2, null));
        return true;
    }
}
