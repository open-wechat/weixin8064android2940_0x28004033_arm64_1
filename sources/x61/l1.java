package x61;

import android.os.Build;
import com.eclipsesource.mmv8.Platform;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class l1 implements s1 {
    @Override // x61.o
    public Map a(String type, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        com.tencent.mm.plugin.appbrand.y component = (com.tencent.mm.plugin.appbrand.y) lVar;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(component, "component");
        HashMap map = new HashMap();
        String CPU_ABI = Build.CPU_ABI;
        kotlin.jvm.internal.o.f(CPU_ABI, "CPU_ABI");
        map.put("abi", CPU_ABI);
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr != null) {
            if (!(strArr.length == 0)) {
                String str = strArr[0];
                kotlin.jvm.internal.o.f(str, "get(...)");
                map.put("deviceAbi", str);
            }
        }
        AppBrandRuntime runtime = component.getRuntime();
        h21.o0 o0VarI0 = runtime != null ? runtime.i0() : null;
        AppBrandSysConfigLU appBrandSysConfigLU = o0VarI0 instanceof AppBrandSysConfigLU ? (AppBrandSysConfigLU) o0VarI0 : null;
        if (appBrandSysConfigLU != null) {
            map.put("benchmarkLevel", Integer.valueOf(appBrandSysConfigLU.W));
        }
        String BRAND = Build.BRAND;
        kotlin.jvm.internal.o.f(BRAND, "BRAND");
        map.put("brand", BRAND);
        map.put("model", vn.w0.m());
        map.put("system", "Android " + Build.VERSION.RELEASE);
        int iA = com.tencent.mm.plugin.appbrand.utils.l1.a(component);
        String strB = vn.t.b();
        if (strB == null) {
            strB = Platform.UNKNOWN;
        }
        map.put("memorySize", Integer.valueOf(iA));
        map.put("cpuType", strB);
        return map;
    }
}
