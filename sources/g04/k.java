package g04;

import com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f234726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JsapiSnsLabelUI f234727e;

    public k(JsapiSnsLabelUI jsapiSnsLabelUI, String str) {
        this.f234727e = jsapiSnsLabelUI;
        this.f234726d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIndexOf;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$7");
        ArrayList arrayList = (ArrayList) ((kz2.b) lz2.a.a()).d();
        JsapiSnsLabelUI jsapiSnsLabelUI = this.f234727e;
        JsapiSnsLabelUI.P6(jsapiSnsLabelUI, arrayList);
        if (JsapiSnsLabelUI.O6(jsapiSnsLabelUI) == null) {
            JsapiSnsLabelUI.P6(jsapiSnsLabelUI, new ArrayList());
        }
        String str = this.f234726d;
        if (x8.K0(str)) {
            iIndexOf = -1;
        } else {
            if (!JsapiSnsLabelUI.O6(jsapiSnsLabelUI).contains(str)) {
                JsapiSnsLabelUI.O6(jsapiSnsLabelUI).add(str);
            }
            iIndexOf = JsapiSnsLabelUI.O6(jsapiSnsLabelUI).indexOf(str);
        }
        JsapiSnsLabelUI.K6(jsapiSnsLabelUI).h(JsapiSnsLabelUI.O6(jsapiSnsLabelUI));
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        jsapiSnsLabelUI.U6();
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234751p = JsapiSnsLabelUI.S6(jsapiSnsLabelUI);
        if (!x8.K0(str) && iIndexOf != -1) {
            if (JsapiSnsLabelUI.S6(jsapiSnsLabelUI) == jsapiSnsLabelUI.f159608g) {
                JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234753r.add(str);
                JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234755t.clear();
            } else if (JsapiSnsLabelUI.S6(jsapiSnsLabelUI) == jsapiSnsLabelUI.f159609h) {
                JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234754s.add(str);
                JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234756u.clear();
            }
        }
        JsapiSnsLabelUI.K6(jsapiSnsLabelUI).notifyDataSetChanged();
        JsapiSnsLabelUI.M6(jsapiSnsLabelUI).expandGroup(JsapiSnsLabelUI.S6(jsapiSnsLabelUI));
        SnsMethodCalculate.markStartTimeMs("access$1702", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        jsapiSnsLabelUI.f159622x = null;
        SnsMethodCalculate.markEndTimeMs("access$1702", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$7");
    }
}
