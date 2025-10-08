package fn3;

import java.util.Arrays;

/* loaded from: classes8.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public Number f232231a;

    /* renamed from: b, reason: collision with root package name */
    public final a f232232b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f232233c;

    public m(Number number, a bankcard_res, byte[] bArr) {
        kotlin.jvm.internal.o.g(bankcard_res, "bankcard_res");
        this.f232231a = number;
        this.f232232b = bankcard_res;
        this.f232233c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.o.b(this.f232231a, mVar.f232231a) && kotlin.jvm.internal.o.b(this.f232232b, mVar.f232232b) && kotlin.jvm.internal.o.b(this.f232233c, mVar.f232233c);
    }

    public int hashCode() {
        Number number = this.f232231a;
        int iHashCode = (((number == null ? 0 : number.hashCode()) * 31) + this.f232232b.hashCode()) * 31;
        byte[] bArr = this.f232233c;
        return iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        return "OcrGetBankCardInfoWechatRegResp(errcode=" + this.f232231a + ", bankcard_res=" + this.f232232b + ", data_encrypt_key=" + Arrays.toString(this.f232233c) + ')';
    }
}
