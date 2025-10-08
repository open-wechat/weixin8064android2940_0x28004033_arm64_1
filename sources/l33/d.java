package l33;

import com.tencent.mm.plugin.magicbrush.f4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import l23.a0;
import l23.x;
import l23.y;
import wk5.n0;

/* loaded from: classes8.dex */
public final class d {
    public final HashMap a(a0 data, String metaInstanceName) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(metaInstanceName, "metaInstanceName");
        String strO0 = n0.o0(metaInstanceName, "-", metaInstanceName);
        try {
            bv4.m mVarC = bv4.n0.c(f4.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            j23.p pVarY7 = j23.a0.Y7((j23.a0) mVarC, strO0, null, 2, null);
            int iD = pVarY7 != null ? ((z33.e) pVarY7).d() : 0;
            bv4.m mVarC2 = bv4.n0.c(f4.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            j23.p pVarY72 = j23.a0.Y7((j23.a0) mVarC2, strO0, null, 2, null);
            long jC = pVarY72 != null ? ((z33.e) pVarY72).c() : 0L;
            if (iD < 0) {
                HashMap map = new HashMap();
                map.put("error", y.f295372a);
                return map;
            }
            HashMap map2 = new HashMap();
            map2.put("error", x.f295367a);
            map2.put("size", Integer.valueOf(iD));
            map2.put("quota", Long.valueOf(jC));
            return map2;
        } catch (OutOfMemoryError e16) {
            m2.e("MBGetLocalDataSizeImpl", "get local data size oom, reason:" + e16.getMessage(), null);
            HashMap map3 = new HashMap();
            map3.put("error", y.f295376e);
            return map3;
        }
    }
}
