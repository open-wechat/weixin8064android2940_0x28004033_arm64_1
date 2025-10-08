package com.tencent.mm.plugin.finder.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes2.dex */
public final class gj extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public int f124254d = -1;

    /* renamed from: e, reason: collision with root package name */
    public List f124255e = ph5.p0.f327427d;

    /* renamed from: f, reason: collision with root package name */
    public hq f124256f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ij f124257g;

    public gj(ij ijVar) {
        this.f124257g = ijVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f124255e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        iq iqVar;
        ej holder = (ej) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        List list = this.f124255e;
        if (list != null) {
            if (!(i16 < list.size())) {
                list = null;
            }
            if (list == null || (iqVar = (iq) list.get(i16)) == null) {
                return;
            }
            holder.f124129e.setVisibility(iqVar.f124410c ? 0 : 8);
            holder.f124128d.setText(iqVar.f124409b);
            holder.itemView.setOnClickListener(new fj(i16, this, iqVar, this.f124257g));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.e3d, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new ej(this, viewInflate);
    }
}
