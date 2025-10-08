package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;

/* loaded from: classes10.dex */
public class i0 implements nt0.y7 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.r0 f148440a;

    /* renamed from: b */
    public final /* synthetic */ Intent f148441b;

    /* renamed from: c */
    public final /* synthetic */ RemittanceAdapterUI f148442c;

    public i0(RemittanceAdapterUI remittanceAdapterUI, long j16, com.tencent.mm.plugin.remittance.model.r0 r0Var, Intent intent) {
        this.f148442c = remittanceAdapterUI;
        this.f148440a = r0Var;
        this.f148441b = intent;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (z16) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            System.currentTimeMillis();
            ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
            com.tencent.mm.modelavatar.g.f(str, 3);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.aa().j(str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceAdapterUI", "getContact failed", null);
        }
        RemittanceAdapterUI remittanceAdapterUI = this.f148442c;
        remittanceAdapterUI.N6(remittanceAdapterUI.f147799f, this.f148440a.f147682h, this.f148441b);
    }
}
