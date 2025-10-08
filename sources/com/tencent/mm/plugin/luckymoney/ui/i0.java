package com.tencent.mm.plugin.luckymoney.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyBusiReceiveUI f138389d;

    public i0(LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI) {
        this.f138389d = luckyMoneyBusiReceiveUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bundle bundle = new Bundle();
        bundle.putString("realname_verify_process_jump_activity", ".ui.LuckyMoneyBusiReceiveUI");
        bundle.putString("realname_verify_process_jump_plugin", "luckymoney");
        LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI = this.f138389d;
        RealnameGuideHelper realnameGuideHelper = luckyMoneyBusiReceiveUI.I;
        if (realnameGuideHelper != null) {
            boolean zB = realnameGuideHelper.b(luckyMoneyBusiReceiveUI, bundle, null, null, true);
            LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI2 = this.f138389d;
            if (zB) {
                luckyMoneyBusiReceiveUI2.I = null;
            } else {
                luckyMoneyBusiReceiveUI2.finish();
            }
        } else {
            luckyMoneyBusiReceiveUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
