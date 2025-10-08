package gr1;

import bv4.w;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import lq1.x;
import ph5.c0;

@cv4.b
/* loaded from: classes4.dex */
public final class f extends w implements x {
    public Object aa(int i16, String key, Object obj) {
        o.g(key, "key");
        ql3.a aVarA = e.f255482a.a(i16, true);
        Object objF = aVarA != null ? aVarA.f(key) : null;
        Object obj2 = objF != null ? objF : null;
        return obj2 == null ? obj : obj2;
    }

    public void da(int i16, String key) {
        o.g(key, "key");
        e.f255482a.c(i16, key);
    }

    public void fa(int i16, String key, int i17) {
        o.g(key, "key");
        e.f255482a.b(i16, key, i17);
    }

    public void ga(int i16, String key, String value) {
        o.g(key, "key");
        o.g(value, "value");
        e.f255482a.e(i16, key, value);
    }

    public void ma(int i16, String key) {
        o.g(key, "key");
        e.f255482a.d(i16, key);
    }

    public void sa(int i16, String key, Object value) {
        o.g(key, "key");
        o.g(value, "value");
        ql3.a aVarA = e.f255482a.a(i16, true);
        if (aVarA != null) {
            aVarA.j(key, value);
        }
        value.toString();
    }

    public void ya(int i16, String key, String value) {
        Object next;
        ql3.a aVarA;
        o.g(key, "key");
        o.g(value, "value");
        e eVar = e.f255482a;
        HashSet hashSet = (HashSet) e.f255485d.get(i16);
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (o.b(((h) next).f255489a, value)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            h hVar = (h) next;
            if (hVar == null) {
                return;
            }
            HashSet hashSet2 = hVar.f255490b;
            if (hashSet2.isEmpty() || (aVarA = eVar.a(i16, true)) == null) {
                return;
            }
            StringBuilder sb6 = new StringBuilder();
            int i17 = 0;
            for (Object obj : hashSet2) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                sb6.append((String) obj);
                if (i17 != hashSet2.size() - 1) {
                    sb6.append("|");
                }
                i17 = i18;
            }
            String string = sb6.toString();
            o.f(string, "toString(...)");
            aVarA.j(key, string);
        }
    }
}
