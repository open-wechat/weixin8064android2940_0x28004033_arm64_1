package com.tencent.kinda.framework.sns_cross;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import gl.d4;

/* loaded from: classes10.dex */
class QRCodeRewardServiceImpl extends BaseSnsSceneService {
    @Override // com.tencent.kinda.framework.sns_cross.BaseSnsSceneService, com.tencent.kinda.framework.sns_cross.ISnsSceneService
    public ITransmitKvData generateSnsUseCaseData() {
        ITransmitKvData iTransmitKvDataGenerateSnsUseCaseData = super.generateSnsUseCaseData();
        PayInfo payInfo = this.mBean.getPayInfo();
        iTransmitKvDataGenerateSnsUseCaseData.putString("rece_desc", "\u6536\u6b3e\u65b9");
        iTransmitKvDataGenerateSnsUseCaseData.putString("rece_name", this.mBean.getPayInfo().f181662u.getString("extinfo_key_28"));
        iTransmitKvDataGenerateSnsUseCaseData.putString(d4.COL_USERNAME, this.mBean.getReceiverName());
        iTransmitKvDataGenerateSnsUseCaseData.putString("rece_img_url", this.mBean.getPayInfo().f181662u.getString("extinfo_key_27"));
        iTransmitKvDataGenerateSnsUseCaseData.putString("cashier_desc", this.mBean.getContext().getString(R.string.hox));
        iTransmitKvDataGenerateSnsUseCaseData.putString("rece_remark", this.mBean.getPayInfo().f181662u.getString("extinfo_key_3"));
        iTransmitKvDataGenerateSnsUseCaseData.putString("payee_remark", this.mBean.getPayInfo().f181662u.getString("extinfo_key_7"));
        iTransmitKvDataGenerateSnsUseCaseData.putInt("chat_type", payInfo.f181662u.getInt("chat_type"));
        iTransmitKvDataGenerateSnsUseCaseData.putInt("send_type", payInfo.f181662u.getInt("send_type"));
        return iTransmitKvDataGenerateSnsUseCaseData;
    }
}
