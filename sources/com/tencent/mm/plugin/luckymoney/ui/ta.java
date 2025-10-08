package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public final class ta extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138833d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        super(false);
        this.f138833d = luckyMoneyNewPrepareUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(v16, "v");
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138833d;
        luckyMoneyNewPrepareUI.hideTenpayKB();
        luckyMoneyNewPrepareUI.hideVKB();
        WcPayKeyboard wcPayKeyboard = luckyMoneyNewPrepareUI.U1;
        if (wcPayKeyboard != null) {
            wcPayKeyboard.i();
        }
        AppCompatActivity context = luckyMoneyNewPrepareUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((g23.c0) d05.z.f207384a.a(context).a(g23.c0.class)).C3();
        Intent intent = new Intent(luckyMoneyNewPrepareUI.getContext(), (Class<?>) LuckyMoneyExclusiveSelectContactUI.class);
        intent.putExtra("chatroomName", luckyMoneyNewPrepareUI.f137603y1);
        luckyMoneyNewPrepareUI.startActivityForResult(intent, LuckyMoneyNewPrepareUI.f137555y2);
    }
}
