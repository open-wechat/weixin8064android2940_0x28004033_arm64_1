package com.tencent.kinda.framework.sns_cross;

import android.content.Context;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.autogen.events.BusiF2fPaySuccEvent;
import com.tencent.mm.autogen.events.F2fPayCheckEvent;
import com.tencent.mm.plugin.remittance.ui.RemittanceF2fDynamicCodeUI;
import com.tencent.mm.plugin.remittance.ui.RemittanceUI;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import dl.g1;
import dl.i9;
import oa.b;

/* loaded from: classes10.dex */
public class TransferNormalUseCaseCallback implements ISnsUseCaseCallback {
    private SnsServiceBean mBean;

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        Context context = this.mBean.getContext();
        if ("1".equals(iTransmitKvData.getString("closeLoading")) && (context instanceof WalletBaseUI)) {
            if (context instanceof RemittanceF2fDynamicCodeUI) {
                ((RemittanceF2fDynamicCodeUI) context).hideProgress();
                return;
            } else {
                ((WalletBaseUI) context).hideLoading();
                return;
            }
        }
        if (iTransmitKvData.getBool("clear_input_amount") && (context instanceof RemittanceUI)) {
            ((RemittanceUI) context).f148142r.d();
        }
        String string = iTransmitKvData.getString(b.TRANSACTION_ID);
        int payScene = this.mBean.getPayScene();
        int i16 = iTransmitKvData.getInt("retcode");
        long j16 = iTransmitKvData.getLong("total_fee");
        int i17 = iTransmitKvData.getInt("action");
        F2fPayCheckEvent f2fPayCheckEvent = new F2fPayCheckEvent();
        String string2 = iTransmitKvData.getString("req_key");
        i9 i9Var = f2fPayCheckEvent.f51572g;
        i9Var.f213133a = string2;
        if (payScene == 31 || payScene == 82 || payScene == 32 || payScene == 33 || payScene == 65) {
            i9Var.getClass();
        }
        if (payScene != 31 && payScene != 82) {
            i9Var.f213136d = i16;
        } else if (i16 == 1 && i17 == 1) {
            i9Var.f213136d = 1;
        } else if (i16 == 1 && i17 == 2) {
            i9Var.f213136d = 2;
        }
        i9Var.f213134b = string;
        i9Var.f213135c = true;
        i9Var.f213137e = context.hashCode();
        f2fPayCheckEvent.e();
        if (payScene == 31) {
            return;
        }
        BusiF2fPaySuccEvent busiF2fPaySuccEvent = new BusiF2fPaySuccEvent();
        String string3 = iTransmitKvData.getString("req_key");
        g1 g1Var = busiF2fPaySuccEvent.f51362g;
        g1Var.f212885a = string3;
        g1Var.f212886b = string;
        g1Var.f212888d = i16;
        g1Var.f212889e = j16 / 100.0d;
        g1Var.f212887c = true;
        g1Var.f212890f = iTransmitKvData.getInt("pay_fail_reason");
        g1Var.f212893i = this.mBean.getAppId();
        g1Var.f212891g = iTransmitKvData.getInt("pay_succ_action");
        g1Var.f212892h = this.mBean.getChannel();
        busiF2fPaySuccEvent.e();
    }

    @Override // com.tencent.kinda.framework.sns_cross.ISnsUseCaseCallback
    public void setData(Context context, PayInfo payInfo) {
        this.mBean = new SnsServiceBean(context, payInfo);
    }
}
