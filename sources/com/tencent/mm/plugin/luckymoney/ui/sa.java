package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public final class sa extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138798d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        super(false);
        this.f138798d = luckyMoneyNewPrepareUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        i13.k.f266230a.a(10);
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138798d;
        luckyMoneyNewPrepareUI.hideTenpayKB();
        luckyMoneyNewPrepareUI.hideVKB();
        WcPayKeyboard wcPayKeyboard = luckyMoneyNewPrepareUI.U1;
        if (wcPayKeyboard != null) {
            wcPayKeyboard.i();
        }
        AppCompatActivity context = luckyMoneyNewPrepareUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((g23.c0) d05.z.f207384a.a(context).a(g23.c0.class)).C3();
        y45.j0 j0Var = new y45.j0(luckyMoneyNewPrepareUI.getContext(), false, 1);
        j0Var.f198461i = new qa(luckyMoneyNewPrepareUI);
        j0Var.f198469q = new ra(luckyMoneyNewPrepareUI);
        j0Var.u();
    }
}
