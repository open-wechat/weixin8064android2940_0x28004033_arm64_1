package com.tencent.kinda.framework.sns_cross;

import android.content.Context;
import com.tencent.mm.pluginsdk.wallet.PayInfo;

/* loaded from: classes10.dex */
public class LuckMoneyUseCaseCallback implements ISnsUseCaseCallback {
    private SnsServiceBean mBean;

    /* JADX WARN: Removed duplicated region for block: B:161:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object[], java.lang.String] */
    @Override // com.tencent.kinda.gen.UseCaseCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void call(com.tencent.kinda.gen.ITransmitKvData r33) {
        /*
            Method dump skipped, instructions count: 1266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.kinda.framework.sns_cross.LuckMoneyUseCaseCallback.call(com.tencent.kinda.gen.ITransmitKvData):void");
    }

    @Override // com.tencent.kinda.framework.sns_cross.ISnsUseCaseCallback
    public void setData(Context context, PayInfo payInfo) {
        this.mBean = new SnsServiceBean(context, payInfo);
    }
}
