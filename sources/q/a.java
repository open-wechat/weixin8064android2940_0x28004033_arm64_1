package q;

import android.text.TextUtils;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.SocketAddress;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import s.d;
import s.m;
import s.n;

/* loaded from: classes11.dex */
public final class a extends s.c {

    /* renamed from: d, reason: collision with root package name */
    public final d f332023d;

    public a(int i16) {
        super(i16);
        this.f332023d = null;
        this.f332023d = new b();
    }

    @Override // s.c
    public String e(String str, String str2) {
        return c.a.q(str, str2);
    }

    @Override // s.c
    public String f(String str, String str2, n nVar) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        String strA;
        String strC;
        Boolean boolValueOf = Boolean.valueOf(Arrays.asList(b.c.f10506a).contains(str2));
        String str3 = nVar.f351257c;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            strA = "";
        } else {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(str3.getBytes(ProtocolPackage.ServerEncoding), "DES");
                Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
                cipher.init(1, secretKeySpec);
                strA = m.a(cipher.doFinal(str2.getBytes()));
            } catch (Exception unused) {
            }
        }
        int i16 = this.f351238b;
        String str4 = nVar.f351256b;
        if (i16 == 1) {
            strC = c.a.c(strA, str4, "dn=%s&ip=%s&clientip=1&ttl=1&id=%s", boolValueOf.booleanValue());
        } else if (i16 == 2) {
            strC = c.a.c(strA, str4, "dn=%s&ip=%s&clientip=1&ttl=1&id=%s&type=aaaa", boolValueOf.booleanValue());
        } else {
            if (i16 != 3) {
                throw new IllegalStateException("Unexpected value: " + i16);
            }
            strC = c.a.c(strA, str4, "dn=%s&ip=%s&clientip=1&ttl=1&id=%s&type=addrs", boolValueOf.booleanValue());
        }
        return this.f332023d.b(str, strC);
    }

    @Override // s.c
    public SocketAddress g(String str, int i16) {
        return this.f332023d.c(str);
    }

    @Override // s.c
    public String h() {
        return "DesHttp";
    }

    @Override // s.c
    public String i() {
        return "DesHttp(" + this.f351238b + ")";
    }
}
