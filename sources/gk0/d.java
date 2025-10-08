package gk0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.d0;

/* loaded from: classes8.dex */
public final class d extends d0 {
    @Override // l23.c0
    public String f() {
        return "getVisibleMsgMetas";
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
        m2.j("MicroMsg.MEGetVisibleMsgMetas", "[ME] getVisibleMsgMetas data = " + data, null);
        boolean zOptBoolean = data.optBoolean("needFrame", false);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ek0.c) eVar).J(zOptBoolean).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((ek0.b) ((Map.Entry) it.next()).getValue()).b());
        }
        HashMap map = new HashMap();
        map.put("msgMetas", arrayList);
        return l(map);
    }
}
