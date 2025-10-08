package com.tencent.mm.plugin.wallet_ecard.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.autogen.events.OpenECardFinishEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletECardFinishUI f171012d;

    public k(WalletECardFinishUI walletECardFinishUI) {
        this.f171012d = walletECardFinishUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_ecard/ui/WalletECardFinishUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.WalletECardFinishUI", "click finish", null);
        new OpenECardFinishEvent().e();
        WalletECardFinishUI walletECardFinishUI = this.f171012d;
        com.tencent.mm.wallet_core.h process = walletECardFinishUI.getProcess();
        if (process != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("key_process_result_code", -1);
            process.f(walletECardFinishUI.getContext(), bundle);
        } else {
            m2.s("MicroMsg.WalletECardFinishUI", "process is null", null);
            walletECardFinishUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_ecard/ui/WalletECardFinishUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
