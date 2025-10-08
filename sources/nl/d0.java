package nl;

import java.util.List;

/* loaded from: classes7.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final d0 f312535a = new d0();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f312536b = oh5.h.a(c0.f312533d);

    public final List a() {
        return (List) ((oh5.n) f312536b).getValue();
    }

    public final void b(b0 apply) {
        kotlin.jvm.internal.o.g(apply, "apply");
        synchronized (a()) {
            f312535a.a().add(apply);
        }
    }
}
