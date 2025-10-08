package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class gc extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f104325d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveRemindConsumeWecoinUI f104326e;

    public gc(FinderLiveRemindConsumeWecoinUI finderLiveRemindConsumeWecoinUI, List itemList) {
        kotlin.jvm.internal.o.g(itemList, "itemList");
        this.f104326e = finderLiveRemindConsumeWecoinUI;
        this.f104325d = itemList;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f104325d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        ic holder = (ic) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderLiveRemindConsumeWecoinUI finderLiveRemindConsumeWecoinUI = this.f104326e;
        holder.f104399d.setOnClickListener(new fc(finderLiveRemindConsumeWecoinUI, i16));
        Resources resources = finderLiveRemindConsumeWecoinUI.getContext().getResources();
        List list = this.f104325d;
        holder.f104400e.setText(resources.getString(R.string.ebm, Long.valueOf(((hc) list.get(i16)).f104360a)));
        holder.f104401f.setVisibility(((hc) list.get(i16)).f104361b ? 0 : 8);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ayg, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new ic(viewInflate);
    }
}
