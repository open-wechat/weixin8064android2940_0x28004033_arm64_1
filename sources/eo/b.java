package eo;

import android.content.Context;
import android.os.Build;
import com.tencent.map.geolocation.sapp.TencentLocationListener;
import com.tencent.mm.sdk.platformtools.x0;
import com.tencent.mm.sdk.platformtools.x8;
import vn.w0;

/* loaded from: classes8.dex */
public abstract class b {
    public static final String a(Context context) {
        x0 x0Var = new x0("softtype");
        String str = (String) vn.t.c().get("Processor");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        x0Var.a("cpu", str);
        String strA = w0.f384959i.a();
        if (strA == null) {
            strA = "";
        }
        x0Var.a(TencentLocationListener.RADIO, strA);
        x0Var.a("osversion", Build.VERSION.RELEASE);
        String strG = w0.g(true);
        String strH = w0.h();
        x0Var.a("deviceId", strG);
        x0Var.a("imsi", strH);
        x0Var.a("iccid", "");
        x0Var.a("androidid", w0.c());
        String strA2 = w0.f384953c.a();
        if (strA2 == null) {
            strA2 = "";
        }
        x0Var.a("serial", strA2);
        x0Var.a("model", w0.m());
        x0Var.a("core_count", vn.t.d() + "");
        String str2 = (String) vn.t.a().get("Hardware");
        if (str2 == null) {
            str2 = "";
        }
        x0Var.a("cpuhardware", str2);
        String str3 = (String) vn.t.a().get("CPU revision");
        if (str3 == null) {
            str3 = "";
        }
        x0Var.a("cpureversion", str3);
        String str4 = (String) vn.t.a().get("Serial");
        if (str4 == null) {
            str4 = "";
        }
        x0Var.a("cpuserial", str4);
        String str5 = (String) vn.t.a().get("Features");
        if (str5 == null) {
            str5 = "";
        }
        x0Var.a("Features", str5);
        x0Var.a("wifi-mac", w0.i());
        x0Var.a("bluetooth", "");
        boolean zK0 = x8.K0(x0Var.f182575a);
        StringBuffer stringBuffer = x0Var.f182576b;
        if (!zK0) {
            stringBuffer.append("</" + x0Var.f182575a + ">");
            x0Var.f182575a = "";
        }
        return stringBuffer.toString();
    }
}
