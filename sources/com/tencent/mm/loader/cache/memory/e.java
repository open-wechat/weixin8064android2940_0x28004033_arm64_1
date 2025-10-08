package com.tencent.mm.loader.cache.memory;

import kotlin.jvm.internal.o;
import rj0.g;

/* loaded from: classes10.dex */
public abstract class e {
    public abstract g a(sj0.a aVar, nj0.a aVar2);

    public String b(sj0.a aVar, nj0.a aVar2) {
        if (aVar == null) {
            return null;
        }
        if (!(aVar.f356742a != null)) {
            return null;
        }
        if (aVar2 != null) {
            String string = aVar.toString();
            o.f(string, "toString(...)");
            String strB = aVar2.b(string);
            if (strB != null) {
                return strB;
            }
        }
        String string2 = aVar.toString();
        o.f(string2, "toString(...)");
        return string2;
    }

    public abstract void c(sj0.a aVar, nj0.a aVar2, Object obj);

    public abstract void d(sj0.a aVar, nj0.a aVar2);
}
