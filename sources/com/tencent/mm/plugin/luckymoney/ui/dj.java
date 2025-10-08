package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class dj extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.s5 f138192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138193e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI, com.tencent.mm.plugin.luckymoney.model.s5 s5Var) {
        super(false);
        this.f138193e = luckyMoneyNotHookReceiveUI;
        this.f138192d = s5Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        Intent intent = new Intent();
        com.tencent.mm.plugin.luckymoney.model.s5 s5Var = this.f138192d;
        RealnameGuideHelper realnameGuideHelper = s5Var.f136888p;
        if (realnameGuideHelper != null) {
            intent.putExtra("key_realname_guide_helper", realnameGuideHelper);
        }
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = this.f138193e;
        intent.setClass(luckyMoneyNotHookReceiveUI.getContext(), LuckyMoneyBeforeDetailUI.class);
        intent.putExtra("key_swipe", luckyMoneyNotHookReceiveUI.f137821u1);
        intent.putExtra("key_lucky_money_can_received", true);
        intent.putExtra("key_native_url", s5Var.f136885m);
        intent.putExtra("key_sendid", s5Var.f136884i);
        intent.putExtra("key_username", luckyMoneyNotHookReceiveUI.getIntent().getStringExtra("key_username"));
        intent.putExtra("key_from_username", luckyMoneyNotHookReceiveUI.getIntent().getStringExtra("key_from_username"));
        intent.putExtra("scene_id", luckyMoneyNotHookReceiveUI.f137805l1);
        intent.putExtra("key_emoji_switch", s5Var.f136890r);
        intent.putExtra("key_detail_emoji_md5", s5Var.f136891s);
        intent.putExtra("key_detail_emoji_type", s5Var.f136892t);
        intent.putExtra("key_msgid", luckyMoneyNotHookReceiveUI.X);
        luckyMoneyNotHookReceiveUI.Q6(intent);
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI2 = this.f138193e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyNotHookReceiveUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI$27", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyNotHookReceiveUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyNotHookReceiveUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI$27", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyNotHookReceiveUI.finish();
    }
}
