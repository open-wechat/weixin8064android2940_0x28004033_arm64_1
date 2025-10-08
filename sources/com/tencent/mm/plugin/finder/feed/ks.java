package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class ks extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ qs f101357a;

    public ks(qs qsVar) {
        this.f101357a = qsVar;
    }

    @Override // s65.o3
    public void b(int i16) {
        this.f101357a.f102999e.onLoadMore();
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        fk2.p1.o(fk2.p1.f230543a, 2, false, null, false, 0L, false, 60, null);
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        this.f101357a.f102999e.onRefresh();
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        qs qsVar = this.f101357a;
        qsVar.f102999e.onRefreshEnd(reason);
        fk2.p1 p1Var = fk2.p1.f230543a;
        MMActivity activity = qsVar.f102998d;
        kotlin.jvm.internal.o.g(activity, "activity");
        fk2.p1.o(p1Var, 2, false, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), false, 0L, false, 56, null);
    }
}
