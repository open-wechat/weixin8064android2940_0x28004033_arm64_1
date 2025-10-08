package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.Button;

/* loaded from: classes10.dex */
public final class rd extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138754d;

    /* renamed from: e */
    public final /* synthetic */ xc3.m f138755e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI, xc3.m mVar) {
        super(false);
        this.f138754d = luckyMoneyNewReceiveUI;
        this.f138755e = mVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        i13.j.f266223a.a(4);
        d73.g gVar = (d73.g) ((mq4.r) bv4.n0.c(mq4.r.class));
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138754d;
        gVar.ma(luckyMoneyNewReceiveUI, 10, 3);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[5];
        objArr[0] = 5;
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var = luckyMoneyNewReceiveUI.f137635x1;
        int i16 = y5Var != null ? y5Var.f137018y : 0;
        objArr[1] = Integer.valueOf(i16 != 0 ? i16 != 1 ? 0 : 1 : 2);
        objArr[2] = Integer.valueOf(luckyMoneyNewReceiveUI.O6());
        objArr[3] = 0;
        objArr[4] = 2;
        g0Var.c(11701, objArr);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", "open btn click! mLiveId[%s]", luckyMoneyNewReceiveUI.f137620q1);
        xc3.m mVar = this.f138755e;
        mVar.onClick(v16);
        if (mVar.f422354i) {
            yo3.l.INSTANCE.Oa(540999719, mVar.f422352g, true);
        }
        Button button = luckyMoneyNewReceiveUI.f137616p;
        if (button != null) {
            button.setClickable(false);
        }
        luckyMoneyNewReceiveUI.T6(yc2.l4.f434088h, true);
        luckyMoneyNewReceiveUI.M6("");
    }
}
