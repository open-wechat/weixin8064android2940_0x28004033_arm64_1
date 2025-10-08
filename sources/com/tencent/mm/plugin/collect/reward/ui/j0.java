package com.tencent.mm.plugin.collect.reward.ui;

import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.y7;

/* loaded from: classes8.dex */
public class j0 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QrRewardSelectMoneyUI f90893a;

    public j0(QrRewardSelectMoneyUI qrRewardSelectMoneyUI, long j16) {
        this.f90893a = qrRewardSelectMoneyUI;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (z16) {
            boolean z17 = x8.f182599a;
            System.currentTimeMillis();
            ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
            com.tencent.mm.modelavatar.g.f(str, 3);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            b1.aa().j(str);
        } else {
            m2.s("MicroMsg.QrRewardSelectMoneyUI", "getContact failed", null);
        }
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        QrRewardSelectMoneyUI qrRewardSelectMoneyUI = this.f90893a;
        ((com.tencent.mm.feature.avatar.w) zVar).ma(qrRewardSelectMoneyUI.f90834f, str, 0.03f);
        qrRewardSelectMoneyUI.M6(str);
    }
}
