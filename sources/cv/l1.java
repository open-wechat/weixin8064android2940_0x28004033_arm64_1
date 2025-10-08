package cv;

/* loaded from: classes12.dex */
public final class l1 {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f206257b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f206258c = true;

    /* renamed from: d, reason: collision with root package name */
    public static long f206259d = -1;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f206260e = true;

    /* renamed from: a, reason: collision with root package name */
    public static final l1 f206256a = new l1();

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f206261f = oh5.h.a(e1.f206204d);

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f206262g = oh5.h.a(k1.f206251d);

    /* renamed from: h, reason: collision with root package name */
    public static final oh5.g f206263h = oh5.h.a(b1.f206184d);

    /* renamed from: i, reason: collision with root package name */
    public static final d1 f206264i = new d1();

    public final boolean a(String from) {
        kotlin.jvm.internal.o.g(from, "from");
        if (!f206257b || !e()) {
            return false;
        }
        b(from);
        return true;
    }

    public final void b(String from) {
        kotlin.jvm.internal.o.g(from, "from");
        ((rd5.t0) rd5.t0.f344539d).B(new a1(from));
    }

    public final void c() {
        ql3.f.INSTANCE.t(1971L, 2L, 1L);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27908, 1);
    }

    public final void d() {
        ql3.f.INSTANCE.t(1971L, 1L, 1L);
        if (f206260e) {
            return;
        }
        ql3.f.INSTANCE.t(1971L, 3L, 1L);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27908, 2);
    }

    public final boolean e() {
        if (f206259d < 0) {
            return false;
        }
        return System.currentTimeMillis() - f206259d > ((long) com.tencent.mm.storage.i1.c()) * 1000;
    }
}
