package com.tencent.mm.plugin.luckymoney.ui;

import android.view.KeyEvent;

/* loaded from: classes7.dex */
public class oo implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyWishFooter f138651a;

    public oo(LuckyMoneyWishFooter luckyMoneyWishFooter) {
        this.f138651a = luckyMoneyWishFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        try {
            this.f138651a.f138026p.m(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsCommentFooter", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        LuckyMoneyWishFooter luckyMoneyWishFooter = this.f138651a;
        luckyMoneyWishFooter.f138026p.getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
        luckyMoneyWishFooter.f138026p.getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
