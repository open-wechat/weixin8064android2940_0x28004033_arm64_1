package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes4.dex */
public final class n implements rx3.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ls3.d f306516d;

    public n(ls3.d dVar) {
        this.f306516d = dVar;
    }

    @Override // rx3.k
    public final void e(String str, String str2, Map map) {
        SnsMethodCalculate.markStartTimeMs("callJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiQueryFinderFollowState$doAction$1");
        Map mapA = ls3.i.f300281a.a(map);
        StringBuilder sb6 = new StringBuilder("the ret is ");
        sb6.append(str2 == null ? "" : str2);
        sb6.append(", value is ");
        sb6.append(mapA);
        m2.j("SnsAdForm.QueryFinder", sb6.toString(), null);
        if (str2 == null) {
            str2 = "";
        }
        this.f306516d.a(str2, mapA);
        SnsMethodCalculate.markEndTimeMs("callJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiQueryFinderFollowState$doAction$1");
    }
}
