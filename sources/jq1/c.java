package jq1;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final b f282100b = new b(null);

    /* renamed from: c, reason: collision with root package name */
    public static final g f282101c = h.a(a.f282099d);

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f282102a = new ConcurrentHashMap();

    public c(i iVar) {
    }

    public final d a(Object key) {
        o.g(key, "key");
        Object obj = this.f282102a.get(key);
        if (obj instanceof d) {
            return (d) obj;
        }
        return null;
    }
}
