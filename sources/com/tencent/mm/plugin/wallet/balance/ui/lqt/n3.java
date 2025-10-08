package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import android.widget.Button;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class n3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Button f168265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168266e;

    public n3(WalletLqtPlanAddUI walletLqtPlanAddUI, Button button) {
        this.f168266e = walletLqtPlanAddUI;
        this.f168265d = button;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$27", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f168266e.f167964n.setText(this.f168265d.getText().toString().substring(1));
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$27", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
