package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class e implements ls3.h {
    @Override // ls3.h
    public void a(ls3.d jsApiContext, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetCanAutoFillData");
        kotlin.jvm.internal.o.g(jsApiContext, "jsApiContext");
        kotlin.jvm.internal.o.g(data, "data");
        String strB = jsApiContext.b();
        m2.j("SnsAdForm.GetAutoFill", "GetAutoFill is called!", null);
        rx3.s.a(strB, new d(jsApiContext));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetCanAutoFillData");
    }
}
