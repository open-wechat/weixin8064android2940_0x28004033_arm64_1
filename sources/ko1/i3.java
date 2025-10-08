package ko1;

import java.util.Arrays;

/* loaded from: classes6.dex */
public final class i3 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f292049a;

    /* renamed from: b, reason: collision with root package name */
    public final int f292050b;

    /* renamed from: c, reason: collision with root package name */
    public final int f292051c;

    public i3(byte[] hash, int i16) {
        kotlin.jvm.internal.o.g(hash, "hash");
        this.f292049a = hash;
        this.f292050b = i16;
        this.f292051c = (hash[3] & 255) | (((i16 + 31) * 31) + ((hash[0] & 255) << 24)) | ((hash[1] & 255) << 16) | ((hash[2] & 255) << 8);
    }

    public boolean equals(Object obj) {
        i3 i3Var = obj instanceof i3 ? (i3) obj : null;
        return i3Var != null && this.f292050b == i3Var.f292050b && Arrays.equals(this.f292049a, i3Var.f292049a);
    }

    public int hashCode() {
        return this.f292051c;
    }
}
