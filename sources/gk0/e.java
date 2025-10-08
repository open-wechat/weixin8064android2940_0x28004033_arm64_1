package gk0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.d0;

/* loaded from: classes8.dex */
public final class e extends d0 {
    @Override // l23.c0
    public String f() {
        return "getMsgMeta";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.d0
    public a0 q(a0 data) {
        o.g(data, "data");
        l23.e eVar = this.f295323a;
        o.d(eVar);
        m2.j("getMsgMeta", "[mb] get msg meta data = " + data, null);
        String strOptString = data.optString("ID");
        boolean zOptBoolean = data.optBoolean("needFrame", true);
        o.d(strOptString);
        ek0.b bVarI = ((ek0.c) eVar).I("", strOptString, zOptBoolean);
        if (bVarI != null) {
            HashMap map = new HashMap();
            map.put("meta", bVarI.b());
            return l(map);
        }
        return h(1, "create meta by '" + strOptString + "' failed");
    }
}
