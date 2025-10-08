package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class z1 implements com.tencent.mm.plugin.remittance.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f147444a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147445b;

    public z1(MobileRemittanceUI mobileRemittanceUI, int i16) {
        this.f147445b = mobileRemittanceUI;
        this.f147444a = i16;
    }

    @Override // com.tencent.mm.plugin.remittance.ui.z
    public void onCancel() {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "mVerifyNameTv onCancel()", null);
        MobileRemittanceUI mobileRemittanceUI = this.f147445b;
        mobileRemittanceUI.hideVKB();
        mobileRemittanceUI.showNormalStWcKb();
    }

    @Override // com.tencent.mm.plugin.remittance.ui.z
    public void onINputName(String str) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "mVerifyNameTv onINputName() name:%s", str);
        MobileRemittanceUI mobileRemittanceUI = this.f147445b;
        mobileRemittanceUI.hideVKB();
        int i16 = this.f147444a;
        int i17 = MobileRemittanceUI.f147303l1;
        mobileRemittanceUI.getClass();
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "do check name: %s", Integer.valueOf(i16));
        mobileRemittanceUI.doSceneProgress(new zk3.b(i16, mobileRemittanceUI.f147305e, mobileRemittanceUI.f147306f, str, mobileRemittanceUI.f147316r, i16 == 2 ? mobileRemittanceUI.V : ""), true);
    }
}
