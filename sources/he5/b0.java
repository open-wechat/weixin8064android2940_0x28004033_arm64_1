package he5;

import java.util.Arrays;

/* loaded from: classes15.dex */
public final class b0 extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f260949e;

    public b0(int i16, byte[] bArr) {
        super(i16);
        this.f260949e = bArr;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return je5.c.d(this.f260949e, ((b0) obj).f260949e);
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof b0) && je5.c.d(this.f260949e, ((b0) obj).f260949e) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return Arrays.hashCode(this.f260949e);
    }
}
