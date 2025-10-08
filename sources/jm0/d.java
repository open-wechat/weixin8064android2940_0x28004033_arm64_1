package jm0;

import java.util.Arrays;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f280964a;

    /* renamed from: b, reason: collision with root package name */
    public final long f280965b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f280966c;

    public d(byte[] bArr, long j16, boolean z16) {
        this.f280964a = bArr;
        this.f280965b = j16;
        this.f280966c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f280964a, dVar.f280964a) && this.f280965b == dVar.f280965b && this.f280966c == dVar.f280966c;
    }

    public int hashCode() {
        byte[] bArr = this.f280964a;
        return ((((bArr == null ? 0 : Arrays.hashCode(bArr)) * 31) + Long.hashCode(this.f280965b)) * 31) + Boolean.hashCode(this.f280966c);
    }

    public String toString() {
        return "EncoderData(pcmData=" + Arrays.toString(this.f280964a) + ", pts=" + this.f280965b + ", isLast=" + this.f280966c + ')';
    }
}
