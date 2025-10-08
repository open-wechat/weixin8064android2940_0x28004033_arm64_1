package xm2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class na implements l65.k {

    /* renamed from: a, reason: collision with root package name */
    public final long f425089a;

    /* renamed from: b, reason: collision with root package name */
    public final l65.k f425090b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f425091c;

    public na(long j16, l65.k thumbFetcher, di5.a destroyCallback) {
        kotlin.jvm.internal.o.g(thumbFetcher, "thumbFetcher");
        kotlin.jvm.internal.o.g(destroyCallback, "destroyCallback");
        this.f425089a = j16;
        this.f425090b = thumbFetcher;
        this.f425091c = destroyCallback;
    }

    @Override // l65.k
    public void a(List times, di5.p callback) {
        kotlin.jvm.internal.o.g(times, "times");
        kotlin.jvm.internal.o.g(callback, "callback");
        ArrayList arrayList = new ArrayList(ph5.d0.q(times, 10));
        Iterator it = times.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Number) it.next()).longValue() + this.f425089a));
        }
        this.f425090b.a(arrayList, new ma(callback, this));
    }

    @Override // l65.k
    public void b(long j16) {
        this.f425090b.b(j16 + this.f425089a);
    }

    @Override // l65.k
    public void destroy() {
        this.f425090b.destroy();
        this.f425091c.invoke();
    }

    @Override // l65.k
    public void setSize(int i16, int i17) {
        this.f425090b.setSize(i16, i17);
    }
}
