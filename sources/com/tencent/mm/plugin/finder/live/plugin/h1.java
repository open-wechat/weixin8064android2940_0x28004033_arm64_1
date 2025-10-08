package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h1 extends f1 {

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f106803e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(l3 l3Var, ArrayList list) {
        super(list);
        kotlin.jvm.internal.o.g(list, "list");
    }

    @Override // androidx.recyclerview.widget.c2
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f106803e = recyclerView;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        i1 holder = (i1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f106586d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        e1 e1Var = (e1) obj;
        holder.f106946g.setVisibility(8);
        holder.itemView.setOnClickListener(new g1(this));
        boolean z16 = e1Var.f106456e.length() > 0;
        TextView textView = holder.f106945f;
        if (z16) {
            textView.setVisibility(0);
            textView.setText(e1Var.f106456e);
        } else {
            textView.setVisibility(8);
        }
        holder.f106943d.setText(e1Var.f106454c);
        holder.f106944e.setText(e1Var.f106457f);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.dnt, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new i1(viewInflate);
    }
}
