package com.tencent.kinda.framework.sns_cross;

import android.os.Bundle;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.wallet.PayInfo;

/* loaded from: classes10.dex */
class NewAASceneServiceImpl extends BaseSnsSceneService {
    @Override // com.tencent.kinda.framework.sns_cross.BaseSnsSceneService, com.tencent.kinda.framework.sns_cross.ISnsSceneService
    public ITransmitKvData generateSnsUseCaseData() {
        Bundle bundle;
        ITransmitKvData iTransmitKvDataGenerateSnsUseCaseData = super.generateSnsUseCaseData();
        String receiverText = SnsTextUtil.getReceiverText(this.mBean.getContext(), this.mBean.getReceiverName(), this.mBean.getTrueName());
        iTransmitKvDataGenerateSnsUseCaseData.putString("prepay_page_payee", receiverText);
        iTransmitKvDataGenerateSnsUseCaseData.putString("cashier_desc", this.mBean.getContext().getString(R.string.kwo, receiverText));
        PayInfo payInfo = this.mBean.getPayInfo();
        if (payInfo != null && (bundle = payInfo.f181662u) != null) {
            iTransmitKvDataGenerateSnsUseCaseData.putInt("chat_type", bundle.getInt("chat_type"));
            iTransmitKvDataGenerateSnsUseCaseData.putInt("send_type", payInfo.f181662u.getInt("send_type"));
        }
        return iTransmitKvDataGenerateSnsUseCaseData;
    }
}
