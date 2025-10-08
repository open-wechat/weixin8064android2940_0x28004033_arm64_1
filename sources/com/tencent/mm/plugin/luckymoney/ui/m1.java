package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class m1 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138553a;

    public m1(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138553a = luckyMoneyDetailUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138553a;
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[onSelectedNormalEmoji] emojiInfo:%s", str);
            luckyMoneyDetailUI.f137378j2 = 1;
            luckyMoneyDetailUI.R6(2, str);
            luckyMoneyDetailUI.Z6(str);
            luckyMoneyDetailUI.S6();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyDetailUI", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
