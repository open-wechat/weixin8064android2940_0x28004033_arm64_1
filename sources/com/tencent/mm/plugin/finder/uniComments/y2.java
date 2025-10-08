package com.tencent.mm.plugin.finder.uniComments;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes2.dex */
public final class y2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ q3 f122685a;

    /* renamed from: b */
    public final /* synthetic */ pj0.r f122686b;

    public y2(q3 q3Var, pj0.r rVar) {
        this.f122685a = q3Var;
        this.f122686b = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        List list = (List) obj;
        kotlin.jvm.internal.o.d(list);
        boolean z16 = !list.isEmpty();
        q3 q3Var = this.f122685a;
        if (z16) {
            int iF = q3Var.f122593f.f();
            p4 p4Var = q3Var.f122593f;
            p4Var.b(list, false, true);
            a5 a5Var = q3Var.f122597m;
            if (a5Var != null && (recyclerView = a5Var.s().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyItemRangeInserted(iF, p4Var.f() - iF);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MusicUni.DrawerPresenter", "[loadMoreData] empty!", null);
        }
        s65.q3 q3Var2 = new s65.q3(0);
        q3Var2.f352593f = q3Var.f122601q;
        int size = list.size();
        q3Var2.f352595h = size;
        if (size > 0) {
            q3Var2.f352594g = false;
        }
        a5 a5Var2 = q3Var.f122597m;
        if (a5Var2 != null) {
            a5Var2.s().onPreFinishLoadMoreSmooth(q3Var2);
        }
        this.f122686b.b(pj0.u.f327774f);
        return oh5.f0.f319900a;
    }
}
