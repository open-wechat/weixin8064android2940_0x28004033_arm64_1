package com.tencent.mm.plugin.finder.feed.ui;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class m6 extends WxRecyclerAdapter {
    public final /* synthetic */ y6 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(y6 y6Var, c75.s sVar, ArrayList arrayList) {
        super(sVar, arrayList, true);
        this.H = y6Var;
    }

    @Override // c75.n0, com.tencent.mm.ui.recyclerview.SynchronizedAdapter, androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16, List payloads) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        super.onBindViewHolder(holder, i16, payloads);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter
    public void u0(RecyclerView recyclerView) {
        h42.n nVarM3;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        MMFragmentActivity context = this.H.f104912d;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        if (jzVar == null || (nVarM3 = jzVar.M3(-1)) == null) {
            return;
        }
        new h42.h(nVarM3).onScrollStateChanged(recyclerView, 5);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, androidx.recyclerview.widget.c2
    /* renamed from: x0 */
    public void onViewAttachedToWindow(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            return;
        }
        int itemViewType = holder.getItemViewType();
        y6 y6Var = this.H;
        y6Var.getClass();
        if (itemViewType == 0 || holder.getItemViewType() == y6Var.f104925t) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
    }
}
