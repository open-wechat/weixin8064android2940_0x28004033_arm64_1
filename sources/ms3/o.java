package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class o implements ls3.h {
    @Override // ls3.h
    public void a(ls3.d jsApiContext, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiQueryFinderFollowState");
        kotlin.jvm.internal.o.g(jsApiContext, "jsApiContext");
        kotlin.jvm.internal.o.g(data, "data");
        String strB = jsApiContext.b();
        qs3.l lVarE = jsApiContext.e();
        if (lVarE == null) {
            lVarE = new qs3.l();
        }
        gs3.e.e(strB, data, new n(jsApiContext), lVarE);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiQueryFinderFollowState");
    }
}
