package com.tencent.mm.plugin.finder.uniComments;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes2.dex */
public final class v implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ o0 f122653a;

    /* renamed from: b */
    public final /* synthetic */ pj0.r f122654b;

    public v(o0 o0Var, pj0.r rVar) {
        this.f122653a = o0Var;
        this.f122654b = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        List list = (List) obj;
        kotlin.jvm.internal.o.d(list);
        boolean z16 = !list.isEmpty();
        o0 o0Var = this.f122653a;
        if (z16) {
            int iE = o0Var.f122550h.e();
            o1 o1Var = o0Var.f122550h;
            o1Var.b(list, false, true);
            a2 a2Var = o0Var.f122554o;
            if (a2Var != null && (recyclerView = a2Var.k().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyItemRangeInserted(iE, o1Var.e() - iE);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "[loadMoreData] empty!", null);
        }
        s65.q3 q3Var = new s65.q3(0);
        q3Var.f352593f = o0Var.f122559t;
        int size = list.size();
        q3Var.f352595h = size;
        if (size > 0) {
            q3Var.f352594g = false;
        }
        a2 a2Var2 = o0Var.f122554o;
        if (a2Var2 != null) {
            a2Var2.k().onPreFinishLoadMoreSmooth(q3Var);
        }
        this.f122654b.b(pj0.u.f327774f);
        return oh5.f0.f319900a;
    }
}
