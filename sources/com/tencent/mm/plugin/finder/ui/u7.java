package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class u7 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f122147d;

    public u7(List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f122147d = dataList;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f122147d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        v7 holder = (v7) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = com.tencent.mm.ui.ad.b(parent.getContext()).inflate(R.layout.cyf, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new v7(viewInflate);
    }
}
