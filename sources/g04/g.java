package g04;

import android.view.View;
import android.widget.ExpandableListView;
import com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes10.dex */
public class g implements ExpandableListView.OnChildClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JsapiSnsLabelUI f234722a;

    public g(JsapiSnsLabelUI jsapiSnsLabelUI) {
        this.f234722a = jsapiSnsLabelUI;
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView expandableListView, View view, int i16, int i17, long j16) {
        SnsMethodCalculate.markStartTimeMs("onChildClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$3");
        JsapiSnsLabelUI jsapiSnsLabelUI = this.f234722a;
        if (i17 == JsapiSnsLabelUI.K6(jsapiSnsLabelUI).getChildrenCount(i16) - 1) {
            JsapiSnsLabelUI.T6(jsapiSnsLabelUI, i16);
            JsapiSnsLabelUI.L6(jsapiSnsLabelUI);
        } else {
            String str = (String) JsapiSnsLabelUI.K6(jsapiSnsLabelUI).getChild(i16, i17);
            JsapiSnsLabelUI.K6(jsapiSnsLabelUI).d(str);
            if (i16 == jsapiSnsLabelUI.f159608g) {
                JsapiSnsLabelUI.N6(jsapiSnsLabelUI, 1, JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234753r, str, view);
            } else if (i16 == jsapiSnsLabelUI.f159609h) {
                JsapiSnsLabelUI.N6(jsapiSnsLabelUI, 2, JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234754s, str, view);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onChildClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$3");
        return false;
    }
}
