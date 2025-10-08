package v0;

import j1.p4;
import j1.r4;

/* loaded from: classes12.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final v2 f377527a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f377528b;

    /* renamed from: c, reason: collision with root package name */
    public final long f377529c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f377530d;

    /* renamed from: e, reason: collision with root package name */
    public final j1.u2 f377531e;

    /* renamed from: f, reason: collision with root package name */
    public v f377532f;

    /* renamed from: g, reason: collision with root package name */
    public long f377533g;

    /* renamed from: h, reason: collision with root package name */
    public long f377534h;

    /* renamed from: i, reason: collision with root package name */
    public final j1.u2 f377535i;

    public n(Object obj, v2 typeConverter, v initialVelocityVector, long j16, Object obj2, long j17, boolean z16, di5.a onCancel) {
        kotlin.jvm.internal.o.g(typeConverter, "typeConverter");
        kotlin.jvm.internal.o.g(initialVelocityVector, "initialVelocityVector");
        kotlin.jvm.internal.o.g(onCancel, "onCancel");
        this.f377527a = typeConverter;
        this.f377528b = obj2;
        this.f377529c = j17;
        this.f377530d = onCancel;
        this.f377531e = r4.c(obj, null, 2, null);
        this.f377532f = w.a(initialVelocityVector);
        this.f377533g = j16;
        this.f377534h = Long.MIN_VALUE;
        this.f377535i = r4.c(Boolean.valueOf(z16), null, 2, null);
    }

    public final void a() {
        ((p4) this.f377535i).setValue(Boolean.FALSE);
        this.f377530d.invoke();
    }

    public final Object b() {
        return this.f377531e.getValue();
    }

    public final Object c() {
        return ((w2) this.f377527a).f377645b.invoke(this.f377532f);
    }

    public final boolean d() {
        return ((Boolean) this.f377535i.getValue()).booleanValue();
    }
}
