package g04;

import android.view.View;
import android.widget.ExpandableListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes10.dex */
public class f implements ExpandableListView.OnGroupClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JsapiSnsLabelUI f234721a;

    public f(JsapiSnsLabelUI jsapiSnsLabelUI) {
        this.f234721a = jsapiSnsLabelUI;
    }

    @Override // android.widget.ExpandableListView.OnGroupClickListener
    public boolean onGroupClick(ExpandableListView expandableListView, View view, int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$2");
        JsapiSnsLabelUI jsapiSnsLabelUI = this.f234721a;
        int i17 = JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234751p;
        m2.j("MicroMsg.SnsLabelUI", "dz[previousGroup: %d    onGroupClick:%d]", Integer.valueOf(i17), Integer.valueOf(i16));
        if (!JsapiSnsLabelUI.Q6(jsapiSnsLabelUI, i16).equals("visible") && !JsapiSnsLabelUI.Q6(jsapiSnsLabelUI, i16).equals("invisible")) {
            if (i17 >= 0 && (JsapiSnsLabelUI.Q6(jsapiSnsLabelUI, i17).equals("visible") || JsapiSnsLabelUI.Q6(jsapiSnsLabelUI, i17).equals("invisible"))) {
                JsapiSnsLabelUI.M6(jsapiSnsLabelUI).c(i17);
            }
            JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234751p = i16;
            SnsMethodCalculate.markEndTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$2");
            return false;
        }
        if (JsapiSnsLabelUI.R6(jsapiSnsLabelUI) != null && JsapiSnsLabelUI.R6(jsapiSnsLabelUI).size() != 0) {
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            int iY6 = jsapiSnsLabelUI.Y6();
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            if (iY6 == 0) {
                JsapiSnsLabelUI.T6(jsapiSnsLabelUI, i16);
                SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
                SnsMethodCalculate.markStartTimeMs("showTransformDialog", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
                e1.x(jsapiSnsLabelUI, jsapiSnsLabelUI.getString(R.string.f48989jc5), null, jsapiSnsLabelUI.getString(R.string.f48988jc4), new j(jsapiSnsLabelUI));
                SnsMethodCalculate.markEndTimeMs("showTransformDialog", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
                SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
                m2.j("MicroMsg.SnsLabelUI", "dz[previousGroup: need transform]", null);
                SnsMethodCalculate.markEndTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$2");
                return true;
            }
        }
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        boolean z16 = jsapiSnsLabelUI.f159619u;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            jsapiSnsLabelUI.f159617s = true;
            SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            JsapiSnsLabelUI.T6(jsapiSnsLabelUI, i16);
            r3 r3VarP = e1.P(jsapiSnsLabelUI, null, jsapiSnsLabelUI.getString(R.string.jbl), false, false, null);
            SnsMethodCalculate.markStartTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            jsapiSnsLabelUI.f159621w = r3VarP;
            SnsMethodCalculate.markEndTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            m2.j("MicroMsg.SnsLabelUI", "dz[previousGroup: isGettingTagInfo]", null);
            SnsMethodCalculate.markEndTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$2");
            return true;
        }
        r rVarK6 = JsapiSnsLabelUI.K6(jsapiSnsLabelUI);
        rVarK6.getClass();
        SnsMethodCalculate.markStartTimeMs("getmLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        ArrayList arrayList = rVarK6.f234747l;
        SnsMethodCalculate.markEndTimeMs("getmLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        if (arrayList != null) {
            r rVarK62 = JsapiSnsLabelUI.K6(jsapiSnsLabelUI);
            rVarK62.getClass();
            SnsMethodCalculate.markStartTimeMs("getmLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            ArrayList arrayList2 = rVarK62.f234747l;
            SnsMethodCalculate.markEndTimeMs("getmLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            if (arrayList2.size() != 0) {
                if (i17 != i16) {
                    if (JsapiSnsLabelUI.Q6(jsapiSnsLabelUI, i17).equals("visible")) {
                        JsapiSnsLabelUI.M6(jsapiSnsLabelUI).collapseGroup(i17);
                        JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234753r.clear();
                        JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234755t.clear();
                    } else if (JsapiSnsLabelUI.Q6(jsapiSnsLabelUI, i17).equals("invisible")) {
                        JsapiSnsLabelUI.M6(jsapiSnsLabelUI).collapseGroup(i17);
                        JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234754s.clear();
                        JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234756u.clear();
                    }
                    JsapiSnsLabelUI.M6(jsapiSnsLabelUI).post(new e(this, i16));
                } else if (JsapiSnsLabelUI.M6(jsapiSnsLabelUI).isGroupExpanded(i16)) {
                    JsapiSnsLabelUI.M6(jsapiSnsLabelUI).c(i16);
                } else {
                    JsapiSnsLabelUI.M6(jsapiSnsLabelUI).d(i16);
                }
                JsapiSnsLabelUI.K6(jsapiSnsLabelUI).f234751p = i16;
                SnsMethodCalculate.markEndTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$2");
                return true;
            }
        }
        JsapiSnsLabelUI.T6(jsapiSnsLabelUI, i16);
        JsapiSnsLabelUI.L6(jsapiSnsLabelUI);
        m2.j("MicroMsg.SnsLabelUI", "dz[previousGroup: gotoSelectContact]", null);
        SnsMethodCalculate.markEndTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$2");
        return true;
    }
}
