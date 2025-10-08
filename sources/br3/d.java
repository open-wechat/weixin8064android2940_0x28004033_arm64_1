package br3;

/* loaded from: classes11.dex */
public class d implements k {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f17510a;

    public d(e eVar, int i16, int i17) {
        eVar.e(i16);
        byte[] bArr = new byte[i17];
        this.f17510a = bArr;
        int iA = eVar.a(bArr);
        if (iA != i17) {
            throw new g("Error reading string table (read " + iA + "bytes, expected to read " + i17 + "bytes).");
        }
        int i18 = 0;
        while (true) {
            byte[] bArr2 = this.f17510a;
            if (i18 >= bArr2.length) {
                return;
            }
            byte b16 = bArr2[i18];
            i18++;
        }
    }
}
