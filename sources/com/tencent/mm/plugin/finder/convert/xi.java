package com.tencent.mm.plugin.finder.convert;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;

/* loaded from: classes2.dex */
public final class xi extends c75.r {

    /* renamed from: e */
    public final Rect f99255e = new Rect();

    /* renamed from: f */
    public final wi f99256f = new wi(this);

    /* renamed from: g */
    public View f99257g;

    @Override // c75.r
    public int e() {
        return R.layout.m;
    }

    @Override // c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
        wi wiVar = this.f99256f;
        recyclerView.U0(wiVar);
        recyclerView.f(wiVar);
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.s item = (sf2.s) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        this.f99257g = holder.itemView;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        holder.itemView.setOnClickListener(new ui(recyclerView, holder));
    }
}
