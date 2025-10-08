package md5;

import gd5.h;
import gd5.k;
import java.util.HashMap;

/* loaded from: classes15.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f304365a = new HashMap();

    public static boolean a(Class cls, k kVar) {
        if (kVar.a()) {
            return false;
        }
        HashMap map = f304365a;
        b bVar = (b) map.get(cls);
        if (bVar == null) {
            bVar = new b(null);
            bVar.f304363b = kVar.f237616a;
            bVar.f304364c = kVar.f237617b;
            bVar.f304362a = 1;
            map.put(cls, bVar);
        } else if (kVar.f237616a == bVar.f304363b && kVar.f237617b.equals(bVar.f304364c)) {
            int i16 = bVar.f304362a + 1;
            bVar.f304362a = i16;
            if (i16 >= 2) {
                return true;
            }
        } else {
            bVar.f304363b = kVar.f237616a;
            bVar.f304364c = kVar.f237617b;
            bVar.f304362a = 1;
        }
        h.a("Soter.RemoveASKStrategy", "error counter: %s", Integer.valueOf(bVar.f304362a));
        return false;
    }
}
