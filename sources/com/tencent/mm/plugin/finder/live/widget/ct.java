package com.tencent.mm.plugin.finder.live.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class ct extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f111486d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f111487e;

    public ct(List options, di5.l onOptionSelected) {
        kotlin.jvm.internal.o.g(options, "options");
        kotlin.jvm.internal.o.g(onOptionSelected, "onOptionSelected");
        this.f111486d = options;
        this.f111487e = onOptionSelected;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f111486d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.e5r, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new dt(viewInflate);
    }

    public abstract Set v();
}
