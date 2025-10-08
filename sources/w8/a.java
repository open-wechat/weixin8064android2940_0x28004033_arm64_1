package w8;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes8.dex */
public final class a implements h9.k {

    /* renamed from: a, reason: collision with root package name */
    public final h9.k f389615a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f389616b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f389617c;

    /* renamed from: d, reason: collision with root package name */
    public CipherInputStream f389618d;

    public a(h9.k kVar, byte[] bArr, byte[] bArr2) {
        this.f389615a = kVar;
        this.f389616b = bArr;
        this.f389617c = bArr2;
    }

    @Override // h9.k
    public int a(byte[] bArr, int i16, int i17) throws IOException {
        j9.a.d(this.f389618d != null);
        int i18 = this.f389618d.read(bArr, i16, i17);
        if (i18 < 0) {
            return -1;
        }
        return i18;
    }

    @Override // h9.k
    public long b(h9.n nVar) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f389616b, "AES"), new IvParameterSpec(this.f389617c));
                this.f389618d = new CipherInputStream(new h9.m(this.f389615a, nVar), cipher);
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e16) {
                throw new RuntimeException(e16);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e17) {
            throw new RuntimeException(e17);
        }
    }

    @Override // h9.k
    public void close() {
        this.f389618d = null;
        this.f389615a.close();
    }

    @Override // h9.k
    public Uri getUri() {
        return this.f389615a.getUri();
    }
}
