package com.tencent.kinda.framework.sns_cross;

import android.os.Bundle;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.pluginsdk.wallet.PayInfo;

/* loaded from: classes10.dex */
public class DefaultSnsServiceImpl extends BaseSnsSceneService {
    @Override // com.tencent.kinda.framework.sns_cross.BaseSnsSceneService, com.tencent.kinda.framework.sns_cross.ISnsSceneService
    public ITransmitKvData generateSnsUseCaseData() {
        Bundle bundle;
        ITransmitKvData iTransmitKvDataGenerateSnsUseCaseData = super.generateSnsUseCaseData();
        PayInfo payInfo = this.mBean.getPayInfo();
        if (payInfo != null && (bundle = payInfo.f181662u) != null) {
            iTransmitKvDataGenerateSnsUseCaseData.putString("cashier_desc", bundle.getString("cashier_desc"));
            iTransmitKvDataGenerateSnsUseCaseData.putString("succ_tip", bundle.getString("succ_tip"));
            iTransmitKvDataGenerateSnsUseCaseData.putString("prepay_page_payee", bundle.getString("prepay_page_payee"));
            iTransmitKvDataGenerateSnsUseCaseData.putString("receiver_username", bundle.getString("receiver_username"));
            iTransmitKvDataGenerateSnsUseCaseData.putString("openim_cashier_format", bundle.getString("openim_cashier_format"));
            iTransmitKvDataGenerateSnsUseCaseData.putString("openim_succ_format", bundle.getString("openim_succ_format"));
            iTransmitKvDataGenerateSnsUseCaseData.putString("openim_nickname", bundle.getString("openim_nickname"));
            iTransmitKvDataGenerateSnsUseCaseData.putString("openim_truename", bundle.getString("openim_truename"));
            iTransmitKvDataGenerateSnsUseCaseData.putString("openim_businessname", bundle.getString("openim_businessname"));
            iTransmitKvDataGenerateSnsUseCaseData.putBool("need_kinda_cashier_Loading", bundle.getBoolean("need_kinda_cashier_Loading", false));
            iTransmitKvDataGenerateSnsUseCaseData.putBool("yunshanfu_disabled", bundle.getBoolean("yunshanfu_disabled"));
            iTransmitKvDataGenerateSnsUseCaseData.putInt("chat_type", payInfo.f181662u.getInt("chat_type"));
            iTransmitKvDataGenerateSnsUseCaseData.putInt("send_type", payInfo.f181662u.getInt("send_type"));
            iTransmitKvDataGenerateSnsUseCaseData.putString("selected_contact_user_name_display", bundle.getString("selected_contact_user_name_display"));
            iTransmitKvDataGenerateSnsUseCaseData.putString("qrcodeSenderName", payInfo.f181662u.getString("qrcodeSenderName"));
            iTransmitKvDataGenerateSnsUseCaseData.putString("qrcodeSenderMsgId", payInfo.f181662u.getString("qrcodeSenderMsgId"));
            iTransmitKvDataGenerateSnsUseCaseData.putInt("payChannel", payInfo.f181651g);
            if (this.mBean.getPayScene() == 32 || this.mBean.getPayScene() == 33) {
                iTransmitKvDataGenerateSnsUseCaseData.putBinary("after_place_order_commreq", bundle.getByteArray("after_place_order_commreq"));
                iTransmitKvDataGenerateSnsUseCaseData.putString("suc_page_extend", bundle.getString("suc_page_extend"));
                iTransmitKvDataGenerateSnsUseCaseData.putInt("fault_flag", bundle.getInt("fault_flag"));
                iTransmitKvDataGenerateSnsUseCaseData.putString("suc_page_name", bundle.getString("suc_page_name"));
                iTransmitKvDataGenerateSnsUseCaseData.putString("rece_photo_url", bundle.getString("rece_photo_url"));
            }
        }
        return iTransmitKvDataGenerateSnsUseCaseData;
    }
}
