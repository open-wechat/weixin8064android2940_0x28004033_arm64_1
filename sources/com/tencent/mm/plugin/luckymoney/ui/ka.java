package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes10.dex */
public final class ka extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.m0 f138480d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138481e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(com.tencent.mm.plugin.luckymoney.model.m0 m0Var, LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        super(false);
        this.f138480d = m0Var;
        this.f138481e = luckyMoneyNewPrepareUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        kotlin.jvm.internal.o.g(v16, "v");
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        com.tencent.mm.plugin.luckymoney.model.m0 m0Var = this.f138480d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "jump to action type: %s", Integer.valueOf(m0Var.f136788g));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138481e;
        g0Var.c(18890, 12, Integer.valueOf(luckyMoneyNewPrepareUI.e7()), luckyMoneyNewPrepareUI.N1, luckyMoneyNewPrepareUI.g7(), luckyMoneyNewPrepareUI.d7(), luckyMoneyNewPrepareUI.f7());
        switch (m0Var.f136788g) {
            case 1:
                com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyNewPrepareUI.getContext(), m0Var.f136789h, false);
                break;
            case 2:
                com.tencent.mm.wallet_core.ui.r1.c0(luckyMoneyNewPrepareUI.getContext(), m0Var.f136790i);
                break;
            case 3:
                com.tencent.mm.wallet_core.ui.r1.e0(m0Var.f136790i, m0Var.f136789h, 0, 1100, new ja(luckyMoneyNewPrepareUI));
                break;
            case 4:
                Intent intent = new Intent();
                intent.putExtra("finder_username", m0Var.f136790i);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.a1 a1Var = b32.a1.f11528a;
                AppCompatActivity context = luckyMoneyNewPrepareUI.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                a1Var.t(context, intent);
                break;
            case 5:
            case 6:
                String str2 = m0Var.f136790i;
                if (str2 != null) {
                    vj.c0 c0Var = new vj.c0(str2);
                    c0Var.f383223f = 21;
                    com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
                    f0Var = oh5.f0.f319900a;
                    if (p6Var != null) {
                        ((com.tencent.mm.feature.emoji.t3) p6Var).aa(luckyMoneyNewPrepareUI.getContext(), c0Var);
                        f0Var2 = f0Var;
                    } else {
                        f0Var2 = null;
                    }
                    if (f0Var2 == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewPrepareUI", "emoticon liteapp service not found", null);
                    }
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewPrepareUI", "emoticon liteapp pid is null", null);
                    break;
                }
                break;
        }
    }
}
