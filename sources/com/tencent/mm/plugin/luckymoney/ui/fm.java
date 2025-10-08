package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_payu.pwd.ui.WalletPayUPwdConfirmUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class fm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f138282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gm f138283e;

    public fm(gm gmVar, LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, int i16) {
        this.f138283e = gmVar;
        this.f138282d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$HistoryEnvelopeEntranceVH$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22302, 3);
        gm gmVar = this.f138283e;
        Intent intent = new Intent(gmVar.f138333g.getContext(), (Class<?>) WalletPayUPwdConfirmUI.class);
        if (this.f138282d == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "click HistoryEnvelopeEntranceVH: %s", Integer.valueOf(gmVar.getLayoutPosition()));
        }
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = gmVar.f138333g;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(luckyMoneyPickEnvelopeUI, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$HistoryEnvelopeEntranceVH$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyPickEnvelopeUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(luckyMoneyPickEnvelopeUI, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$HistoryEnvelopeEntranceVH$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$HistoryEnvelopeEntranceVH$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
