package jt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import l23.a0;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class y extends kt3.d {
    @Override // l23.c0
    public String f() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiZTestAsync");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiZTestAsync");
        return "testAsyncJsApi";
    }

    @Override // kt3.d
    public void u(a0 data) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiZTestAsync");
        kotlin.jvm.internal.o.g(data, "data");
        if (data.optInt("param") == 0) {
            t(j(l23.x.f295370d, "the input test is 0"));
        } else {
            a0 a0Var = new a0();
            a0Var.put("result", 100);
            m(a0Var);
            t(a0Var);
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiZTestAsync");
    }
}
