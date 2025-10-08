package l33;

import java.util.HashMap;
import l23.a0;
import l23.d0;
import l23.x;
import l23.z;

/* loaded from: classes8.dex */
public final class l extends d0 {

    /* renamed from: d, reason: collision with root package name */
    public final c f295623d = new c();

    @Override // l23.c0
    public String f() {
        return "getLocalDataSync";
    }

    @Override // l23.d0
    public a0 q(a0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        HashMap mapA = this.f295623d.a(data, e().f302069a);
        Object obj = mapA.get("error");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.magicbrush.base.MBErrorInfo");
        z zVar = (z) obj;
        if (!kotlin.jvm.internal.o.b(zVar, x.f295367a)) {
            return h(zVar.f295377a, zVar.f295378b);
        }
        HashMap map = new HashMap();
        Object obj2 = mapA.get("data");
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
        map.put("data", (String) obj2);
        Object obj3 = mapA.get("type");
        kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.String");
        map.put("type", (String) obj3);
        Object obj4 = mapA.get("size");
        kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.String");
        map.put("size", (String) obj4);
        return l(map);
    }
}
