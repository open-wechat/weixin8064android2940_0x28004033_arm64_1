package e24;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class k {
    public k(kotlin.jvm.internal.i iVar) {
    }

    public final String a(List data, String col) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(col, "col");
        return b(data, col, false);
    }

    public final String b(List data, String col, boolean z16) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(col, "col");
        StringBuilder sb6 = new StringBuilder("(");
        if (z16) {
            sb6.append(col.concat(" not in ("));
        } else {
            sb6.append(col.concat(" in ("));
        }
        Iterator it = data.iterator();
        while (it.hasNext()) {
            sb6.append(((Number) it.next()).intValue());
            if (it.hasNext()) {
                sb6.append(",");
            }
        }
        sb6.append("))");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final ArrayList c(List data) {
        kotlin.jvm.internal.o.g(data, "data");
        ArrayList arrayList = new ArrayList(data);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = hashSet.iterator();
            while (it5.hasNext()) {
                int iIntValue = ((Integer) it5.next()).intValue();
                kotlin.jvm.internal.o.d(num);
                arrayList3.add(Integer.valueOf(iIntValue | num.intValue()));
            }
            hashSet.addAll(new HashSet(arrayList3));
            hashSet.add(num);
        }
        hashSet.add(0);
        arrayList2.addAll(hashSet);
        return arrayList2;
    }
}
