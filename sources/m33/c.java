package m33;

import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import nt0.kc;

/* loaded from: classes.dex */
public final class c extends b0 {
    @Override // l23.c0
    public String f() {
        return "getServerTime";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        long jC = kc.c();
        HashMap map = new HashMap();
        map.put("serverTime", Long.valueOf(jC));
        r().invoke(l(map));
    }
}
