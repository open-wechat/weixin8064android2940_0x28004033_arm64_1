package g8;

import java.util.Arrays;

/* loaded from: classes15.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f236677a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f236678b;

    /* renamed from: c, reason: collision with root package name */
    public final int f236679c;

    /* renamed from: d, reason: collision with root package name */
    public final int f236680d;

    public n(int i16, byte[] bArr, int i17, int i18) {
        this.f236677a = i16;
        this.f236678b = bArr;
        this.f236679c = i17;
        this.f236680d = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.f236677a == nVar.f236677a && this.f236679c == nVar.f236679c && this.f236680d == nVar.f236680d && Arrays.equals(this.f236678b, nVar.f236678b);
    }

    public int hashCode() {
        return (((((this.f236677a * 31) + Arrays.hashCode(this.f236678b)) * 31) + this.f236679c) * 31) + this.f236680d;
    }
}
