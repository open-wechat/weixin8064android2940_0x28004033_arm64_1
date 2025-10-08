package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.x51;

/* loaded from: classes2.dex */
public final class ca extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveHistoryUI f104006d;

    public ca(FinderLiveHistoryUI finderLiveHistoryUI) {
        this.f104006d = finderLiveHistoryUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f104006d.f103585v).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws Resources.NotFoundException {
        aa holder = (aa) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderLiveHistoryUI finderLiveHistoryUI = this.f104006d;
        x51 x51Var = (x51) ((ArrayList) finderLiveHistoryUI.f103585v).get(i16);
        holder.f103929d.setText(md2.j4.r(md2.j4.f304079a, x51Var.getInteger(2) * 1000, null, false, false, 14, null));
        holder.f103930e.setText(x51Var.getString(3));
        holder.f103931f.setText(finderLiveHistoryUI.getContext().getResources().getString(R.string.dtv, com.tencent.mm.plugin.finder.assist.w2.f(x51Var.getInteger(4))));
        holder.itemView.setOnClickListener(new ba(finderLiveHistoryUI, x51Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f104006d.getContext()).inflate(R.layout.aso, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new aa(this, viewInflate);
    }
}
