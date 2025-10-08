package j71;

/* loaded from: classes8.dex */
public class f implements h {
    public boolean a(byte[] bArr) {
        int i16 = g.f278081a;
        boolean zContains = false;
        if (bArr != null && bArr.length > 100) {
            byte[] bArr2 = new byte[100];
            System.arraycopy(bArr, 0, bArr2, 0, 100);
            zContains = new String(bArr2).toLowerCase().replaceAll("\\s", "").contains("<html");
        }
        return !zContains;
    }
}
