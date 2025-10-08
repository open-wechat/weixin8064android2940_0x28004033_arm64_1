package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class s0 {
    public static final String a(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("toReport", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporterKt");
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        SnsMethodCalculate.markEndTimeMs("toReport", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporterKt");
        return strR;
    }
}
