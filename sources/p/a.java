package p;

import android.text.TextUtils;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.SocketAddress;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import s.m;
import s.n;

/* loaded from: classes11.dex */
public final class a extends s.c {

    /* renamed from: d, reason: collision with root package name */
    public final s.d f323548d;

    public a(int i16) {
        super(i16);
        this.f323548d = null;
        this.f323548d = new b();
    }

    @Override // s.c
    public String e(String str, String str2) {
        return c.a.a(str, str2);
    }

    @Override // s.c
    public String f(String str, String str2, n nVar) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strA;
        String strC;
        String str3 = nVar.f351257c;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            strA = "";
        } else {
            try {
                byte[] bArr = new byte[16];
                new SecureRandom().nextBytes(bArr);
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                cipher.init(1, c.a.r(str3), ivParameterSpec);
                byte[] bArrDoFinal = cipher.doFinal(str2.getBytes(ProtocolPackage.ServerEncoding));
                byte[] bArr2 = new byte[bArrDoFinal.length + 16];
                System.arraycopy(bArr, 0, bArr2, 0, 16);
                System.arraycopy(bArrDoFinal, 0, bArr2, 16, bArrDoFinal.length);
                strA = m.a(bArr2);
            } catch (Exception unused) {
            }
        }
        int i16 = this.f351238b;
        String str4 = nVar.f351256b;
        if (i16 == 1) {
            strC = c.a.c(strA, str4, "dn=%s&ip=%s&clientip=1&ttl=1&id=%s", false);
        } else if (i16 == 2) {
            strC = c.a.c(strA, str4, "dn=%s&ip=%s&clientip=1&ttl=1&id=%s&type=aaaa", false);
        } else {
            if (i16 != 3) {
                throw new IllegalStateException("Unexpected value: " + i16);
            }
            strC = c.a.c(strA, str4, "dn=%s&ip=%s&clientip=1&ttl=1&id=%s&type=addrs", false);
        }
        return this.f323548d.b(str, strC);
    }

    @Override // s.c
    public SocketAddress g(String str, int i16) {
        return this.f323548d.c(str);
    }

    @Override // s.c
    public String h() {
        return "AesHttp";
    }

    @Override // s.c
    public String i() {
        return "AesHttpDns(" + this.f351238b + ")";
    }
}
