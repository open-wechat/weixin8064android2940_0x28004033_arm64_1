package fk2;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;

/* loaded from: classes2.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final z0 f230706a = new z0();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f230707b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Set f230708c = Collections.synchronizedSet(new HashSet());

    public final y0 a(long j16) {
        ConcurrentHashMap concurrentHashMap = f230707b;
        y0 y0Var = (y0) concurrentHashMap.get(Long.valueOf(j16));
        if (y0Var != null) {
            return y0Var;
        }
        y0 y0Var2 = new y0();
        concurrentHashMap.put(Long.valueOf(j16), y0Var2);
        return y0Var2;
    }

    public final void b(Long l16) {
        if (l16 != null) {
            l16.longValue();
            y0 y0VarA = a(l16.longValue());
            if (!(y0VarA.f230694c == 0)) {
                y0VarA = null;
            }
            if (y0VarA != null) {
                y0VarA.f230694c = kc.c();
            } else {
                f230707b.remove(l16);
                b(l16);
            }
        }
    }

    public final void c(Long l16) {
        if (l16 != null) {
            l16.longValue();
            y0 y0VarA = a(l16.longValue());
            if (!(y0VarA.f230692a == 0)) {
                y0VarA = null;
            }
            if (y0VarA != null) {
                y0VarA.f230692a = kc.c();
            } else {
                f230707b.remove(l16);
                c(l16);
            }
        }
    }
}
