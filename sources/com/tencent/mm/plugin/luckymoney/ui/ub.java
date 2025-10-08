package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvSendWithEmoticonClickStruct;

/* loaded from: classes10.dex */
public final class ub extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f138879e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI, com.tencent.mm.modelbase.n1 n1Var) {
        super(false);
        this.f138878d = luckyMoneyNewPrepareUI;
        this.f138879e = n1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        i13.k.f266230a.a(7);
        RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138878d;
        luckyMoneyNewPrepareUI.F1 = redEnvSendWithEmoticonClickStruct;
        RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct2 = luckyMoneyNewPrepareUI.F1;
        if (redEnvSendWithEmoticonClickStruct2 != null) {
            redEnvSendWithEmoticonClickStruct2.f57017d = 2L;
        }
        if (redEnvSendWithEmoticonClickStruct2 != null) {
            redEnvSendWithEmoticonClickStruct2.k();
        }
        boolean zC0 = com.tencent.mm.sdk.platformtools.x8.C0(v16.getTag(), "delete");
        com.tencent.mm.modelbase.n1 n1Var = this.f138879e;
        if (!zC0) {
            if (!(((com.tencent.mm.plugin.luckymoney.model.k5) n1Var).B == 1)) {
                luckyMoneyNewPrepareUI.J1 = 2;
                LuckyMoneyNewPrepareUI.N6(luckyMoneyNewPrepareUI);
                return;
            }
        }
        y45.j0 j0Var = new y45.j0(luckyMoneyNewPrepareUI.getContext(), 1, false);
        j0Var.f198461i = new sb(zC0, n1Var, luckyMoneyNewPrepareUI);
        j0Var.f198469q = new tb(luckyMoneyNewPrepareUI);
        j0Var.u();
    }
}
