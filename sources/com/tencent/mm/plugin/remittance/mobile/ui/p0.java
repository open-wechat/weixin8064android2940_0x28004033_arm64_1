package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class p0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ MobileRemitResultUI f147395d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(MobileRemitResultUI mobileRemitResultUI) {
        super(false);
        this.f147395d = mobileRemitResultUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.mobileRemit.MobileRemitResultUI", "mFinishBt click", null);
        this.f147395d.L6();
    }
}
