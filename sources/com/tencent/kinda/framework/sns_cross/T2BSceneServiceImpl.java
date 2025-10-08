package com.tencent.kinda.framework.sns_cross;

import android.os.Bundle;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class T2BSceneServiceImpl extends BaseSnsSceneService {
    @Override // com.tencent.kinda.framework.sns_cross.BaseSnsSceneService, com.tencent.kinda.framework.sns_cross.ISnsSceneService
    public ITransmitKvData generateSnsUseCaseData() {
        ITransmitKvData iTransmitKvDataGenerateSnsUseCaseData = super.generateSnsUseCaseData();
        if (this.mBean.getPayInfo() != null && this.mBean.getPayInfo().f181662u != null) {
            Bundle bundle = this.mBean.getPayInfo().f181662u;
            iTransmitKvDataGenerateSnsUseCaseData.putString("cashier_desc", this.mBean.getContext().getString(R.string.f48613hz0, this.mBean.getContext().getString(R.string.aev, bundle.getString("extinfo_key_3"), bundle.getString("extinfo_key_4")) + this.mBean.getTrueName()));
        }
        return iTransmitKvDataGenerateSnsUseCaseData;
    }
}
