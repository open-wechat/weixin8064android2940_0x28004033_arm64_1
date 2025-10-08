package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.plugin.finder.live.plugin.dl0;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class f3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public List f110641d = new ArrayList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f110641d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        e3 holder = (e3) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        d3 data = (d3) this.f110641d.get(i16);
        kotlin.jvm.internal.o.g(data, "data");
        dl0 dl0Var = data.f110572b;
        View view = dl0Var.f106398d;
        if (!kotlin.jvm.internal.o.b(view.getParent(), holder.itemView)) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            View view2 = holder.itemView;
            kotlin.jvm.internal.o.e(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view2).addView(view, new ViewGroup.LayoutParams(-1, -1));
        }
        dl0Var.b(data);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        RoundCornerRelativeLayout roundCornerRelativeLayout = new RoundCornerRelativeLayout(context);
        roundCornerRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        roundCornerRelativeLayout.setRadius(is4.a.a(parent.getContext(), 12.0f));
        return new e3(roundCornerRelativeLayout);
    }
}
