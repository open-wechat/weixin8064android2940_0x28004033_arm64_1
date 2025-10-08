package g04;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes10.dex */
public class c implements DialogInterface.OnClickListener {
    public c(JsapiSnsLabelUI jsapiSnsLabelUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$12");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$12");
    }
}
