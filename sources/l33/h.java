package l33;

import java.util.ArrayList;
import java.util.HashMap;
import l23.a0;
import l23.b0;
import l23.x;
import l23.z;

/* loaded from: classes8.dex */
public final class h extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final b f295619e = new b();

    @Override // l23.c0
    public String f() {
        return "getLocalDataAllKeys";
    }

    @Override // l23.b0
    public void s(a0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        HashMap mapA = this.f295619e.a(data, e().f302069a);
        Object obj = mapA.get("error");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.magicbrush.base.MBErrorInfo");
        z zVar = (z) obj;
        if (!kotlin.jvm.internal.o.b(zVar, x.f295367a)) {
            r().invoke(h(zVar.f295377a, zVar.f295378b));
            return;
        }
        HashMap map = new HashMap();
        Object obj2 = mapA.get("keys");
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
        map.put("keys", (ArrayList) obj2);
        r().invoke(l(map));
    }
}
