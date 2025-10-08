package ji5;

import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class a implements Iterable, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final char f280331d;

    /* renamed from: e, reason: collision with root package name */
    public final char f280332e;

    /* renamed from: f, reason: collision with root package name */
    public final int f280333f;

    public a(char c16, char c17, int i16) {
        if (i16 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i16 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f280331d = c16;
        this.f280332e = (char) xh5.b.a(c16, c17, i16);
        this.f280333f = i16;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new b(this.f280331d, this.f280332e, this.f280333f);
    }
}
