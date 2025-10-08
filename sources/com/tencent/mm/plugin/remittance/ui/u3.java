package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class u3 implements yd3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.g1 f148665a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148666b;

    public u3(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.plugin.remittance.model.g1 g1Var) {
        this.f148666b = remittanceDetailUI;
        this.f148665a = g1Var;
    }

    @Override // yd3.a
    public void onClick(View view) {
        RemittanceDetailUI remittanceDetailUI = this.f148666b;
        String string = remittanceDetailUI.getString(R.string.hzl, remittanceDetailUI.X6(this.f148665a.f147523m, false));
        RemittanceDetailUI remittanceDetailUI2 = this.f148666b;
        tw4.e1.z(remittanceDetailUI, string, remittanceDetailUI2.getString(R.string.f46511xy), remittanceDetailUI2.getString(R.string.hzq), remittanceDetailUI2.getString(R.string.f46319sg), new s3(this), new t3(this));
    }
}
