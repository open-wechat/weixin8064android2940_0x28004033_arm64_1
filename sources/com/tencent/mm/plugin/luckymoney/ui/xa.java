package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;

/* loaded from: classes10.dex */
public final class xa implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f139015a;

    public xa(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f139015a = luckyMoneyNewPrepareUI;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a
    public void a() throws Resources.NotFoundException {
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f139015a;
        h23.j.a(luckyMoneyNewPrepareUI, luckyMoneyNewPrepareUI.A1);
        b bVar = luckyMoneyNewPrepareUI.B1;
        if (bVar != null) {
            bVar.dismiss();
        }
    }
}
