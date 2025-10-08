package ji5;

import java.util.Iterator;

/* loaded from: classes10.dex */
public abstract class l implements Iterable, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final long f280350d;

    /* renamed from: e, reason: collision with root package name */
    public final long f280351e;

    /* renamed from: f, reason: collision with root package name */
    public final long f280352f;

    public l(long j16, long j17, long j18) {
        if (j18 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j18 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.f280350d = j16;
        this.f280351e = xh5.b.b(j16, j17, j18);
        this.f280352f = j18;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new m(this.f280350d, this.f280351e, this.f280352f);
    }
}
