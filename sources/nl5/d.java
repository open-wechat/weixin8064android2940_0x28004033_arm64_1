package nl5;

/* loaded from: classes11.dex */
public class d extends m0 {

    /* renamed from: f, reason: collision with root package name */
    public int f312688f = 0;

    public d() {
        this.f312700e = 260;
    }

    public byte[] i(byte[] bArr) {
        int length = bArr.length;
        this.f312688f = length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        b(this.f312700e);
        a(bArr2, this.f312688f);
        g();
        return c();
    }
}
