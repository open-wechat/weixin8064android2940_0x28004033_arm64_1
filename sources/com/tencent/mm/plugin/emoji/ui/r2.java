package com.tencent.mm.plugin.emoji.ui;

/* loaded from: classes10.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r2 f92688d = new r2();

    public r2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.storage.l4 l4Var = com.tencent.mm.storage.l4.f183600d;
        l4Var.ga(false);
        l4Var.ma(false);
        l4Var.sa(false);
        com.tencent.mm.smiley.b0.f182735a.e(com.tencent.mm.smiley.y.f182926d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiPrivacy", "setPrivacyPolicyHasShown", null);
        nt0.w1.Q(nt0.w1.j() | 1048576);
        return oh5.f0.f319900a;
    }
}
