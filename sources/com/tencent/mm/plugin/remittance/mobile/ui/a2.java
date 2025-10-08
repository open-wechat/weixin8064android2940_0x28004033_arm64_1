package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.u7;

/* loaded from: classes10.dex */
public class a2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147332d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(MobileRemittanceUI mobileRemittanceUI) {
        super(false);
        this.f147332d = mobileRemittanceUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        MobileRemittanceUI mobileRemittanceUI = this.f147332d;
        mobileRemittanceUI.Q = x8.F(mobileRemittanceUI.F.getText(), 0.0d);
        if (!mobileRemittanceUI.F.n()) {
            u7.makeText(mobileRemittanceUI.getContext(), R.string.kfm, 0).show();
        } else {
            if (mobileRemittanceUI.Q < 0.01d) {
                u7.makeText(mobileRemittanceUI.getContext(), R.string.hye, 0).show();
                return;
            }
            mobileRemittanceUI.hideWcKb();
            mobileRemittanceUI.O6(false, false);
            mobileRemittanceUI.N6(10);
        }
    }
}
