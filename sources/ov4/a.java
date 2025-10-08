package ov4;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f322688a;

    /* renamed from: b, reason: collision with root package name */
    public final long f322689b;

    /* renamed from: c, reason: collision with root package name */
    public final long f322690c;

    /* renamed from: d, reason: collision with root package name */
    public final long f322691d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f322692e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f322693f;

    /* renamed from: g, reason: collision with root package name */
    public final long f322694g;

    /* renamed from: h, reason: collision with root package name */
    public long f322695h = -1;

    /* renamed from: i, reason: collision with root package name */
    public final String f322696i;

    public a(int i16, long j16, long j17, long j18, byte[] bArr, boolean z16, long j19, boolean z17) {
        this.f322688a = i16;
        this.f322689b = j16;
        this.f322690c = j17;
        this.f322691d = j18;
        byte[] bArr2 = bArr == null ? null : (byte[]) bArr.clone();
        this.f322692e = bArr2;
        this.f322693f = z16;
        this.f322694g = j19;
        String str = z16 ? "UTF8" : "Cp437";
        try {
            this.f322696i = new String(bArr2, str);
        } catch (UnsupportedEncodingException e16) {
            throw new RuntimeException("System doesn't support ".concat(str), e16);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f322690c == aVar.f322690c && this.f322688a == aVar.f322688a && this.f322689b == aVar.f322689b && Arrays.equals(this.f322692e, aVar.f322692e) && this.f322695h == aVar.f322695h && this.f322694g == aVar.f322694g && this.f322693f == aVar.f322693f && this.f322691d == aVar.f322691d;
    }

    public int hashCode() {
        long j16 = this.f322690c;
        int i16 = (((((int) (j16 ^ (j16 >>> 32))) + 31) * 31) + this.f322688a) * 31;
        long j17 = this.f322689b;
        int iHashCode = (((i16 + ((int) (j17 ^ (j17 >>> 32)))) * 31) + Arrays.hashCode(this.f322692e)) * 31;
        long j18 = this.f322695h;
        int i17 = (iHashCode + ((int) (j18 ^ (j18 >>> 32)))) * 31;
        long j19 = this.f322694g;
        int i18 = (((i17 + ((int) (j19 ^ (j19 >>> 32)))) * 31) + (this.f322693f ? 1231 : 1237)) * 31;
        long j26 = this.f322691d;
        return i18 + ((int) ((j26 >>> 32) ^ j26));
    }
}
