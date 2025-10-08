package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.HashMap;
import wq4.g35;

/* loaded from: classes10.dex */
public class p2 implements UseCaseCallback {

    /* renamed from: a */
    public final /* synthetic */ g35 f167678a;

    /* renamed from: b */
    public final /* synthetic */ Bankcard f167679b;

    /* renamed from: c */
    public final /* synthetic */ v2 f167680c;

    public p2(v2 v2Var, g35 g35Var, Bankcard bankcard) {
        this.f167680c = v2Var;
        this.f167678a = g35Var;
        this.f167679b = bankcard;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        if (iTransmitKvData == null || !iTransmitKvData.getString("result").equals("ok")) {
            return;
        }
        boolean bool = iTransmitKvData.getBool("use_joint_channel");
        String string = iTransmitKvData.getString(oa.b.TRANSACTION_ID);
        v2 v2Var = this.f167680c;
        v2Var.f167705d = string;
        String str = (String) ((HashMap) v2Var.f167714m).get(this.f167678a.f399594f);
        if (!x8.K0(str)) {
            v2Var.f167704c = str;
        }
        WalletBaseUI walletBaseUI = v2Var.f167703b;
        if (walletBaseUI instanceof WalletLqtSaveFetchUI) {
            ((WalletLqtSaveFetchUI) walletBaseUI).f168043r1 = true;
            ((WalletLqtSaveFetchUI) walletBaseUI).a7();
        }
        v2Var.b(this.f167679b.field_bindSerial, bool ? 1 : 0);
    }
}
