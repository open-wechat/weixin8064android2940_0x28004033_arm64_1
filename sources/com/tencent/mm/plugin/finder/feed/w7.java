package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.i86;
import wq4.ix0;

/* loaded from: classes2.dex */
public final class w7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f105098a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e8 f105099b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f105100c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f105101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pj0.r f105102e;

    public w7(di5.l lVar, e8 e8Var, boolean z16, long j16, pj0.r rVar) {
        this.f105098a = lVar;
        this.f105099b = e8Var;
        this.f105100c = z16;
        this.f105101d = j16;
        this.f105102e = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList linkedList;
        tn2.c cVar;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView2;
        androidx.recyclerview.widget.c2 adapter2;
        oh5.o oVar = (oh5.o) obj;
        di5.l lVar = this.f105098a;
        if (lVar == null || (linkedList = (LinkedList) lVar.invoke(oVar.f319916e)) == null) {
            linkedList = (LinkedList) oVar.f319916e;
        }
        e8 e8Var = this.f105099b;
        tn2.c cVar2 = e8Var.f100779q;
        if (cVar2 != null) {
            FrameLayout frameLayout = cVar2.f365987i;
            if (frameLayout == null) {
                kotlin.jvm.internal.o.o("loadingLayout");
                throw null;
            }
            frameLayout.setVisibility(8);
            cVar2.l().setOnClickListener(null);
        }
        boolean z16 = this.f105100c;
        if (!z16) {
            tn2.c cVar3 = e8Var.f100779q;
            if (cVar3 != null) {
                cVar3.n().P(linkedList != null ? linkedList.size() : 0);
            }
        } else if (!e8Var.f100783u && (cVar = e8Var.f100779q) != null) {
            RefreshLoadMoreLayout.I(cVar.n(), null, 1, null);
        }
        if (z16 && !e8Var.f100782t) {
            tn2.c cVar4 = e8Var.f100779q;
            if (cVar4 != null) {
                cVar4.g(false);
            }
            tn2.c cVar5 = e8Var.f100779q;
            if (cVar5 != null) {
                cVar5.h().l(true);
            }
        }
        Object obj2 = oVar.f319917f;
        ArrayList arrayList = e8Var.f100778p;
        if (obj2 != null) {
            if (!(((i86) obj2).getInteger(0) == 0)) {
                sf2.b1 b1Var = new sf2.b1(new ix0(), e8Var.a().getUnsignedId());
                b1Var.f355270f = (i86) oVar.f319917f;
                arrayList.add(b1Var);
            }
        }
        if (linkedList == null || linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", "refresh header title...", null);
            if (z16) {
                arrayList.clear();
                tn2.c cVar6 = e8Var.f100779q;
                if (cVar6 != null && (recyclerView = cVar6.n().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
                if (((Boolean) oVar.f319915d).booleanValue()) {
                    tn2.c cVar7 = e8Var.f100779q;
                    if (cVar7 != null) {
                        FrameLayout frameLayout2 = cVar7.f365987i;
                        if (frameLayout2 == null) {
                            kotlin.jvm.internal.o.o("loadingLayout");
                            throw null;
                        }
                        frameLayout2.setVisibility(0);
                        View view = cVar7.f365988m;
                        if (view == null) {
                            kotlin.jvm.internal.o.o("loadingView");
                            throw null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        cVar7.k().setVisibility(0);
                        View viewL = cVar7.l();
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewL, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewL.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewL, "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                } else {
                    tn2.c cVar8 = e8Var.f100779q;
                    if (cVar8 != null) {
                        v7 v7Var = new v7(e8Var);
                        FrameLayout frameLayout3 = cVar8.f365987i;
                        if (frameLayout3 == null) {
                            kotlin.jvm.internal.o.o("loadingLayout");
                            throw null;
                        }
                        frameLayout3.setVisibility(0);
                        View view2 = cVar8.f365988m;
                        if (view2 == null) {
                            kotlin.jvm.internal.o.o("loadingView");
                            throw null;
                        }
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        cVar8.k().setVisibility(8);
                        View viewL2 = cVar8.l();
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(0);
                        Collections.reverse(arrayList5);
                        ie0.a.d(viewL2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewL2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(viewL2, "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        cVar8.l().setOnClickListener(new tn2.b(v7Var));
                    }
                }
            }
            e8Var.g();
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(new sf2.b1((ix0) it.next(), e8Var.a().getUnsignedId()));
            }
            tn2.c cVar9 = e8Var.f100779q;
            if (cVar9 != null && (recyclerView2 = cVar9.n().getRecyclerView()) != null && (adapter2 = recyclerView2.getAdapter()) != null) {
                adapter2.notifyDataSetChanged();
            }
        }
        StringBuilder sb6 = new StringBuilder("[refreshData] Cost=");
        sb6.append(System.currentTimeMillis() - this.f105101d);
        sb6.append("ms, succ:");
        sb6.append(linkedList != null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", sb6.toString(), null);
        this.f105102e.b(pj0.u.f327774f);
        return oh5.f0.f319900a;
    }
}
