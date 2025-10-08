package sj5;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import ph5.b1;
import ph5.d0;

/* loaded from: classes14.dex */
public abstract class k {
    static {
        new c("java.lang").c(g.k("annotation"));
    }

    public static final b a(String str) {
        j.f356888a.getClass();
        return new b(j.f356889b, g.k(str));
    }

    public static final b b(String str) {
        j.f356888a.getClass();
        return new b(j.f356891d, g.k(str));
    }

    public static final Map c(Map map) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        int iC = b1.c(d0.q(setEntrySet, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(entry.getValue(), entry.getKey());
        }
        return linkedHashMap;
    }

    public static final b d(g gVar) {
        j.f356888a.getClass();
        b bVar = j.f356896i;
        return new b(bVar.h(), g.k(gVar.i() + bVar.j().i()));
    }

    public static final b e(String str) {
        j.f356888a.getClass();
        return new b(j.f356892e, g.k(str));
    }

    public static final b f(String str) {
        j.f356888a.getClass();
        return new b(j.f356890c, g.k(str));
    }

    public static final b g(b bVar) {
        j.f356888a.getClass();
        return new b(j.f356889b, g.k("U" + bVar.j().i()));
    }
}
