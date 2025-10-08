package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class q1 implements tw4.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f147400a;

    public q1(t1 t1Var) {
        this.f147400a = t1Var;
    }

    @Override // tw4.a1
    public boolean onFinish(CharSequence charSequence) {
        boolean zK0 = x8.K0(charSequence.toString());
        t1 t1Var = this.f147400a;
        if (zK0) {
            MobileRemittanceUI mobileRemittanceUI = t1Var.f147412d;
            mobileRemittanceUI.R = null;
            MobileRemittanceUI.M6(mobileRemittanceUI);
            return true;
        }
        t1Var.f147412d.R = charSequence.toString();
        MobileRemittanceUI.M6(t1Var.f147412d);
        return true;
    }
}
