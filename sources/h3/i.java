package h3;

import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class i {
    public static l a(l lVar, l other) {
        o.g(other, "other");
        return other.d() != null ? other : lVar.d() != null ? lVar : other.c(new k(lVar));
    }
}
