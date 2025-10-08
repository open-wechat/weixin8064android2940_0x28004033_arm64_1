package cj5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class e extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(k0 javaTypeEnhancementState) {
        super(javaTypeEnhancementState);
        kotlin.jvm.internal.o.g(javaTypeEnhancementState, "javaTypeEnhancementState");
    }

    @Override // cj5.b
    public Iterable a(Object obj, boolean z16) {
        ui5.c cVar = (ui5.c) obj;
        kotlin.jvm.internal.o.g(cVar, "<this>");
        Map mapC = cVar.c();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapC.entrySet()) {
            ph5.h0.u(arrayList, (!z16 || kotlin.jvm.internal.o.b((sj5.g) entry.getKey(), p0.f24324b)) ? k((yj5.g) entry.getValue()) : ph5.p0.f327427d);
        }
        return arrayList;
    }

    @Override // cj5.b
    public sj5.c e(Object obj) {
        ui5.c cVar = (ui5.c) obj;
        kotlin.jvm.internal.o.g(cVar, "<this>");
        return cVar.a();
    }

    @Override // cj5.b
    public Iterable f(Object obj) {
        ui5.k annotations;
        ui5.c cVar = (ui5.c) obj;
        kotlin.jvm.internal.o.g(cVar, "<this>");
        ti5.g gVarD = ak5.f.d(cVar);
        return (gVarD == null || (annotations = gVarD.getAnnotations()) == null) ? ph5.p0.f327427d : annotations;
    }

    public final List k(yj5.g gVar) {
        if (!(gVar instanceof yj5.b)) {
            return gVar instanceof yj5.k ? ph5.b0.c(((yj5.k) gVar).f437461c.i()) : ph5.p0.f327427d;
        }
        Iterable iterable = (Iterable) ((yj5.b) gVar).f437457a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ph5.h0.u(arrayList, k((yj5.g) it.next()));
        }
        return arrayList;
    }
}
