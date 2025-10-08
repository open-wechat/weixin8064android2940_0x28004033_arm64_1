package l33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.f4;
import com.tencent.mm.plugin.magicbrush.g6;
import com.tencent.mm.sdk.platformtools.m2;
import l23.a0;
import l23.x;
import l23.y;
import l23.z;

/* loaded from: classes8.dex */
public final class q {
    public final z a(a0 data, String metaInstanceName) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(metaInstanceName, "metaInstanceName");
        String strOptString = data.optString("key");
        String strOptString2 = data.optString("instanceName", null);
        m2.j("MBRemoveLocalDataImpl", "key:" + strOptString + ",instanceName:" + strOptString2, null);
        try {
            j23.p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa(wk5.n0.o0(metaInstanceName, "-", metaInstanceName), strOptString2 != null ? wk5.n0.o0(strOptString2, "-", strOptString2) : null);
            if (pVarAa == null) {
                return y.f295372a;
            }
            ((z33.e) pVarAa).f(strOptString);
            return x.f295367a;
        } catch (OutOfMemoryError e16) {
            m2.e("MBGetLocalDataImpl", "remove local data oom, reason:" + e16.getMessage(), null);
            return y.f295376e;
        }
    }
}
