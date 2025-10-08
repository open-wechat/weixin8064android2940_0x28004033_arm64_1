package g04;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes10.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ JsapiSnsLabelUI f234728d;

    public l(JsapiSnsLabelUI jsapiSnsLabelUI) {
        this.f234728d = jsapiSnsLabelUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$8");
        int i17 = JsapiSnsLabelUI.E;
        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        this.f234728d.c7();
        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$8");
    }
}
