package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class r0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.e5 f138733d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyBusiReceiveUI f138734e;

    public r0(LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI, com.tencent.mm.plugin.luckymoney.model.e5 e5Var) {
        this.f138734e = luckyMoneyBusiReceiveUI;
        this.f138733d = e5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI = this.f138734e;
        intent.setClass(luckyMoneyBusiReceiveUI.getContext(), LuckyMoneyBusiDetailUI.class);
        com.tencent.mm.plugin.luckymoney.model.e5 e5Var = this.f138733d;
        RealnameGuideHelper realnameGuideHelper = e5Var.f136598u;
        if (realnameGuideHelper != null) {
            intent.putExtra("key_realname_guide_helper", realnameGuideHelper);
        }
        intent.putExtra("key_native_url", luckyMoneyBusiReceiveUI.C);
        intent.putExtra("key_sendid", e5Var.f136588h);
        intent.putExtra("key_static_from_scene", luckyMoneyBusiReceiveUI.G);
        LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI2 = this.f138734e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(luckyMoneyBusiReceiveUI2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$9", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyBusiReceiveUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(luckyMoneyBusiReceiveUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$9", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyBusiReceiveUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
