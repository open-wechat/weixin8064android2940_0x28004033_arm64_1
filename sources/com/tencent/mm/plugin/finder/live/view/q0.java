package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import wq4.o22;
import wq4.p22;

/* loaded from: classes9.dex */
public final class q0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public p22 f110225d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveAfterPluginRecommendLiveView f110226e;

    public q0(FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView) {
        this.f110226e = finderLiveAfterPluginRecommendLiveView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        LinkedList linkedList;
        p22 p22Var = this.f110225d;
        if (p22Var == null || (linkedList = p22Var.f407000h) == null) {
            return 0;
        }
        return linkedList.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        LinkedList linkedList;
        o22 o22Var;
        p0 holder = (p0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        q0 q0Var = holder.f110202d;
        p22 p22Var = q0Var.f110225d;
        if (p22Var != null && (linkedList = p22Var.f407000h) != null && (o22Var = (o22) ph5.n0.Y(linkedList, i16)) != null) {
            View view = holder.itemView;
            SimpleLivingCardView simpleLivingCardView = view instanceof SimpleLivingCardView ? (SimpleLivingCardView) view : null;
            if (simpleLivingCardView != null) {
                FinderObject finderObject = (FinderObject) o22Var.getCustom(2);
                int i17 = SimpleLivingCardView.f109764g;
                simpleLivingCardView.c(finderObject, i16, 1.7776f);
            }
            View view2 = holder.itemView;
            SimpleLivingCardView simpleLivingCardView2 = view2 instanceof SimpleLivingCardView ? (SimpleLivingCardView) view2 : null;
            if (simpleLivingCardView2 != null) {
                c75.o.c(simpleLivingCardView2, new o0(o22Var, q0Var.f110226e));
            }
        }
        vc4.c cVar = vc4.c.f380935a;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        cVar.f(itemView);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        SimpleLivingCardView simpleLivingCardView = new SimpleLivingCardView(context, null);
        simpleLivingCardView.setLayoutParams(new ViewGroup.LayoutParams(is4.a.a(parent.getContext(), 162.0f), is4.a.a(parent.getContext(), 288.0f)));
        simpleLivingCardView.setReportObj(this.f110226e.getReportObj());
        return new p0(this, simpleLivingCardView);
    }
}
