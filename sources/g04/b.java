package g04;

import com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsapiSnsLabelUI f234717d;

    public b(JsapiSnsLabelUI jsapiSnsLabelUI) {
        this.f234717d = jsapiSnsLabelUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$11");
        JsapiSnsLabelUI jsapiSnsLabelUI = this.f234717d;
        JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234751p = JsapiSnsLabelUI.S6(jsapiSnsLabelUI);
        if (JsapiSnsLabelUI.R6(jsapiSnsLabelUI) != null) {
            if (JsapiSnsLabelUI.O6(jsapiSnsLabelUI) == null) {
                JsapiSnsLabelUI.P6(jsapiSnsLabelUI, JsapiSnsLabelUI.R6(jsapiSnsLabelUI));
            } else {
                JsapiSnsLabelUI.O6(jsapiSnsLabelUI).addAll(JsapiSnsLabelUI.R6(jsapiSnsLabelUI));
            }
            Iterator it = JsapiSnsLabelUI.R6(jsapiSnsLabelUI).iterator();
            while (it.hasNext()) {
                JsapiSnsLabelUI.K6(jsapiSnsLabelUI).d((String) it.next());
            }
            HashSet hashSet = new HashSet(JsapiSnsLabelUI.O6(jsapiSnsLabelUI));
            JsapiSnsLabelUI.O6(jsapiSnsLabelUI).clear();
            JsapiSnsLabelUI.O6(jsapiSnsLabelUI).addAll(hashSet);
            JsapiSnsLabelUI.R6(jsapiSnsLabelUI).clear();
            SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            jsapiSnsLabelUI.B = null;
            SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            hashSet.clear();
        }
        JsapiSnsLabelUI.K6(jsapiSnsLabelUI).h(JsapiSnsLabelUI.O6(jsapiSnsLabelUI));
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        jsapiSnsLabelUI.U6();
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        JsapiSnsLabelUI.K6(jsapiSnsLabelUI).notifyDataSetChanged();
        JsapiSnsLabelUI.M6(jsapiSnsLabelUI).d(JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234751p);
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        r3 r3Var = jsapiSnsLabelUI.f159621w;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        if (r3Var != null) {
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            r3 r3Var2 = jsapiSnsLabelUI.f159621w;
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            if (r3Var2.isShowing()) {
                SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
                r3 r3Var3 = jsapiSnsLabelUI.f159621w;
                SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
                r3Var3.dismiss();
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$11");
    }
}
