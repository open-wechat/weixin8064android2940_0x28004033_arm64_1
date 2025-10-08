package com.tencent.mm.plugin.appbrand.page;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes4.dex */
public class e0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ wq4.d9 f81496d;

    /* renamed from: e */
    public final /* synthetic */ String f81497e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandMenuHeader f81498f;

    public e0(AppBrandMenuHeader appBrandMenuHeader, wq4.d9 d9Var, String str) {
        this.f81498f = appBrandMenuHeader;
        this.f81496d = d9Var;
        this.f81497e = str;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f81496d.f397232g.f394541d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        wq4.d9 d9Var = this.f81496d;
        wq4.b9 b9Var = (wq4.b9) d9Var.f397232g.f394541d.get(i16);
        v0 v0Var = (v0) h3Var;
        hl.c cVar = v0Var.f82056d;
        if (cVar.f262520d == null) {
            cVar.f262520d = (TextView) cVar.f262517a.findViewById(R.id.u20);
        }
        cVar.f262520d.setText(b9Var.f395368d);
        hl.c cVar2 = v0Var.f82056d;
        ImageView imageViewA = cVar2.a();
        if (!b9Var.f395369e.equals(imageViewA.getTag())) {
            imageViewA.setTag(b9Var.f395369e);
            if (oj.C()) {
                wt0.d0.f417016a.b(cVar2.a(), b9Var.f395370f, wt0.a.h(), AppBrandMenuHeader.G);
            } else {
                wt0.d0.f417016a.b(cVar2.a(), b9Var.f395369e, wt0.a.h(), AppBrandMenuHeader.G);
            }
        }
        if (i16 != d9Var.f397232g.f394541d.size() - 1) {
            cVar2.b().setVisibility(8);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(d9Var.f397232g.f394542e) || com.tencent.mm.sdk.platformtools.x8.K0(d9Var.f397232g.f394543f)) {
            cVar2.b().setVisibility(8);
            return;
        }
        cVar2.b().setVisibility(0);
        cVar2.b().setText(d9Var.f397232g.f394542e);
        cVar2.b().setOnClickListener(new d0(this));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        AppBrandMenuHeader appBrandMenuHeader = this.f81498f;
        return new v0(appBrandMenuHeader, LayoutInflater.from(appBrandMenuHeader.f81294e.getContext()).inflate(R.layout.dy7, viewGroup, false));
    }
}
