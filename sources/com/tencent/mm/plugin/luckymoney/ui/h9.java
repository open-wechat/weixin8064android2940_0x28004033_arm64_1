package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class h9 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138349a;

    public h9(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138349a = luckyMoneyNewDetailUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String text) {
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138349a;
        kotlin.jvm.internal.o.g(text, "text");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[onSelectedNormalEmoji] emojiInfo:%s", text);
            luckyMoneyNewDetailUI.f137500j2 = 1;
            luckyMoneyNewDetailUI.R6(2, text);
            luckyMoneyNewDetailUI.c7(text);
            luckyMoneyNewDetailUI.U6();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyNewDetailUI", e16, "", new Object[0]);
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
