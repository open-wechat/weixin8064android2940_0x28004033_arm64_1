package l33;

import java.util.HashMap;
import l23.a0;
import l23.b0;
import l23.x;
import l23.z;

/* loaded from: classes8.dex */
public final class g extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final c f295618e = new c();

    @Override // l23.c0
    public String f() {
        return "getLocalData";
    }

    @Override // l23.b0
    public void s(a0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        HashMap mapA = this.f295618e.a(data, e().f302069a);
        Object obj = mapA.get("error");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.magicbrush.base.MBErrorInfo");
        z zVar = (z) obj;
        if (!kotlin.jvm.internal.o.b(zVar, x.f295367a)) {
            r().invoke(h(zVar.f295377a, zVar.f295378b));
            return;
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
        r().invoke(l(map));
    }
}
