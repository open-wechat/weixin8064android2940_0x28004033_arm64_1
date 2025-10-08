package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.util.CommonCircleIndicator;

/* loaded from: classes3.dex */
public final class qx implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ tx f108028d;

    public qx(tx txVar) {
        this.f108028d = txVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.w6 w6Var = (zd2.w6) obj;
        if (w6Var != null) {
            int i16 = w6Var.f444303c;
            int i17 = w6Var.f444304d;
            tx txVar = this.f108028d;
            txVar.s1(w6Var.f444302b, i16, i17);
            int i18 = w6Var.f444301a;
            CommonCircleIndicator commonCircleIndicator = txVar.f108470p;
            commonCircleIndicator.a(i18);
            if (((zd2.w) txVar.P0(zd2.w.class)).B3()) {
                return;
            }
            commonCircleIndicator.setAlpha(1.0f);
        }
    }
}
