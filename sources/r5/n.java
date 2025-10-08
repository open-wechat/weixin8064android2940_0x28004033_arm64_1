package r5;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import s5.e0;
import s5.r;

/* loaded from: classes6.dex */
public abstract class n {
    public static boolean a(String str) {
        boolean z16;
        s5.b bVar = e0.f351877a;
        Set<r> setUnmodifiableSet = Collections.unmodifiableSet(s5.j.f351886c);
        HashSet hashSet = new HashSet();
        for (r rVar : setUnmodifiableSet) {
            if (((s5.j) rVar).f351887a.equals(str)) {
                hashSet.add(rVar);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature " + str);
        }
        Iterator it = hashSet.iterator();
        do {
            z16 = false;
            if (!it.hasNext()) {
                return false;
            }
            s5.j jVar = (s5.j) ((r) it.next());
            if (jVar.a() || jVar.b()) {
                z16 = true;
            }
        } while (!z16);
        return true;
    }
}
