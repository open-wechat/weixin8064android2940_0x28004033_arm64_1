package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public final class l implements rx3.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ls3.d f306515d;

    public l(ls3.d dVar) {
        this.f306515d = dVar;
    }

    @Override // rx3.k
    public final void e(String str, String str2, Map map) {
        SnsMethodCalculate.markStartTimeMs("callJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiOpenWheelPicker$doAction$1");
        Map mapA = ls3.i.f300281a.a(map);
        if (str2 == null) {
            str2 = "";
        }
        this.f306515d.a(str2, mapA);
        SnsMethodCalculate.markEndTimeMs("callJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiOpenWheelPicker$doAction$1");
    }
}
