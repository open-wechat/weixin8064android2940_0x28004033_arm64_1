package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class m3 implements yd3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148510a;

    public m3(RemittanceDetailUI remittanceDetailUI) {
        this.f148510a = remittanceDetailUI;
    }

    @Override // yd3.a
    public void onClick(View view) {
        RemittanceDetailUI remittanceDetailUI = this.f148510a;
        String string = remittanceDetailUI.getString(R.string.hzl, remittanceDetailUI.X6(remittanceDetailUI.f148058t1, false));
        RemittanceDetailUI remittanceDetailUI2 = this.f148510a;
        tw4.e1.z(remittanceDetailUI, string, remittanceDetailUI2.getString(R.string.f46511xy), remittanceDetailUI2.getString(R.string.hzq), remittanceDetailUI2.getString(R.string.f46319sg), new k3(this), new l3(this));
    }
}
