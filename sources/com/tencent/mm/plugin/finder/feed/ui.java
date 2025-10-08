package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class ui implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dj f103327a;

    public ui(dj djVar) {
        this.f103327a = djVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        zk zkVar = this.f103327a.f100709b;
        MMActivity context = zkVar.f105435d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        fk2.o0 o0VarN3 = jzVar != null ? jzVar.N3(-1) : null;
        fk2.x0 x0Var = o0VarN3 instanceof fk2.x0 ? (fk2.x0) o0VarN3 : null;
        if (x0Var != null) {
            ah0.v.N("FinderReporterThread", new fk2.u0(x0Var));
        }
        return BaseFeedLoader.requestLoadMore$default(zkVar.e(), false, 1, null);
    }
}
