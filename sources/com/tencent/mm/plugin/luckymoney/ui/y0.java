package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class y0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyBusiReceiveUIV2 f139045d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV2) {
        super(false);
        this.f139045d = luckyMoneyBusiReceiveUIV2;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "go luckymoney detail - receive", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 11, 0, 0, 0, 4);
        LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV2 = this.f139045d;
        Intent intent = luckyMoneyBusiReceiveUIV2.getIntent();
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(luckyMoneyBusiReceiveUIV2.getContext(), LuckyMoneyBeforeDetailUI.class);
        intent.putExtra("key_native_url", luckyMoneyBusiReceiveUIV2.f137345w);
        intent.putExtra("key_sendid", luckyMoneyBusiReceiveUIV2.D.f136631i);
        intent.putExtra("key_static_from_scene", luckyMoneyBusiReceiveUIV2.C);
        intent.putExtra("key_lucky_money_can_received", true);
        intent.putExtra("key_username", luckyMoneyBusiReceiveUIV2.f137346x);
        intent.putExtra("key_from_username", luckyMoneyBusiReceiveUIV2.getIntent().getStringExtra("key_from_username"));
        intent.putExtra("key_msgid", luckyMoneyBusiReceiveUIV2.A);
        intent.putExtra("key_hb_kind", 2);
        LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV22 = this.f139045d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyBusiReceiveUIV22, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2$7", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyBusiReceiveUIV22.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyBusiReceiveUIV22, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2$7", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyBusiReceiveUIV2.N6(-1, "");
    }
}
