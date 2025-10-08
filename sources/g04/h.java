package g04;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes10.dex */
public class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ JsapiSnsLabelUI f234723d;

    public h(JsapiSnsLabelUI jsapiSnsLabelUI) {
        this.f234723d = jsapiSnsLabelUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$4");
        int i16 = JsapiSnsLabelUI.E;
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        this.f234723d.Z6();
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$4");
        return true;
    }
}
