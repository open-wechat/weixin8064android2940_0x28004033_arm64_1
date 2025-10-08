package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class v0 implements xf4.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148673a;

    public v0(RemittanceBaseUI remittanceBaseUI) {
        this.f148673a = remittanceBaseUI;
    }

    public boolean a(boolean z16, String str, String str2, String str3, String str4) {
        RemittanceBaseUI remittanceBaseUI = this.f148673a;
        remittanceBaseUI.M = z16;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            remittanceBaseUI.I = null;
        } else {
            remittanceBaseUI.I = str;
        }
        if (!remittanceBaseUI.M) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                remittanceBaseUI.f147812J = null;
            } else {
                remittanceBaseUI.f147812J = str2;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                remittanceBaseUI.K = null;
            } else {
                remittanceBaseUI.K = str3;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                remittanceBaseUI.L = null;
            } else {
                remittanceBaseUI.L = str4;
            }
        }
        int i16 = remittanceBaseUI.f147821o;
        if (i16 != 33 && i16 != 32) {
            if (!(remittanceBaseUI.f147822p == 0) || com.tencent.mm.sdk.platformtools.x8.K0(remittanceBaseUI.f147812J)) {
                remittanceBaseUI.F.setVisibility(8);
            } else {
                remittanceBaseUI.F.setVisibility(0);
                remittanceBaseUI.G.setText(remittanceBaseUI.f147812J + "  " + remittanceBaseUI.K);
                remittanceBaseUI.H.setText(remittanceBaseUI.L);
            }
        }
        RemittanceBaseUI.M6(remittanceBaseUI);
        return true;
    }
}
