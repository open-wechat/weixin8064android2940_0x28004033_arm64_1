package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class l1 implements nt0.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148479a;

    public l1(RemittanceBaseUI remittanceBaseUI, long j16) {
        this.f148479a = remittanceBaseUI;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (z16) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            System.currentTimeMillis();
            ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
            com.tencent.mm.modelavatar.g.f(str, 3);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceBaseUI", "getContact failed", null);
        }
        int i16 = RemittanceBaseUI.C1;
        this.f148479a.a7();
    }
}
