package ll0;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import vi.j;
import wk5.i0;
import yh.j0;
import yh.k0;

/* loaded from: classes10.dex */
public final class d extends q implements di5.q {

    /* renamed from: d */
    public static final d f298674d = new d();

    public d() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String thread = (String) obj;
        String stacktrace = (String) obj2;
        long jLongValue = ((Number) obj3).longValue();
        o.g(thread, "thread");
        o.g(stacktrace, "stacktrace");
        k0.f436737a.a(new j0(101, null, 0, 0, jLongValue, 0L, 0L, 0, i0.r(i0.r(stacktrace, "\n", ";", false), "\t", "", false), 0, thread, 0, null, 0L, 0L, 0L, null, null, 0, 0, 0, 0, 0, 0L, null, null, null, 0, 0, null, null, 0, 0, -1298, 1, null));
        j.b("MicroMsg.MatrixLifecycleBoot", "thread: " + thread + ", cost: " + jLongValue + ", " + stacktrace, new Object[0]);
        return f0.f319900a;
    }
}
