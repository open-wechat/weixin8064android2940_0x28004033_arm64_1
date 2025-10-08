package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class p4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentDrawer f102850d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f102851e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b7 f102852f;

    public p4(FinderCommentDrawer finderCommentDrawer, int i16, b7 b7Var) {
        this.f102850d = finderCommentDrawer;
        this.f102851e = i16;
        this.f102852f = b7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        RecyclerView recyclerView;
        FinderCommentDrawer finderCommentDrawer = this.f102850d;
        if (finderCommentDrawer.getReason() == 4 || finderCommentDrawer.getReason() == 10001 || (i16 = this.f102851e) <= 0) {
            return;
        }
        b7 b7Var = this.f102852f;
        if (i16 < b7Var.f100476g.h()) {
            tn2.n nVar = b7Var.f100482o;
            RecyclerView.LayoutManager layoutManager = (nVar == null || (recyclerView = nVar.s().getRecyclerView()) == null) ? null : recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$onAttach$7", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$onAttach$7", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }
}
