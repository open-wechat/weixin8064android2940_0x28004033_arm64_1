package x25;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import nt0.b2;
import nt0.s1;
import nt0.w1;

/* loaded from: classes.dex */
public final class m0 {
    public m0(kotlin.jvm.internal.i iVar) {
    }

    public final List a(List selectUserSet, Set alwaysSelectUserSet, boolean z16) {
        kotlin.jvm.internal.o.g(selectUserSet, "selectUserSet");
        kotlin.jvm.internal.o.g(alwaysSelectUserSet, "alwaysSelectUserSet");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z16) {
            linkedHashSet.addAll(selectUserSet);
            linkedHashSet.addAll(alwaysSelectUserSet);
        } else {
            Iterator it = selectUserSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (b2.K(str)) {
                    linkedHashSet.addAll(s1.n(str));
                } else {
                    linkedHashSet.add(str);
                }
            }
            Iterator it5 = alwaysSelectUserSet.iterator();
            while (it5.hasNext()) {
                String str2 = (String) it5.next();
                if (b2.K(str2)) {
                    linkedHashSet.addAll(s1.n(str2));
                } else {
                    linkedHashSet.add(str2);
                }
            }
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedHashSet, 10));
        Iterator it6 = linkedHashSet.iterator();
        while (it6.hasNext()) {
            arrayList.add((String) it6.next());
        }
        return arrayList;
    }

    public final List b(List selectUserSet, Set alwaysSelectUserSet, boolean z16) {
        kotlin.jvm.internal.o.g(selectUserSet, "selectUserSet");
        kotlin.jvm.internal.o.g(alwaysSelectUserSet, "alwaysSelectUserSet");
        String strS = w1.s();
        List listA = a(selectUserSet, alwaysSelectUserSet, z16);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (!kotlin.jvm.internal.o.b((String) obj, strS)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
