package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBankcardIdUI f170200d;

    public d1(WalletBankcardIdUI walletBankcardIdUI) {
        this.f170200d = walletBankcardIdUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletBankcardIdUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11353, 1, 0);
        WalletBankcardIdUI walletBankcardIdUI = this.f170200d;
        if (walletBankcardIdUI.getProcess() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Micromsg.WalletInputCardIDUI", "WalletBankcardIdUI doNext, process is null", null);
        } else {
            String string = walletBankcardIdUI.getProcess().f200444c.getString("kreq_token");
            int i16 = walletBankcardIdUI.getInput().getInt("entry_scene", -1);
            int i17 = walletBankcardIdUI.getInput().getInt("real_name_verify_mode") == 4 ? 1 : 0;
            if (walletBankcardIdUI.f169833i != null) {
                jf4.z zVar = new jf4.z(walletBankcardIdUI.getPayReqKey(), null, (PayInfo) walletBankcardIdUI.getInput().getParcelable("key_pay_info"), string, walletBankcardIdUI.f169836o, i16, i17);
                zVar.f279765g = walletBankcardIdUI.f169833i.field_bankcardType;
                walletBankcardIdUI.getInput().putParcelable("key_history_bankcard", walletBankcardIdUI.f169833i);
                walletBankcardIdUI.doSceneProgress(zVar);
            } else if (walletBankcardIdUI.L6()) {
                walletBankcardIdUI.doSceneProgress(new jf4.z(walletBankcardIdUI.getPayReqKey(), walletBankcardIdUI.f169830f.getText(), (PayInfo) walletBankcardIdUI.getInput().getParcelable("key_pay_info"), string, walletBankcardIdUI.f169836o, i16, i17));
            } else {
                tw4.e1.i(walletBankcardIdUI, R.string.krm, R.string.yv);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletBankcardIdUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
