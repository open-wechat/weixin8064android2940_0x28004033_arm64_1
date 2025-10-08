package d31;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import ph5.c0;

/* loaded from: classes8.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final t f207734d = new t();

    public t() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        List listK = c0.k(i.f207716c, q.f207731c, r.f207732c, n.f207728c, p.f207730c, s.f207733c, o.f207729c);
        listK.add(j.f207723c);
        Collection collectionValues = l.f207724f.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        listK.addAll(collectionValues);
        oh5.g gVar = v.f207736b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            String strD = ((v) it.next()).d();
            if (strD != null) {
                linkedHashSet.contains(strD);
                linkedHashSet.add(strD);
            }
        }
        return listK;
    }
}
