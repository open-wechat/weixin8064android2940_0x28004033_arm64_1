package g04;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.e1;

/* loaded from: classes10.dex */
public class j implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ JsapiSnsLabelUI f234725d;

    public j(JsapiSnsLabelUI jsapiSnsLabelUI) {
        this.f234725d = jsapiSnsLabelUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$6");
        int i17 = JsapiSnsLabelUI.E;
        SnsMethodCalculate.markStartTimeMs("access$1402", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        JsapiSnsLabelUI jsapiSnsLabelUI = this.f234725d;
        jsapiSnsLabelUI.f159618t = true;
        SnsMethodCalculate.markEndTimeMs("access$1402", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        ((kz2.b) lz2.a.a()).a(JsapiSnsLabelUI.R6(jsapiSnsLabelUI));
        r3 r3VarP = e1.P(jsapiSnsLabelUI, null, jsapiSnsLabelUI.getString(R.string.jbl), false, false, null);
        SnsMethodCalculate.markStartTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        jsapiSnsLabelUI.f159621w = r3VarP;
        SnsMethodCalculate.markEndTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$6");
    }
}
