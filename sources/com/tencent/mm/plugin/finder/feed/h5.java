package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class h5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b7 f101020a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pj0.r f101021b;

    public h5(b7 b7Var, pj0.r rVar) {
        this.f101020a = b7Var;
        this.f101021b = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        androidx.recyclerview.widget.c2 adapter;
        com.tencent.mm.plugin.finder.feed.model.y yVar;
        int top;
        int iT0;
        b7 b7Var = this.f101020a;
        boolean z16 = true;
        b7Var.G = true;
        List list = ((v2) obj).f105014b;
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.DrawerPresenter", "[preloadPrevPage] empty!", null);
            b7Var.G = false;
        } else {
            tn2.n nVar = b7Var.f100482o;
            RecyclerView recyclerView = nVar != null ? nVar.s().getRecyclerView() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int childCount = recyclerView.getChildCount();
                int i16 = 0;
                while (true) {
                    yVar = b7Var.f100476g;
                    if (i16 >= childCount) {
                        top = 0;
                        iT0 = -1;
                        break;
                    }
                    View childAt = recyclerView.getChildAt(i16);
                    iT0 = recyclerView.t0(childAt);
                    sf2.y0 y0Var = (sf2.y0) ph5.n0.Y(yVar.f102602d, iT0);
                    if (y0Var != null && !(y0Var instanceof sf2.z0)) {
                        top = childAt.getTop();
                        break;
                    }
                    i16++;
                }
                yVar.b(list, true, false);
                adapter.notifyItemRangeInserted(yVar.f102601c == null ? 0 : 1, list.size());
                if (iT0 != -1) {
                    int size = iT0 + list.size();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(top));
                    arrayList.add(Integer.valueOf(size));
                    Collections.reverse(arrayList);
                    ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter", "insertItemsOnPreloadPrev", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                    ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter", "insertItemsOnPreloadPrev", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                }
            }
        }
        b7Var.f100479l1 = false;
        b7Var.M(false);
        this.f101021b.b(pj0.u.f327774f);
        if (list != null && !list.isEmpty()) {
            z16 = false;
        }
        if (!z16) {
            b7.v(b7Var, list);
        }
        b7.n(b7Var);
        return oh5.f0.f319900a;
    }
}
