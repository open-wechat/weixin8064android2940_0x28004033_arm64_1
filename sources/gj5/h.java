package gj5;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f247623d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar) {
        super(0);
        this.f247623d = kVar;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        k kVar = this.f247623d;
        Collection collectionC = ((zi5.j) kVar.f247641b).c();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) collectionC).iterator();
        while (it.hasNext()) {
            jj5.b bVar = (jj5.b) it.next();
            sj5.g gVar = ((zi5.k) bVar).f445131a;
            if (gVar == null) {
                gVar = cj5.p0.f24324b;
            }
            yj5.g gVarD = kVar.d(bVar);
            oh5.l lVar = gVarD != null ? new oh5.l(gVar, gVarD) : null;
            if (lVar != null) {
                arrayList.add(lVar);
            }
        }
        return ph5.c1.o(arrayList);
    }
}
