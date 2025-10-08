package com.tencent.matrix.lifecycle.owners;

import android.os.Handler;
import java.util.Arrays;

/* loaded from: classes11.dex */
public abstract class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f34169a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f34170b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f34171c;

    /* renamed from: d, reason: collision with root package name */
    public volatile int f34172d;

    /* renamed from: e, reason: collision with root package name */
    public final String f34173e;

    /* renamed from: f, reason: collision with root package name */
    public final long f34174f;

    /* renamed from: g, reason: collision with root package name */
    public final int f34175g;

    public l0(String tag, long j16, int i16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f34173e = tag;
        this.f34174f = j16;
        this.f34175g = i16;
        this.f34169a = oh5.h.a(i0.f34164d);
        this.f34170b = oh5.h.a(new h0(this));
        this.f34171c = oh5.h.a(new k0(this));
    }

    public abstract boolean a();

    public final boolean b() {
        vi.j.c(this.f34173e, "checkAndPostIfNeeded", new Object[0]);
        d().removeCallbacks(e());
        if (!a()) {
            return false;
        }
        d().postDelayed(e(), c().a());
        return true;
    }

    public final g0 c() {
        return (g0) ((oh5.n) this.f34170b).getValue();
    }

    public final Handler d() {
        return (Handler) ((oh5.n) this.f34169a).getValue();
    }

    public final j0 e() {
        return (j0) ((oh5.n) this.f34171c).getValue();
    }

    public final void f() {
        g0 g0VarC = c();
        Long[] lArr = g0VarC.f34157a;
        Object[] objArrCopyOf = Arrays.copyOf(lArr, lArr.length);
        kotlin.jvm.internal.o.f(objArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        g0VarC.f34158b = (Long[]) objArrCopyOf;
        long jA = c().a();
        vi.j.c(this.f34173e, "post check: " + jA, new Object[0]);
        d().removeCallbacks(e());
        d().postDelayed(e(), jA);
    }

    public final void g() {
        this.f34172d = 0;
        vi.j.c(this.f34173e, "stop", new Object[0]);
        g0 g0VarC = c();
        Long[] lArr = g0VarC.f34157a;
        Object[] objArrCopyOf = Arrays.copyOf(lArr, lArr.length);
        kotlin.jvm.internal.o.f(objArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        g0VarC.f34158b = (Long[]) objArrCopyOf;
        d().removeCallbacks(e());
    }
}
