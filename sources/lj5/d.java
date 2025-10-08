package lj5;

import java.util.HashMap;

/* loaded from: classes14.dex */
public final class d {

    /* renamed from: a */
    public final /* synthetic */ g f298418a;

    /* renamed from: b */
    public final /* synthetic */ HashMap f298419b;

    public d(g gVar, HashMap map, q0 q0Var, HashMap map2, HashMap map3) {
        this.f298418a = gVar;
        this.f298419b = map;
    }

    public p0 a(sj5.g name, String desc) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(desc, "desc");
        String strH = name.h();
        kotlin.jvm.internal.o.f(strH, "asString(...)");
        return new b(this, new u0(strH.concat(desc), null));
    }
}
