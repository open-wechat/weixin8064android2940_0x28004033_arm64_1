package qj0;

import kotlin.jvm.internal.i0;
import pj0.o;

/* loaded from: classes9.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f337586a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static volatile o f337587b;

    public final o a() {
        if (f337587b == null) {
            synchronized (i0.a(o.class)) {
                f337587b = new o(new g(new b(Integer.MAX_VALUE, Integer.MAX_VALUE), new h(3, 5), new h(3, 5), new h(3, 5), 3, "imageLoader"));
            }
        }
        o oVar = f337587b;
        kotlin.jvm.internal.o.d(oVar);
        return oVar;
    }
}
