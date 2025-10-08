package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes2.dex */
public final class ti extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f98913e;

    /* renamed from: f, reason: collision with root package name */
    public View f98914f;

    public ti(di5.l onClickMoreView) {
        kotlin.jvm.internal.o.g(onClickMoreView, "onClickMoreView");
        this.f98913e = onClickMoreView;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f43941l;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.i1 item = (sf2.i1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        this.f98914f = holder.itemView;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        holder.itemView.findViewById(R.id.jrd).setOnClickListener(new si(this));
    }
}
