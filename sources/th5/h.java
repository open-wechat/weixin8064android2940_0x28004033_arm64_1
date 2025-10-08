package th5;

import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class h {
    public static i a(i iVar, j key) {
        o.g(key, "key");
        if (o.b(iVar.getKey(), key)) {
            return iVar;
        }
        return null;
    }

    public static l b(i iVar, j key) {
        o.g(key, "key");
        return o.b(iVar.getKey(), key) ? m.f364638d : iVar;
    }
}
