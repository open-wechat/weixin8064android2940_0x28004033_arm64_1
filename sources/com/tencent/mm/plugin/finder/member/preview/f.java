package com.tencent.mm.plugin.finder.member.preview;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes2.dex */
public final class f implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ j f114296a;

    /* renamed from: b */
    public final /* synthetic */ RecyclerView f114297b;

    /* renamed from: c */
    public final /* synthetic */ FinderRefreshLayout f114298c;

    public f(j jVar, RecyclerView recyclerView, FinderRefreshLayout finderRefreshLayout) {
        this.f114296a = jVar;
        this.f114297b = recyclerView;
        this.f114298c = finderRefreshLayout;
    }

    @Override // k75.c
    public void a(boolean z16) {
        j jVar = this.f114296a;
        String finderAuthorUsername = jVar.f114318h;
        c2 adapter = this.f114297b.getAdapter();
        jVar.getClass();
        kotlin.jvm.internal.o.g(finderAuthorUsername, "finderAuthorUsername");
        FinderRefreshLayout refreshLayout = this.f114298c;
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
        ah0.v.S(new if2.a(null, finderAuthorUsername, "", jVar.f114324q, null, 0).j(), new i(jVar, adapter, refreshLayout, finderAuthorUsername));
    }

    @Override // k75.c
    public boolean onLoadMore() {
        j jVar = this.f114296a;
        String finderAuthorUsername = jVar.f114318h;
        c2 adapter = this.f114297b.getAdapter();
        jVar.getClass();
        kotlin.jvm.internal.o.g(finderAuthorUsername, "finderAuthorUsername");
        FinderRefreshLayout refreshLayout = this.f114298c;
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
        ah0.v.S(new if2.a(null, finderAuthorUsername, "", jVar.f114324q, jVar.f114316f, 2).j(), new h(jVar, adapter, refreshLayout, finderAuthorUsername));
        return true;
    }
}
