package com.tencent.mm.plugin.remittance.mobile.ui;

import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class d1 implements z95.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147352a;

    public d1(MobileRemittanceUI mobileRemittanceUI) {
        this.f147352a = mobileRemittanceUI;
    }

    @Override // z95.k0
    public void a(CharSequence charSequence) {
        MobileRemittanceUI mobileRemittanceUI = this.f147352a;
        int i16 = mobileRemittanceUI.f147311n;
        boolean z16 = x8.f182599a;
        if (i16 == 0) {
            m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "mAmountRemindBit == 0", null);
            mobileRemittanceUI.I.setVisibility(8);
            return;
        }
        long jLongValue = new Double(x8.F(charSequence.toString(), 0.0d)).longValue();
        int i17 = 0;
        int i18 = 0;
        while (jLongValue != 0) {
            int i19 = (int) (jLongValue % 10);
            jLongValue /= 10;
            i17++;
            i18 = i19;
        }
        if (i17 < mobileRemittanceUI.f147311n) {
            mobileRemittanceUI.I.setVisibility(8);
            return;
        }
        int iK = mobileRemittanceUI.F.k(charSequence, mobileRemittanceUI.f147319u, i18);
        if (iK == 0) {
            mobileRemittanceUI.I.setVisibility(8);
            return;
        }
        mobileRemittanceUI.I.setVisibility(0);
        mobileRemittanceUI.H.setText(com.tencent.mm.wallet_core.model.b2.a(i17));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mobileRemittanceUI.G.getLayoutParams();
        layoutParams.leftMargin = iK;
        mobileRemittanceUI.G.setLayoutParams(layoutParams);
    }
}
