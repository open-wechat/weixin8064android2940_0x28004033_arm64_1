package em5;

import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.TreeMap;
import vm5.j;

/* loaded from: classes11.dex */
public final /* synthetic */ class c$$a implements PrivilegedAction {
    @Override // java.security.PrivilegedAction
    public final Object run() {
        TreeMap treeMap = new TreeMap();
        c cVar = c.f222167b;
        Iterator it = ((HashSet) cVar.c()).iterator();
        while (it.hasNext()) {
            treeMap.put(((String) it.next()).toUpperCase(Locale.ROOT), cVar);
        }
        j jVar = new j(d.class);
        ArrayList arrayList = new ArrayList();
        while (jVar.hasNext()) {
            arrayList.add(jVar.next());
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            c cVar2 = (c) ((d) it5.next());
            Iterator it6 = ((HashSet) cVar2.c()).iterator();
            while (it6.hasNext()) {
                treeMap.put(((String) it6.next()).toUpperCase(Locale.ROOT), cVar2);
            }
        }
        return treeMap;
    }
}
