package com.tencent.mm.plugin.appbrand.page;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes6.dex */
public class q0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ List f81923d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f81924e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandMenuHeader f81925f;

    public q0(AppBrandMenuHeader appBrandMenuHeader, List list, com.tencent.mm.plugin.appbrand.k6 k6Var) {
        this.f81925f = appBrandMenuHeader;
        this.f81923d = list;
        this.f81924e = k6Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f81923d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        w0 w0Var = (w0) this.f81923d.get(i16);
        ((u0) h3Var).f82027d.setText(w0Var.f82086b.f415717d);
        h3Var.itemView.setOnClickListener(new p0(this, w0Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        AppBrandMenuHeader appBrandMenuHeader = this.f81925f;
        return new u0(appBrandMenuHeader, LayoutInflater.from(appBrandMenuHeader.f81294e.getContext()).inflate(R.layout.dt7, viewGroup, false));
    }
}
