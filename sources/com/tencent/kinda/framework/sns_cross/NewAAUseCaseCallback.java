package com.tencent.kinda.framework.sns_cross;

import android.content.Context;
import android.content.Intent;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.plugin.aa.ui.AARemittanceUI;
import com.tencent.mm.plugin.aa.ui.PaylistAAUI;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import oa.b;

/* loaded from: classes10.dex */
public class NewAAUseCaseCallback implements ISnsUseCaseCallback {
    private SnsServiceBean mBean;

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        Context context = this.mBean.getContext();
        if ("1".equals(iTransmitKvData.getString("closeLoading")) && (context instanceof PaylistAAUI)) {
            ((PaylistAAUI) context).hideLoading();
            return;
        }
        String string = iTransmitKvData.getString(b.TRANSACTION_ID);
        int i16 = iTransmitKvData.getInt("retcode") == 1 ? -1 : 0;
        if (context instanceof PaylistAAUI) {
            Intent intent = new Intent();
            intent.putExtra("key_trans_id", string);
            ((PaylistAAUI) context).e7(i16, intent);
        } else if (context instanceof AARemittanceUI) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_trans_id", string);
            ((AARemittanceUI) context).a7(i16, intent2);
        }
    }

    @Override // com.tencent.kinda.framework.sns_cross.ISnsUseCaseCallback
    public void setData(Context context, PayInfo payInfo) {
        this.mBean = new SnsServiceBean(context, payInfo);
    }
}
