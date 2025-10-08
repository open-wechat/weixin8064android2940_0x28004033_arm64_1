package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.view.View;
import com.tencent.kinda.gen.ITransmitKvData;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class f5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLqtSaveFetchFinishUI f168155d;

    public f5(WalletLqtSaveFetchFinishUI walletLqtSaveFetchFinishUI) {
        this.f168155d = walletLqtSaveFetchFinishUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletLqtSaveFetchFinishUI walletLqtSaveFetchFinishUI = this.f168155d;
        if (walletLqtSaveFetchFinishUI.f168027t != 8) {
            walletLqtSaveFetchFinishUI.finish();
        } else if (walletLqtSaveFetchFinishUI.getIntent().getIntExtra("is_from_kinda_balance", 0) != 0) {
            walletLqtSaveFetchFinishUI.setResult(-1);
            walletLqtSaveFetchFinishUI.finish();
        } else {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            oq4.l.j(walletLqtSaveFetchFinishUI.getContext(), "mall", ".ui.MallWalletUI", intent, null);
        }
        if (walletLqtSaveFetchFinishUI.f168027t == 14) {
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putString("notifyType", "refreshByLQT");
            ((mq4.p) bv4.n0.c(mq4.p.class)).notifyAllUseCase(iTransmitKvDataCreate);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
