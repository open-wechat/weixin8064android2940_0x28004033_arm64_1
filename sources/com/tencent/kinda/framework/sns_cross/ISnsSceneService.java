package com.tencent.kinda.framework.sns_cross;

import android.content.Context;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.pluginsdk.wallet.PayInfo;

/* loaded from: classes10.dex */
public interface ISnsSceneService {
    ITransmitKvData generateSnsUseCaseData();

    void setData(Context context, PayInfo payInfo);
}
