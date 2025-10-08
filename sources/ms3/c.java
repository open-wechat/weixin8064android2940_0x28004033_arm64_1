package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class c implements ls3.h {
    @Override // ls3.h
    public void a(ls3.d jsApiContext, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiFollowFinder");
        kotlin.jvm.internal.o.g(jsApiContext, "jsApiContext");
        kotlin.jvm.internal.o.g(data, "data");
        String strB = jsApiContext.b();
        qs3.l lVarE = jsApiContext.e();
        if (lVarE == null) {
            lVarE = new qs3.l();
        }
        m2.j("SnsAdForm.FollowFinder", "the FollowFinder called!!", null);
        gs3.e.c(strB, data, new b(jsApiContext), lVarE);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiFollowFinder");
    }
}
