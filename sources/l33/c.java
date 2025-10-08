package l33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.f4;
import com.tencent.mm.plugin.magicbrush.g6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import l23.a0;
import l23.x;
import l23.y;
import l23.z;

/* loaded from: classes8.dex */
public final class c {
    public final HashMap a(a0 data, String metaInstanceName) {
        String str;
        String str2;
        String str3;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(metaInstanceName, "metaInstanceName");
        String strOptString = data.optString("key");
        String strOptString2 = data.optString("instanceName", null);
        m2.j("MBGetLocalDataImpl", "key:" + strOptString + ",instanceName:" + strOptString2, null);
        try {
            j23.p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa(wk5.n0.o0(metaInstanceName, "-", metaInstanceName), strOptString2 != null ? wk5.n0.o0(strOptString2, "-", strOptString2) : null);
            if (pVarAa == null) {
                HashMap map = new HashMap();
                map.put("error", y.f295372a);
                return map;
            }
            Object[] objArrB = ((z33.e) pVarAa).b(strOptString);
            Object obj = objArrB[0];
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.magicbrush.base.MBErrorInfo");
            z zVar = (z) obj;
            z zVar2 = x.f295367a;
            if (kotlin.jvm.internal.o.b(zVar, zVar2)) {
                Object obj2 = objArrB[1];
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                str = (String) obj2;
            } else {
                str = null;
            }
            if (kotlin.jvm.internal.o.b(zVar, zVar2)) {
                Object obj3 = objArrB[2];
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                str2 = (String) obj3;
            } else {
                str2 = null;
            }
            if (kotlin.jvm.internal.o.b(zVar, zVar2)) {
                Object obj4 = objArrB[3];
                kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.String");
                str3 = (String) obj4;
            } else {
                str3 = null;
            }
            if (kotlin.jvm.internal.o.b(zVar, zVar2) && str != null) {
                HashMap map2 = new HashMap();
                map2.put("error", zVar2);
                map2.put("data", str);
                map2.put("type", str2);
                map2.put("size", str3);
                return map2;
            }
            HashMap map3 = new HashMap();
            map3.put("error", zVar);
            return map3;
        } catch (OutOfMemoryError e16) {
            m2.e("MBGetLocalDataImpl", "get local data oom, reason:" + e16.getMessage(), null);
            HashMap map4 = new HashMap();
            map4.put("error", y.f295376e);
            return map4;
        }
    }
}
