package jt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import l23.a0;
import nt0.kc;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class e extends kt3.e {
    @Override // l23.c0
    public String f() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetServerTimeMillisSync");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetServerTimeMillisSync");
        return "getServerTimeMillisSync";
    }

    @Override // kt3.e
    public a0 r(a0 data) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetServerTimeMillisSync");
        kotlin.jvm.internal.o.g(data, "data");
        a0 a0Var = new a0();
        a0Var.put("serverTime", kc.c());
        m(a0Var);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetServerTimeMillisSync");
        return a0Var;
    }
}
