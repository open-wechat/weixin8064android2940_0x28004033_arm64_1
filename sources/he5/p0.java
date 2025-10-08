package he5;

import java.util.Arrays;

/* loaded from: classes15.dex */
public final class p0 extends m0 {

    /* renamed from: f, reason: collision with root package name */
    public static final p0 f261044f = new p0(0, y.f261054e);

    /* renamed from: e, reason: collision with root package name */
    public final short[] f261045e;

    public p0(int i16, short[] sArr) {
        super(i16);
        this.f261045e = sArr;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return je5.c.e(this.f261045e, ((p0) obj).f261045e);
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof p0) && je5.c.e(this.f261045e, ((p0) obj).f261045e) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return Arrays.hashCode(this.f261045e);
    }
}
