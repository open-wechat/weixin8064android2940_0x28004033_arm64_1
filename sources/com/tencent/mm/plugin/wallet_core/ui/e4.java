package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tenpay.bankcard.TenpaySegmentEditText;
import java.util.ArrayList;
import nt0.kc;

/* loaded from: classes10.dex */
public class e4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f170215d;

    /* renamed from: e */
    public final /* synthetic */ WalletConfirmCardIDUI f170216e;

    public e4(WalletConfirmCardIDUI walletConfirmCardIDUI, String str) {
        this.f170216e = walletConfirmCardIDUI;
        this.f170215d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletConfirmCardIDUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletConfirmCardIDUI walletConfirmCardIDUI = this.f170216e;
        String str = walletConfirmCardIDUI.f169967f.get3DesEncrptData();
        if (str == null || !str.equals(this.f170215d)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11353, 0, 2);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11353, 0, 1);
        }
        walletConfirmCardIDUI.getClass();
        TenpaySegmentEditText.setSalt(Long.toString(kc.a() / 1000));
        int i16 = walletConfirmCardIDUI.getInput().getInt("entry_scene", -1);
        int i17 = walletConfirmCardIDUI.getInput().getInt("real_name_verify_mode") == 4 ? 1 : 0;
        String string = walletConfirmCardIDUI.getInput().getString("kreq_token");
        if (string == null || string.isEmpty()) {
            walletConfirmCardIDUI.doSceneProgress(new jf4.z(3, walletConfirmCardIDUI.getPayReqKey(), walletConfirmCardIDUI.f169967f.getEncryptDataWithHash(false), (PayInfo) walletConfirmCardIDUI.getInput().getParcelable("key_pay_info"), null, -1, i16, i17));
        } else {
            int i18 = walletConfirmCardIDUI.getInput().getInt("key_bind_scene");
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletConfirmCardIDUI", "doNext has token, bind_scene:" + i18, null);
            walletConfirmCardIDUI.doSceneProgress(new jf4.z(walletConfirmCardIDUI.getPayReqKey(), walletConfirmCardIDUI.f169967f.getEncryptDataWithHash(false), (PayInfo) walletConfirmCardIDUI.getInput().getParcelable("key_pay_info"), string, i18, i16, i17));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletConfirmCardIDUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
