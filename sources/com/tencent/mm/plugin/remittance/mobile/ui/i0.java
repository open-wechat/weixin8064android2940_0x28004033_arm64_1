package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class i0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ MobileRemitNumberInputUI f147369d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(MobileRemitNumberInputUI mobileRemitNumberInputUI) {
        super(false);
        this.f147369d = mobileRemitNumberInputUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "notice click!", null);
        MobileRemitNumberInputUI mobileRemitNumberInputUI = this.f147369d;
        com.tencent.mm.wallet_core.model.f0.c(mobileRemitNumberInputUI.getContext(), mobileRemitNumberInputUI.f147278s.f396321m, null, new h0(this));
    }
}
