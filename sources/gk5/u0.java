package gk5;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ti5.x1;

/* loaded from: classes14.dex */
public final class u0 implements j {

    /* renamed from: a */
    public final pj5.g f248050a;

    /* renamed from: b */
    public final pj5.a f248051b;

    /* renamed from: c */
    public final di5.l f248052c;

    /* renamed from: d */
    public final Map f248053d;

    public u0(nj5.r0 proto, pj5.g nameResolver, pj5.a metadataVersion, di5.l classSource) {
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.o.g(classSource, "classSource");
        this.f248050a = nameResolver;
        this.f248051b = metadataVersion;
        this.f248052c = classSource;
        List list = proto.f312291m;
        kotlin.jvm.internal.o.f(list, "getClass_List(...)");
        int iC = ph5.b1.c(ph5.d0.q(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
        for (Object obj : list) {
            linkedHashMap.put(t0.a(this.f248050a, ((nj5.o) obj).f312217h), obj);
        }
        this.f248053d = linkedHashMap;
    }

    @Override // gk5.j
    public i a(sj5.b classId) {
        kotlin.jvm.internal.o.g(classId, "classId");
        nj5.o oVar = (nj5.o) ((LinkedHashMap) this.f248053d).get(classId);
        if (oVar == null) {
            return null;
        }
        return new i(this.f248050a, oVar, this.f248051b, (x1) this.f248052c.invoke(classId));
    }
}
