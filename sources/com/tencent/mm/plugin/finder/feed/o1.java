package com.tencent.mm.plugin.finder.feed;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class o1 extends WxRecyclerAdapter {
    public final /* synthetic */ b2 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(ArrayList arrayList, b2 b2Var, c75.s sVar, boolean z16) {
        super(sVar, arrayList, z16);
        this.H = b2Var;
    }

    @Override // c75.n0, com.tencent.mm.ui.recyclerview.SynchronizedAdapter, androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16, List payloads) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        super.onBindViewHolder(holder, i16, payloads);
        this.H.getClass();
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter
    public void u0(RecyclerView recyclerView) {
        h42.n nVarM3;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        b2 b2Var = this.H;
        MMActivity context = b2Var.f100458d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar == null || (nVarM3 = jzVar.M3(b2Var.f100459e)) == null) {
            return;
        }
        new h42.h(nVarM3).onScrollStateChanged(recyclerView, 5);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, androidx.recyclerview.widget.c2
    /* renamed from: x0 */
    public void onViewAttachedToWindow(c75.s0 holder) {
        Object obj;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            return;
        }
        if (holder.getItemViewType() == 0 || holder.getItemViewType() == -1) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
            return;
        }
        ((q2) this.H).getClass();
        if (holder.getItemViewType() == -2 || ((obj = holder.f20434h) != null && kotlin.jvm.internal.o.b(obj, -2))) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
    }
}
