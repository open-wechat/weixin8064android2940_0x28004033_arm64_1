package gu;

import com.tencent.mm.repairer.config.ecs.RepairerConfigEcsDestroyFlutterImmediately;

/* loaded from: classes12.dex */
public final class f0 {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f255903b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f255904c = true;

    /* renamed from: d, reason: collision with root package name */
    public static long f255905d = -1;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f255906e = true;

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f255902a = new f0();

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f255907f = oh5.h.a(x.f256076d);

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f255908g = oh5.h.a(e0.f255896d);

    /* renamed from: h, reason: collision with root package name */
    public static final oh5.g f255909h = oh5.h.a(u.f256056d);

    /* renamed from: i, reason: collision with root package name */
    public static final w f255910i = new w();

    public final boolean a(String from) {
        kotlin.jvm.internal.o.g(from, "from");
        if (!f255903b || !c()) {
            return false;
        }
        b(from);
        return true;
    }

    public final void b(String from) {
        kotlin.jvm.internal.o.g(from, "from");
        ((rd5.t0) rd5.t0.f344539d).B(new t(from));
    }

    public final boolean c() {
        r rVar = r.f256012a;
        if (v55.c1.f378898a.g(new RepairerConfigEcsDestroyFlutterImmediately()) == 1) {
            return true;
        }
        if (f255905d < 0) {
            return false;
        }
        return System.currentTimeMillis() - f255905d > ((long) com.tencent.mm.storage.i1.c()) * 1000;
    }
}
