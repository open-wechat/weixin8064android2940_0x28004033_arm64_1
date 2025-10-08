package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class zd extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.s5 f139098d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f139099e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd(com.tencent.mm.plugin.luckymoney.model.s5 s5Var, LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        super(false);
        this.f139098d = s5Var;
        this.f139099e = luckyMoneyNewReceiveUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        Intent intent = new Intent();
        com.tencent.mm.plugin.luckymoney.model.s5 s5Var = this.f139098d;
        RealnameGuideHelper realnameGuideHelper = s5Var.f136888p;
        if (realnameGuideHelper != null) {
            intent.putExtra("key_realname_guide_helper", realnameGuideHelper);
        }
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f139099e;
        intent.setClass(luckyMoneyNewReceiveUI.getContext(), LuckyMoneyBeforeDetailUI.class);
        intent.putExtra("key_swipe", luckyMoneyNewReceiveUI.f137628u1);
        intent.putExtra("key_lucky_money_can_received", true);
        intent.putExtra("key_native_url", s5Var.f136885m);
        intent.putExtra("key_sendid", s5Var.f136884i);
        intent.putExtra("key_username", luckyMoneyNewReceiveUI.getIntent().getStringExtra("key_username"));
        intent.putExtra("key_from_username", luckyMoneyNewReceiveUI.getIntent().getStringExtra("key_from_username"));
        intent.putExtra("scene_id", luckyMoneyNewReceiveUI.f137612l1);
        intent.putExtra("key_emoji_switch", s5Var.f136890r);
        intent.putExtra("key_detail_emoji_md5", s5Var.f136891s);
        intent.putExtra("key_detail_emoji_type", s5Var.f136892t);
        intent.putExtra("key_msgid", luckyMoneyNewReceiveUI.X);
        luckyMoneyNewReceiveUI.R6(intent);
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI2 = this.f139099e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyNewReceiveUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$openLuckyDetail$1", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyNewReceiveUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyNewReceiveUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$openLuckyDetail$1", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyNewReceiveUI.finish();
    }
}
