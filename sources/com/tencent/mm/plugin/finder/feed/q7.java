package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ix0;

/* loaded from: classes2.dex */
public final class q7 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e8 f102947a;

    /* renamed from: b */
    public final /* synthetic */ pj0.r f102948b;

    public q7(e8 e8Var, pj0.r rVar) {
        this.f102947a = e8Var;
        this.f102948b = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ArrayList arrayList;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        LinkedList linkedList = (LinkedList) obj;
        kotlin.jvm.internal.o.d(linkedList);
        boolean z16 = !linkedList.isEmpty();
        e8 e8Var = this.f102947a;
        if (z16) {
            int size = e8Var.f100778p.size();
            Iterator it = linkedList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                arrayList = e8Var.f100778p;
                if (!zHasNext) {
                    break;
                }
                ix0 ix0Var = (ix0) it.next();
                Iterator it5 = arrayList.iterator();
                int i16 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    if (kotlin.jvm.internal.o.b(((sf2.b1) it5.next()).f355268d.f401936f, ix0Var.f401936f)) {
                        break;
                    }
                    i16++;
                }
                if (!(i16 >= 0)) {
                    kotlin.jvm.internal.o.d(ix0Var);
                    arrayList.add(new sf2.b1(ix0Var, e8Var.a().getUnsignedId()));
                }
            }
            tn2.c cVar = e8Var.f100779q;
            if (cVar != null && (recyclerView = cVar.n().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyItemRangeInserted(size, arrayList.size() - size);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FavListDrawerPresenter", "[loadMoreData] empty!", null);
        }
        s65.q3 q3Var = new s65.q3(0);
        q3Var.f352593f = e8Var.f100783u;
        int size2 = linkedList.size();
        q3Var.f352595h = size2;
        if (size2 > 0) {
            q3Var.f352594g = false;
        }
        tn2.c cVar2 = e8Var.f100779q;
        if (cVar2 != null) {
            cVar2.n().onPreFinishLoadMoreSmooth(q3Var);
        }
        this.f102948b.b(pj0.u.f327774f);
        return oh5.f0.f319900a;
    }
}
