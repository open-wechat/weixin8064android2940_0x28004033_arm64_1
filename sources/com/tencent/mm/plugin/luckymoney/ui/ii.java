package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class ii extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f138409d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138410e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI, boolean z16) {
        super(false);
        this.f138410e = luckyMoneyNotHookReceiveUI;
        this.f138409d = z16;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        i13.j.f266223a.a(5);
        boolean z16 = this.f138409d;
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = this.f138410e;
        if (z16) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            int i16 = luckyMoneyNotHookReceiveUI.f137828x1.f137018y;
            g0Var.c(11701, 6, Integer.valueOf(i16 == 1 ? 1 : i16 == 0 ? 2 : 0), Integer.valueOf(luckyMoneyNotHookReceiveUI.O6()), 0, 1);
        }
        Intent intent = new Intent();
        intent.setClass(luckyMoneyNotHookReceiveUI.getContext(), LuckyMoneyBeforeDetailUI.class);
        intent.putExtra("key_swipe", luckyMoneyNotHookReceiveUI.f137821u1);
        intent.putExtra("key_native_url", luckyMoneyNotHookReceiveUI.f137828x1.f137007n);
        intent.putExtra("key_sendid", luckyMoneyNotHookReceiveUI.f137828x1.f137006m);
        intent.putExtra("key_lucky_money_can_received", true);
        intent.putExtra("key_username", luckyMoneyNotHookReceiveUI.getIntent().getStringExtra("key_username"));
        intent.putExtra("key_from_username", luckyMoneyNotHookReceiveUI.getIntent().getStringExtra("key_from_username"));
        intent.putExtra("scene_id", luckyMoneyNotHookReceiveUI.f137805l1);
        intent.putExtra("key_msgid", luckyMoneyNotHookReceiveUI.X);
        luckyMoneyNotHookReceiveUI.Q6(intent);
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI2 = this.f138410e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyNotHookReceiveUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI$10", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyNotHookReceiveUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyNotHookReceiveUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI$10", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyNotHookReceiveUI.finish();
        luckyMoneyNotHookReceiveUI.U6(yc2.l4.f434093p, true);
    }
}
