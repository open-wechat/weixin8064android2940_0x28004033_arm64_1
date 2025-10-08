package jm2;

import nt0.kc;

/* loaded from: classes2.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public final h1 f281175a;

    /* renamed from: b, reason: collision with root package name */
    public int f281176b;

    /* renamed from: c, reason: collision with root package name */
    public final long f281177c = kc.a();

    public r(h1 h1Var) {
        this.f281175a = h1Var;
    }

    public void a(n1 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f281176b++;
    }

    public final boolean b() {
        return this.f281176b < 2 && kc.a() - this.f281177c <= ((long) 1200000);
    }

    public abstract String c();
}
