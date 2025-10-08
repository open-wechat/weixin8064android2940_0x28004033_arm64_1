package fn3;

import java.util.Arrays;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f232208a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f232209b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f232210c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f232211d;

    /* renamed from: e, reason: collision with root package name */
    public Number f232212e;

    public a(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, Number number) {
        this.f232208a = bArr;
        this.f232209b = bArr2;
        this.f232210c = bArr3;
        this.f232211d = bArr4;
        this.f232212e = number;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f232208a, aVar.f232208a) && kotlin.jvm.internal.o.b(this.f232209b, aVar.f232209b) && kotlin.jvm.internal.o.b(this.f232210c, aVar.f232210c) && kotlin.jvm.internal.o.b(this.f232211d, aVar.f232211d) && kotlin.jvm.internal.o.b(this.f232212e, aVar.f232212e);
    }

    public int hashCode() {
        byte[] bArr = this.f232208a;
        int iHashCode = (bArr == null ? 0 : Arrays.hashCode(bArr)) * 31;
        byte[] bArr2 = this.f232209b;
        int iHashCode2 = (iHashCode + (bArr2 == null ? 0 : Arrays.hashCode(bArr2))) * 31;
        byte[] bArr3 = this.f232210c;
        int iHashCode3 = (iHashCode2 + (bArr3 == null ? 0 : Arrays.hashCode(bArr3))) * 31;
        byte[] bArr4 = this.f232211d;
        int iHashCode4 = (iHashCode3 + (bArr4 == null ? 0 : Arrays.hashCode(bArr4))) * 31;
        Number number = this.f232212e;
        return iHashCode4 + (number != null ? number.hashCode() : 0);
    }

    public String toString() {
        return "BankCardOcrEncryptData(cipher_text=" + Arrays.toString(this.f232208a) + ", tag=" + Arrays.toString(this.f232209b) + ", iv=" + Arrays.toString(this.f232210c) + ", aad=" + Arrays.toString(this.f232211d) + ", key_seq=" + this.f232212e + ')';
    }
}
