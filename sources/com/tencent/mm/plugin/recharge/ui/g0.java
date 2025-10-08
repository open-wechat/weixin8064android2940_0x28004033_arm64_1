package com.tencent.mm.plugin.recharge.ui;

import java.util.List;
import rg0.j1;

/* loaded from: classes13.dex */
public class g0 implements tw4.z0 {

    /* renamed from: a */
    public final /* synthetic */ List f145965a;

    /* renamed from: b */
    public final /* synthetic */ String f145966b;

    /* renamed from: c */
    public final /* synthetic */ PhoneRechargeUI f145967c;

    public g0(PhoneRechargeUI phoneRechargeUI, List list, String str) {
        this.f145967c = phoneRechargeUI;
        this.f145965a = list;
        this.f145966b = str;
    }

    @Override // tw4.z0
    public void a(int i16) {
        PhoneRechargeUI phoneRechargeUI = this.f145967c;
        phoneRechargeUI.K.b(new ih3.a((String) this.f145965a.get(i16), this.f145966b, 1));
        j1.d().g(new ih3.g(phoneRechargeUI.f145888h.getText(), 0));
    }
}
