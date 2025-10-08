package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class y1 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147439a;

    public y1(MobileRemittanceUI mobileRemittanceUI) {
        this.f147439a = mobileRemittanceUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) throws Exception {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "click verify real name", null);
        int i16 = MobileRemittanceUI.f147303l1;
        MobileRemittanceUI mobileRemittanceUI = this.f147439a;
        mobileRemittanceUI.R6(1);
        mobileRemittanceUI.N6(8);
    }
}
