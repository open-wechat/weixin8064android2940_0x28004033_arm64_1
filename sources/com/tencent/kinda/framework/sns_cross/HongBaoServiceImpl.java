package com.tencent.kinda.framework.sns_cross;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.wallet.PayInfo;

/* loaded from: classes10.dex */
public class HongBaoServiceImpl extends BaseSnsSceneService {
    @Override // com.tencent.kinda.framework.sns_cross.BaseSnsSceneService, com.tencent.kinda.framework.sns_cross.ISnsSceneService
    public ITransmitKvData generateSnsUseCaseData() throws Resources.NotFoundException {
        Bundle bundle;
        ITransmitKvData iTransmitKvDataGenerateSnsUseCaseData = super.generateSnsUseCaseData();
        String string = this.mBean.getContext().getResources().getString(R.string.f48278go2);
        PayInfo payInfo = this.mBean.getPayInfo();
        iTransmitKvDataGenerateSnsUseCaseData.putString("cashier_desc", string);
        if (payInfo != null && (bundle = payInfo.f181662u) != null) {
            iTransmitKvDataGenerateSnsUseCaseData.putInt("chat_type", bundle.getInt("chat_type"));
            iTransmitKvDataGenerateSnsUseCaseData.putInt("send_type", payInfo.f181662u.getInt("send_type"));
        }
        return iTransmitKvDataGenerateSnsUseCaseData;
    }
}
