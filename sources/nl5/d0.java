package nl5;

/* loaded from: classes11.dex */
public class d0 extends m0 {
    public d0() {
        this.f312700e = 325;
    }

    public byte[] i(byte[] bArr) {
        int length = bArr != null ? bArr.length + 0 : 0;
        byte[] bArr2 = new byte[length];
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 0, length);
        }
        b(this.f312700e);
        a(bArr2, length);
        g();
        return c();
    }
}
