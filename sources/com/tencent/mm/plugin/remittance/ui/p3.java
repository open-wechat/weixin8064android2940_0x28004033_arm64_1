package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class p3 implements yd3.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.g1 f148573a;

    /* renamed from: b */
    public final /* synthetic */ RemittanceDetailUI f148574b;

    public p3(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.plugin.remittance.model.g1 g1Var) {
        this.f148574b = remittanceDetailUI;
        this.f148573a = g1Var;
    }

    @Override // yd3.a
    public void onClick(View view) {
        new c0(this.f148574b).a(this.f148573a.f147535y, new o3(this));
    }
}
