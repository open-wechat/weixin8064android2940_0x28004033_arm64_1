package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class u0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.e5 f138859d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyBusiReceiveUIV2 f138860e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV2, com.tencent.mm.plugin.luckymoney.model.e5 e5Var) {
        super(false);
        this.f138860e = luckyMoneyBusiReceiveUIV2;
        this.f138859d = e5Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "go luckymoney detail mCheckDetailLl", null);
        LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV2 = this.f138860e;
        Intent intent = luckyMoneyBusiReceiveUIV2.getIntent();
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(luckyMoneyBusiReceiveUIV2.getContext(), LuckyMoneyBeforeDetailUI.class);
        intent.putExtra("key_lucky_money_can_received", true);
        intent.putExtra("key_native_url", luckyMoneyBusiReceiveUIV2.f137345w);
        intent.putExtra("key_sendid", this.f138859d.f136588h);
        intent.putExtra("key_static_from_scene", luckyMoneyBusiReceiveUIV2.C);
        intent.putExtra("key_username", luckyMoneyBusiReceiveUIV2.f137346x);
        intent.putExtra("key_from_username", luckyMoneyBusiReceiveUIV2.getIntent().getStringExtra("key_from_username"));
        intent.putExtra("key_hb_kind", 2);
        intent.putExtra("key_msgid", luckyMoneyBusiReceiveUIV2.A);
        LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV22 = this.f138860e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyBusiReceiveUIV22, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2$3", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyBusiReceiveUIV22.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyBusiReceiveUIV22, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2$3", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyBusiReceiveUIV2.N6(-1, "");
    }
}
