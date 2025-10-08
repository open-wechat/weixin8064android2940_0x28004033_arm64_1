package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ic6;

/* loaded from: classes10.dex */
public class s0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ ic6 f147407d;

    /* renamed from: e */
    public final /* synthetic */ MobileRemitResultUI f147408e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(MobileRemitResultUI mobileRemitResultUI, ic6 ic6Var) {
        super(false);
        this.f147408e = mobileRemitResultUI;
        this.f147407d = ic6Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.mobileRemit.MobileRemitResultUI", "notice click!", null);
        com.tencent.mm.wallet_core.model.f0.c(this.f147408e.getContext(), this.f147407d.f401490h, null, new r0(this));
    }
}
