package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class qa implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138718d;

    public qa(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138718d = luckyMoneyNewPrepareUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 menu) {
        int i16;
        kotlin.jvm.internal.o.g(menu, "menu");
        i13.k.f266230a.a(11);
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138718d;
        menu.f(1, luckyMoneyNewPrepareUI.getString(R.string.glr));
        menu.f(2, luckyMoneyNewPrepareUI.getString(R.string.gls));
        boolean z16 = false;
        ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_exclusive_lucky_money, 0);
        int intExtra = luckyMoneyNewPrepareUI.getIntent().getIntExtra("key_chatroom_num", 0);
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "%s: isOpenImIncludeAssociateRoom:%s", luckyMoneyNewPrepareUI.getIntent().getStringExtra("key_username"), Boolean.valueOf(nt0.b2.P(luckyMoneyNewPrepareUI.getIntent().getStringExtra("key_username"))));
        com.tencent.mm.plugin.luckymoney.model.x0 x0Var = luckyMoneyNewPrepareUI.f137580p0;
        if (x0Var != null && x0Var.f136971v) {
            z16 = true;
        }
        if (!z16 || luckyMoneyNewPrepareUI.f137584q1 != 1 || nt0.b2.P(luckyMoneyNewPrepareUI.getIntent().getStringExtra("key_username")) || (i16 = luckyMoneyNewPrepareUI.Z) == 2 || i16 == 3 || intExtra <= 1) {
            return;
        }
        menu.f(3, luckyMoneyNewPrepareUI.getString(R.string.glp));
    }
}
