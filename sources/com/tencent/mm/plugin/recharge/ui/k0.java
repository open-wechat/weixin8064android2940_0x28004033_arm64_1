package com.tencent.mm.plugin.recharge.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class k0 implements p {

    /* renamed from: a */
    public final /* synthetic */ PhoneRechargeUI f145983a;

    public k0(PhoneRechargeUI phoneRechargeUI) {
        this.f145983a = phoneRechargeUI;
    }

    @Override // com.tencent.mm.plugin.recharge.ui.p
    public void a(me4.b1 b1Var) {
        String str = b1Var.f304497r;
        String str2 = b1Var.f304498s;
        String str3 = b1Var.f304487e;
        String str4 = b1Var.f304488f;
        PhoneRechargeUI phoneRechargeUI = this.f145983a;
        if (PhoneRechargeUI.M6(phoneRechargeUI, str, str2, str3, str4)) {
            return;
        }
        if (!x8.K0(b1Var.f304490h)) {
            PhoneRechargeUI.O6(phoneRechargeUI, PhoneRechargeUI.N6(phoneRechargeUI, b1Var.f304490h), b1Var.f304487e, b1Var.f304488f);
        } else if (PhoneRechargeUI.K6(phoneRechargeUI, b1Var)) {
            PhoneRechargeUI.L6(phoneRechargeUI, b1Var);
        } else {
            m2.s("MicroMsg.PhoneRechargeUI", "error dataFlow click", null);
        }
    }
}
