package com.tencent.mm.wexnet;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.udr.api.CheckParameterModel;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.e0;
import com.tencent.mm.udr.r0;
import com.tencent.mm.vfs.r6;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes6.dex */
public final class v {

    /* renamed from: a */
    public static final v f201001a = new v();

    public final boolean a() {
        String lowerCase = b("ro.soc.model").toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        x xVar = y.f201002a;
        return y.f201004c.keySet().contains(lowerCase);
    }

    public final String b(String str) {
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            kotlin.jvm.internal.o.f(method, "getMethod(...)");
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, str);
            if (objInvoke == null) {
                return "";
            }
            String string = objInvoke.toString();
            return string == null ? "" : string;
        } catch (Throwable th6) {
            m2.s("MicroMsg.UDRXNetNPULibsHelper", " getBuildPropByReflect: " + th6, null);
            return "";
        }
    }

    public final String c() {
        String strB = b("ro.soc.model");
        Locale locale = Locale.ROOT;
        String lowerCase = strB.toLowerCase(locale);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        Map map = y.f201004c;
        if (!map.keySet().contains(lowerCase)) {
            m2.j("MicroMsg.UDRXNetNPULibsHelper", " [getNPULibDir]: cannot support ro_soc_model=".concat(lowerCase), null);
            return "";
        }
        String str = (String) map.get(lowerCase);
        if (str == null) {
            str = "";
        }
        WxUdrResource wxUdrResourceMa = ((r0) ((e0) n0.c(e0.class))).ma("ilinkres_57353131", str);
        Integer num = (Integer) y.f201003b.get(str);
        StringBuilder sb6 = new StringBuilder(" [getNPULibDir]: resName=");
        sb6.append(str);
        sb6.append(" localResVersion=");
        sb6.append(num);
        sb6.append("  resourceVersion=");
        sb6.append(wxUdrResourceMa != null ? wxUdrResourceMa.version : -1);
        m2.j("MicroMsg.UDRXNetNPULibsHelper", sb6.toString(), null);
        if (wxUdrResourceMa != null) {
            int i16 = wxUdrResourceMa.version;
            if (num != null && i16 == num.intValue()) {
                ((r0) ((e0) n0.c(e0.class))).getClass();
                String strO = new r6(zv4.u.f447749a.b(wxUdrResourceMa), "unpack").o();
                kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                return strO;
            }
        }
        if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_xnet_npu_udr_switch, 0) != 1) {
            m2.j("MicroMsg.UDRXNetNPULibsHelper", " [CheckResourceTask]: clicfg_android_xnet_npu_udr_switch=false", null);
        } else {
            String lowerCase2 = b("ro.soc.model").toLowerCase(locale);
            kotlin.jvm.internal.o.f(lowerCase2, "toLowerCase(...)");
            if (a()) {
                long j16 = r4.G().getLong("key_last_xnet_udr_check_resource_time", 0L);
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (System.currentTimeMillis() - j16 < 43200000) {
                    m2.j("MicroMsg.UDRXNetNPULibsHelper", " [CheckResourceTask]: not reach time interval. lastCheckResourceTime=" + j16 + " check_resource_time_interval=43200000", null);
                } else {
                    e0 e0Var = (e0) n0.c(e0.class);
                    String[] strArr = new String[1];
                    String str3 = (String) map.get(lowerCase2);
                    if (str3 == null) {
                        str3 = "";
                    }
                    strArr[0] = str3;
                    ArrayList arrayListD = ph5.c0.d(strArr);
                    HashMap map2 = new HashMap();
                    String lowerCase3 = b("ro.soc.model").toLowerCase(locale);
                    kotlin.jvm.internal.o.f(lowerCase3, "toLowerCase(...)");
                    map2.put("ro_soc_model", lowerCase3);
                    ((r0) e0Var).da(new CheckParameterModel("ilinkres_57353131", arrayListD, 0, map2), new u());
                    r4.G().putLong("key_last_xnet_udr_check_resource_time", System.currentTimeMillis());
                }
            } else {
                m2.j("MicroMsg.UDRXNetNPULibsHelper", " [CheckResourceTask]: cannot support ro_soc_model=".concat(lowerCase2), null);
            }
        }
        return "";
    }
}
