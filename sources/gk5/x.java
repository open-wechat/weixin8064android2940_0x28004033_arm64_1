package gk5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes14.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y f248061d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar) {
        super(0);
        this.f248061d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        Set setKeySet = ((LinkedHashMap) this.f248061d.f248068p.f248053d).keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            sj5.b bVar = (sj5.b) obj;
            if ((bVar.k() || m.f247991c.contains(bVar)) ? false : true) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((sj5.b) it.next()).j());
        }
        return arrayList2;
    }
}
