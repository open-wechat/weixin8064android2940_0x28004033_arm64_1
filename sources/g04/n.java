package g04;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f234730d;

    public n(r rVar) {
        this.f234730d = rVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object child;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/jsapi/JsapiSnsLabelUIAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = (view.getTag() == null || !(view.getTag() instanceof q)) ? null : (q) view.getTag();
        if (qVar == null) {
            m2.s("MicroMsg.Sns.AnimatedExpandableListAdapter", "dividerIv tag is null.", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/jsapi/JsapiSnsLabelUIAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter$1");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        r rVar = this.f234730d;
        p pVar = rVar.f234757v;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        if (pVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            p pVar2 = rVar.f234757v;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            d dVar = (d) pVar2;
            dVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onInnerViewClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$1");
            int i16 = qVar.f234737a;
            int i17 = qVar.f234738b;
            int i18 = JsapiSnsLabelUI.E;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            JsapiSnsLabelUI jsapiSnsLabelUI = dVar.f234718a;
            jsapiSnsLabelUI.getClass();
            SnsMethodCalculate.markStartTimeMs("gotoEditTag", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            r rVar2 = jsapiSnsLabelUI.f159615q;
            if (rVar2 != null && (child = rVar2.getChild(i16, i17)) != null && (child instanceof String)) {
                String str = (String) child;
                String strE = ((kz2.b) lz2.a.a()).e(str);
                Intent intent = new Intent();
                intent.putExtra("label_id", strE);
                intent.putExtra("label_name", str);
                intent.putExtra("is_show_delete", false);
                oq4.l.n(jsapiSnsLabelUI.getContext(), "label", ".ui.ContactLabelEditUI", intent, 4002);
            }
            SnsMethodCalculate.markEndTimeMs("gotoEditTag", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            SnsMethodCalculate.markEndTimeMs("onInnerViewClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$1");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/jsapi/JsapiSnsLabelUIAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter$1");
    }
}
