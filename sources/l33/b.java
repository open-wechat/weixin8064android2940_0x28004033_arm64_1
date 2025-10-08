package l33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.f4;
import com.tencent.mm.plugin.magicbrush.g6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import l23.a0;
import l23.x;
import l23.y;
import l23.z;

/* loaded from: classes8.dex */
public final class b {
    public final HashMap a(a0 data, String metaInstanceName) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(metaInstanceName, "metaInstanceName");
        String strOptString = data.optString("instanceName", null);
        m2.j("MBGetLocalDataAllKeysImpl", "instanceName:" + strOptString, null);
        try {
            j23.p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa(wk5.n0.o0(metaInstanceName, "-", metaInstanceName), strOptString != null ? wk5.n0.o0(strOptString, "-", strOptString) : null);
            if (pVarAa == null) {
                HashMap map = new HashMap();
                map.put("error", y.f295372a);
                return map;
            }
            Object[] objArrE = ((z33.e) pVarAa).e();
            Object obj = objArrE[0];
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.magicbrush.base.MBErrorInfo");
            z zVar = (z) obj;
            z zVar2 = x.f295367a;
            if (kotlin.jvm.internal.o.b(zVar, zVar2)) {
                Object obj2 = objArrE[1];
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
                arrayList = (ArrayList) obj2;
            } else {
                arrayList = null;
            }
            if (!kotlin.jvm.internal.o.b(zVar, zVar2)) {
                HashMap map2 = new HashMap();
                map2.put("error", zVar);
                return map2;
            }
            HashMap map3 = new HashMap();
            map3.put("error", zVar2);
            map3.put("keys", arrayList);
            return map3;
        } catch (OutOfMemoryError e16) {
            m2.e("MBGetLocalDataAllKeysImpl", "get local data all keys oom, reason:" + e16.getMessage(), null);
            HashMap map4 = new HashMap();
            map4.put("error", y.f295376e);
            return map4;
        }
    }
}
