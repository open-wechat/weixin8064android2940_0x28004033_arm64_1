package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes10.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f92682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f92683e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(MMSwitchBtn mMSwitchBtn, MMSwitchBtn mMSwitchBtn2) {
        super(0);
        this.f92682d = mMSwitchBtn;
        this.f92683e = mMSwitchBtn2;
    }

    @Override // di5.a
    public Object invoke() {
        this.f92682d.setCheck(true);
        this.f92683e.setCheck(true);
        com.tencent.mm.storage.l4 l4Var = com.tencent.mm.storage.l4.f183600d;
        l4Var.ga(true);
        l4Var.ma(true);
        l4Var.sa(true);
        com.tencent.mm.smiley.b0.f182735a.d(true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiPrivacy", "setPrivacyPolicyHasShown", null);
        nt0.w1.Q(nt0.w1.j() | 1048576);
        return oh5.f0.f319900a;
    }
}
