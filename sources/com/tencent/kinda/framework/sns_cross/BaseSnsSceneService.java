package com.tencent.kinda.framework.sns_cross;

import android.content.Context;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.pluginsdk.wallet.PayInfo;

/* loaded from: classes10.dex */
public abstract class BaseSnsSceneService implements ISnsSceneService {
    SnsServiceBean mBean;

    @Override // com.tencent.kinda.framework.sns_cross.ISnsSceneService
    public ITransmitKvData generateSnsUseCaseData() {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("req_key", this.mBean.getReqKey());
        iTransmitKvDataCreate.putInt("payChannel", this.mBean.getChannel());
        iTransmitKvDataCreate.putInt("payScene", this.mBean.getPayScene());
        return iTransmitKvDataCreate;
    }

    @Override // com.tencent.kinda.framework.sns_cross.ISnsSceneService
    public void setData(Context context, PayInfo payInfo) {
        this.mBean = new SnsServiceBean(context, payInfo);
    }
}
