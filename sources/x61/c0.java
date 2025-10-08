package x61;

import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c0 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    public static final int CTRL_INDEX = 40;
    public static final String NAME = "getSystemInfo";

    /* renamed from: g */
    public final g f420925g;

    public c0() {
        this(null);
    }

    public Map B(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        HashMap map = new HashMap();
        map.put("brand", Build.BRAND);
        map.put("model", vn.w0.m());
        map.put("abi", Build.CPU_ABI);
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr != null && strArr.length > 0) {
            map.put("deviceAbi", strArr[0]);
        }
        map.put("system", "Android " + Build.VERSION.RELEASE);
        DisplayMetrics displayMetrics = lVar.getF139119d().getResources().getDisplayMetrics();
        map.put("pixelRatio", Float.valueOf(displayMetrics.density));
        map.put("screenWidth", Integer.valueOf(zc1.z.e(displayMetrics.widthPixels)));
        map.put("screenHeight", Integer.valueOf(zc1.z.e(displayMetrics.heightPixels)));
        map.put("memorySize", Integer.valueOf(com.tencent.mm.plugin.appbrand.utils.l1.a(lVar)));
        String strB = vn.t.b();
        if (strB == null) {
            strB = Platform.UNKNOWN;
        }
        map.put("cpuType", strB);
        return map;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public final String z(com.tencent.mm.plugin.appbrand.jsapi.l component, JSONObject jSONObject) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            g gVar = this.f420925g;
            Map mapB = null;
            if (gVar != null) {
                gVar.getClass();
                kotlin.jvm.internal.o.g(component, "component");
                String strOptString = jSONObject != null ? jSONObject.optString("type") : null;
                if (!(strOptString == null || strOptString.length() == 0)) {
                    Map mapA = gVar.a(strOptString, component);
                    if (mapA == null) {
                        mapA = ph5.q0.f327432d;
                    }
                    mapB = mapA;
                }
            }
            z = mapB != null;
            if (mapB == null) {
                mapB = B(component);
            }
            String strR = r("ok", mapB);
            m2.j("MicroMsg.JsApiGetSystemInfo", "invoke cost:%dms, byNewImpl?:%b", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Boolean.valueOf(z));
            return strR;
        } catch (Throwable th6) {
            m2.j("MicroMsg.JsApiGetSystemInfo", "invoke cost:%dms, byNewImpl?:%b", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Boolean.valueOf(z));
            throw th6;
        }
    }

    public c0(g gVar) {
        this.f420925g = gVar;
    }
}
