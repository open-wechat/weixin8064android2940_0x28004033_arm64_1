package nr3;

import android.os.Build;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class e {
    public static final JSONObject a() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("getMediaCapabilityJson", "com.tencent.mm.plugin.sns.ad.helper.AdCapabilityHelper");
        boolean zGa = mu0.r.ga(6);
        boolean zG = com.tencent.mm.modelimage.o2.g();
        boolean zM = or3.a.m();
        boolean zL = or3.a.l();
        boolean zK = or3.a.k();
        int i16 = (!or3.a.o() || zK) ? 0 : 1;
        com.tencent.mm.sdk.platformtools.m2.j("AdCapabilityHelper", "sdkInt=" + Build.VERSION.SDK_INT + ", isExptDeviceDisable=" + zK + ", isExptEnableAvif=" + zM + ", isExptEnableAdLandingPageAvif=" + zL, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("supportH265", zGa ? 1 : 0);
        jSONObject.put("supportWebP", zG ? 1 : 0);
        jSONObject.put("supportAVIF", i16);
        SnsMethodCalculate.markEndTimeMs("getMediaCapabilityJson", "com.tencent.mm.plugin.sns.ad.helper.AdCapabilityHelper");
        return jSONObject;
    }

    public static final String b() {
        SnsMethodCalculate.markStartTimeMs("getMediaCapabilityString", "com.tencent.mm.plugin.sns.ad.helper.AdCapabilityHelper");
        String string = a().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        SnsMethodCalculate.markEndTimeMs("getMediaCapabilityString", "com.tencent.mm.plugin.sns.ad.helper.AdCapabilityHelper");
        return string;
    }
}
