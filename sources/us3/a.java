package us3;

import bv3.b0;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Map f375385a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public b f375386b;

    public final List a() {
        List<a2> allComp;
        SnsAdLandingPageFloatView snsAdLandingPageFloatView;
        SnsMethodCalculate.markStartTimeMs("getAllCompInner", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperManager");
        ArrayList arrayList = new ArrayList();
        for (FloatCompHelperWithLifecycle floatCompHelperWithLifecycle : ((ConcurrentHashMap) this.f375385a).values()) {
            floatCompHelperWithLifecycle.getClass();
            SnsMethodCalculate.markStartTimeMs("getComp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
            a2 a2Var = floatCompHelperWithLifecycle.f153430e;
            SnsMethodCalculate.markEndTimeMs("getComp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
            if (a2Var != null) {
                arrayList.add(a2Var);
            }
        }
        b bVar = this.f375386b;
        if (bVar != null) {
            SnsMethodCalculate.markStartTimeMs("getAllComp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatPageViewHelper");
            try {
                snsAdLandingPageFloatView = bVar.f375389c;
            } catch (Throwable unused) {
            }
            if (snsAdLandingPageFloatView != null) {
                allComp = snsAdLandingPageFloatView.getAllComp();
                SnsMethodCalculate.markEndTimeMs("getAllComp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatPageViewHelper");
            } else {
                SnsMethodCalculate.markEndTimeMs("getAllComp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatPageViewHelper");
                allComp = null;
            }
            if (b0.e(allComp)) {
                arrayList.addAll(allComp);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getAllCompInner", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperManager");
        return arrayList;
    }
}
