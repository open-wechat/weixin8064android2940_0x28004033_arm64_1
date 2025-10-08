package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.y30;

/* loaded from: classes10.dex */
public class v0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ MobileRemitWelcomeUI f147422d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(MobileRemitWelcomeUI mobileRemitWelcomeUI) {
        super(false);
        this.f147422d = mobileRemitWelcomeUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.mobileRemit.MobileRemitWelcomeUI", "goto MobileRemitNumberInputUI", null);
        int i16 = MobileRemitWelcomeUI.f147302e;
        MobileRemitWelcomeUI mobileRemitWelcomeUI = this.f147422d;
        byte[] byteArrayExtra = mobileRemitWelcomeUI.getIntent().getByteArrayExtra("key_compliance_item ");
        y30 y30Var = new y30();
        try {
            y30Var.parseFrom(byteArrayExtra);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24835, 1, 1);
            com.tencent.mm.wallet_core.ui.r1.B0(mobileRemitWelcomeUI.getContext(), y30Var.f414867e, y30Var.f414866d, y30Var.f414868f, new w0(mobileRemitWelcomeUI));
        } catch (Exception e16) {
            m2.j("MicroMsg.mobileRemit.MobileRemitWelcomeUI", "pars error :%s", e16.toString());
            tw4.e1.x(mobileRemitWelcomeUI.getContext(), mobileRemitWelcomeUI.getContext().getString(R.string.l0g), "", mobileRemitWelcomeUI.getContext().getString(R.string.ke6), new x0(mobileRemitWelcomeUI));
        }
    }
}
