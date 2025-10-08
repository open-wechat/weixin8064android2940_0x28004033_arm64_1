package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes2.dex */
public final class e5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b7 f100762a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pj0.r f100763b;

    public e5(b7 b7Var, pj0.r rVar) {
        this.f100762a = b7Var;
        this.f100763b = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        b7 b7Var = this.f100762a;
        boolean z16 = true;
        b7Var.H = true;
        List list = ((v2) obj).f105014b;
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.DrawerPresenter", "[preloadNextPage] empty!", null);
            b7Var.H = false;
        } else {
            com.tencent.mm.plugin.finder.feed.model.y yVar = b7Var.f100476g;
            int iH = yVar.h();
            yVar.b(list, false, true);
            tn2.n nVar = b7Var.f100482o;
            if (nVar != null && (recyclerView = nVar.s().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyItemRangeInserted(iH, yVar.h() - iH);
            }
        }
        s65.q3 q3Var = new s65.q3(0);
        q3Var.f352593f = b7Var.f100494u;
        q3Var.f352595h = list != null ? list.size() : 0;
        q3Var.f352594g = false;
        tn2.n nVar2 = b7Var.f100482o;
        if (nVar2 != null) {
            nVar2.s().onPreFinishLoadMoreSmooth(q3Var);
        }
        this.f100763b.b(pj0.u.f327774f);
        if (list != null && !list.isEmpty()) {
            z16 = false;
        }
        if (!z16) {
            b7.v(b7Var, list);
        }
        return oh5.f0.f319900a;
    }
}
