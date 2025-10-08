package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class nt extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ tt f102728a;

    public nt(tt ttVar) {
        this.f102728a = ttVar;
    }

    @Override // s65.o3
    public void b(int i16) {
        this.f102728a.f103255e.onLoadMore();
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        fk2.p1.o(fk2.p1.f230543a, 2, false, null, false, 0L, false, 60, null);
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        tt ttVar = this.f102728a;
        ttVar.f103255e.onRefresh();
        if (i16 == 1 && ((Number) a20.f118939a.Z().p()).intValue() == 1) {
            MMActivity context = ttVar.f103254d;
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
            if (jzVar != null) {
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((fk2.f3) mVarC).Ba(jzVar.J3(), 3, 0);
            }
        }
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        tt ttVar = this.f102728a;
        ttVar.f103255e.onRefreshEnd(reason);
        fk2.p1 p1Var = fk2.p1.f230543a;
        MMActivity activity = ttVar.f103254d;
        kotlin.jvm.internal.o.g(activity, "activity");
        fk2.p1.o(p1Var, 2, false, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), false, 0L, false, 56, null);
    }
}
