package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class in extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final List f98023e = new ArrayList();

    @Override // c75.r
    public int e() {
        return R.layout.aks;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.i item = (sf2.i) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.n(R.id.mgs);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        List list = this.f98023e;
        View viewN = holder.n(R.id.mgk);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        ((ArrayList) list).add(viewN);
        View viewN2 = holder.n(R.id.mgl);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        ((ArrayList) list).add(viewN2);
        View viewN3 = holder.n(R.id.mgm);
        kotlin.jvm.internal.o.f(viewN3, "getView(...)");
        ((ArrayList) list).add(viewN3);
    }
}
