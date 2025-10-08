package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes2.dex */
public final class b4 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ b7 f100465a;

    /* renamed from: b */
    public final /* synthetic */ pj0.r f100466b;

    public b4(b7 b7Var, pj0.r rVar) {
        this.f100465a = b7Var;
        this.f100466b = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        List list = ((v2) obj).f105014b;
        boolean z16 = true;
        boolean z17 = list == null || list.isEmpty();
        b7 b7Var = this.f100465a;
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.DrawerPresenter", "[loadMoreData] empty!", null);
        } else {
            int iH = b7Var.f100476g.h();
            com.tencent.mm.plugin.finder.feed.model.y yVar = b7Var.f100476g;
            yVar.b(list, false, true);
            tn2.n nVar = b7Var.f100482o;
            if (nVar != null && (recyclerView = nVar.s().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyItemRangeInserted(iH, yVar.h() - iH);
            }
        }
        s65.q3 q3Var = new s65.q3(0);
        q3Var.f352593f = b7Var.f100494u;
        int size = list != null ? list.size() : 0;
        q3Var.f352595h = size;
        if (size > 0) {
            q3Var.f352594g = false;
        }
        tn2.n nVar2 = b7Var.f100482o;
        if (nVar2 != null) {
            nVar2.s().onPreFinishLoadMoreSmooth(q3Var);
        }
        this.f100466b.b(pj0.u.f327774f);
        if (list != null && !list.isEmpty()) {
            z16 = false;
        }
        if (!z16) {
            b7.v(b7Var, list);
        }
        return oh5.f0.f319900a;
    }
}
