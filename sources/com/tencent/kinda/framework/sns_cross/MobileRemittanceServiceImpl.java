package com.tencent.kinda.framework.sns_cross;

import com.tencent.kinda.gen.ITransmitKvData;

/* loaded from: classes10.dex */
public class MobileRemittanceServiceImpl extends BaseSnsSceneService {
    @Override // com.tencent.kinda.framework.sns_cross.BaseSnsSceneService, com.tencent.kinda.framework.sns_cross.ISnsSceneService
    public ITransmitKvData generateSnsUseCaseData() {
        ITransmitKvData iTransmitKvDataGenerateSnsUseCaseData = super.generateSnsUseCaseData();
        if (this.mBean.getPayInfo() != null && this.mBean.getPayInfo().f181662u != null) {
            iTransmitKvDataGenerateSnsUseCaseData.putString("cashier_desc", this.mBean.getPayInfo().f181662u.getString("extinfo_key_12"));
        }
        return iTransmitKvDataGenerateSnsUseCaseData;
    }
}
