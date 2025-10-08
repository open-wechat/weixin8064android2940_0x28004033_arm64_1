package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class h3 implements yd3.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.p1 f148430a;

    /* renamed from: b */
    public final /* synthetic */ RemittanceDetailUI f148431b;

    public h3(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.plugin.remittance.model.p1 p1Var) {
        this.f148431b = remittanceDetailUI;
        this.f148430a = p1Var;
    }

    @Override // yd3.a
    public void onClick(View view) {
        new c0(this.f148431b).a(this.f148430a.S(), new g3(this));
    }
}
