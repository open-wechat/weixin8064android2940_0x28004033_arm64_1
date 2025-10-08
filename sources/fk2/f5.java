package fk2;

import com.tencent.mm.autogen.mmdata.rpt.FinderGlobalLoadingRptStruct;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class f5 {

    /* renamed from: a, reason: collision with root package name */
    public static final f5 f230325a = new f5();

    /* renamed from: b, reason: collision with root package name */
    public static e5 f230326b;

    public final void a() throws JSONException {
        e5 e5Var = f230326b;
        if (e5Var != null && e5Var.f230302d == 0) {
            if (e5Var != null) {
                e5Var.f230302d = System.currentTimeMillis();
            }
            e5 e5Var2 = f230326b;
            if (e5Var2 != null) {
                if (e5Var2.f230299a == 0 || e5Var2.f230300b == 0 || e5Var2.f230301c == 0 || e5Var2.f230303e == 0 || e5Var2.f230302d == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("LiveEnterCostReporter", "report invalid data, enter=" + e5Var2.f230299a + ", reusme=" + e5Var2.f230300b + ", select=" + e5Var2.f230301c + ", startPlay=" + e5Var2.f230303e + ", firstFrame=" + e5Var2.f230302d, null);
                } else {
                    FinderGlobalLoadingRptStruct finderGlobalLoadingRptStruct = new FinderGlobalLoadingRptStruct();
                    finderGlobalLoadingRptStruct.f54097d = 10L;
                    finderGlobalLoadingRptStruct.f54098e = 5L;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("isPreloadSuccess", e5Var2.f230305g);
                    jSONObject.put("totalCost", e5Var2.f230302d - e5Var2.f230299a);
                    jSONObject.put("clickToResumeCost", e5Var2.f230300b - e5Var2.f230299a);
                    jSONObject.put("resumeToSelectCost", e5Var2.f230301c - e5Var2.f230300b);
                    jSONObject.put("selectToStartPlayCost", e5Var2.f230303e - e5Var2.f230301c);
                    jSONObject.put("startPlayToFirstFrame", e5Var2.f230302d - e5Var2.f230303e);
                    jSONObject.put("selectToFirstFrameCost", e5Var2.f230302d - e5Var2.f230301c);
                    String string = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    finderGlobalLoadingRptStruct.f54099f = finderGlobalLoadingRptStruct.b("data", wk5.i0.r(string, ",", ";", false), true);
                    finderGlobalLoadingRptStruct.f54100g = finderGlobalLoadingRptStruct.b("tag", e5Var2.f230304f ? "PreloadCoreMode" : "NormalMode", true);
                    finderGlobalLoadingRptStruct.f54101h = finderGlobalLoadingRptStruct.b("majorData", String.valueOf(e5Var2.f230302d - e5Var2.f230299a), true);
                    finderGlobalLoadingRptStruct.k();
                    com.tencent.mm.sdk.platformtools.m2.j("LiveEnterCostReporter", "report21680 info:" + finderGlobalLoadingRptStruct.n(), null);
                }
            }
        }
        f230326b = null;
    }
}
