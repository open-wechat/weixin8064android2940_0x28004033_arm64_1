package com.tencent.mm.plugin.appbrand.page;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class z0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f82202d;

    public z0(List list) {
        ArrayList arrayList = new ArrayList();
        this.f82202d = arrayList;
        arrayList.addAll(list);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f82202d).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        y0 y0Var = (y0) h3Var;
        x0 x0Var = (x0) ((ArrayList) this.f82202d).get(i16);
        y0Var.f82178d.setText(x0Var.f82129a);
        y0Var.f82179e.setText(x0Var.f82130b);
        y0Var.itemView.setOnClickListener(x0Var.f82131c);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new y0(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f44149fj, (ViewGroup) null));
    }
}
