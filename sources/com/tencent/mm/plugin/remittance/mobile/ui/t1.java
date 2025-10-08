package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class t1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ MobileRemittanceUI f147412d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(MobileRemittanceUI mobileRemittanceUI) {
        super(false);
        this.f147412d = mobileRemittanceUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        MobileRemittanceUI mobileRemittanceUI = this.f147412d;
        mobileRemittanceUI.showCircleStWcKb();
        String string = mobileRemittanceUI.getString(R.string.hyc);
        String string2 = mobileRemittanceUI.getString(R.string.hyh);
        MobileRemittanceUI mobileRemittanceUI2 = this.f147412d;
        xf4.l.b(mobileRemittanceUI2, string, mobileRemittanceUI2.R, string2, true, 20, new q1(this), new s1(this));
        mobileRemittanceUI.N6(6);
    }
}
