package t11;

import android.util.Base64;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.o;
import uc.f;
import wk5.n0;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a */
    public static final a f360227a = new a();

    public final String a(String appId, int i16) throws NoSuchAlgorithmException {
        String element;
        String strEncodeToString;
        o.g(appId, "appId");
        nh5.a.g(null, a3.q());
        ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) f.a(vd.a.class))).getClass();
        b bVar = (b) h9.Ma(b.class);
        if (bVar == null) {
            return "";
        }
        synchronized (bVar) {
            nh5.a.g(null, a3.q());
            c cVar = new c();
            cVar.field_appId = appId;
            bVar.get(cVar, "appId");
            element = cVar.field_securityKeySalt;
            if (element == null || element.length() == 0) {
                element = Base64.encodeToString(bVar.x0(64), 0);
                c cVar2 = new c();
                cVar2.field_appId = appId;
                cVar2.field_securityKeySalt = element;
                bVar.insert(cVar2);
                m2.j("MicroMsg.SecretMMKVStorage.AppBrandStorageSecurityInfoDB", "generate security key salt and insert into db", null);
                o.f(element, "element");
            } else {
                m2.j("MicroMsg.SecretMMKVStorage.AppBrandStorageSecurityInfoDB", "use securityKeySalt db cache", null);
                o.f(element, "element");
            }
        }
        byte[] bytes = (appId + i16 + element).getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes);
            strEncodeToString = Base64.encodeToString(messageDigest.digest(), 0);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "";
        }
        if (strEncodeToString == null || n0.K(strEncodeToString)) {
            m2.j("MicroMsg.SecretMMKVStorage.AppBrandStorageSecretKeyManager", "gen secret key fail, use default instead", null);
            byte[] bArr = new byte[32];
            byte[] bytes2 = "1d3ac09f244e11bc134df5ec87f44e41fcc820ec2238244b8d183fa1cd7a6743".getBytes(wk5.c.f393260a);
            o.f(bytes2, "getBytes(...)");
            for (int i17 = 0; i17 < 32; i17++) {
                int i18 = i17 * 2;
                byte b16 = bytes2[i18];
                byte b17 = bytes2[i18 + 1];
                Charset charset = wk5.c.f393260a;
                bArr[i17] = (byte) (((char) Byte.decode("0x".concat(new String(new byte[]{b17}, charset))).byteValue()) ^ ((char) (((char) Byte.decode("0x".concat(new String(new byte[]{b16}, charset))).byteValue()) << 4)));
            }
            strEncodeToString = Base64.encodeToString(bArr, 0);
        }
        o.f(strEncodeToString, "let(...)");
        return strEncodeToString;
    }
}
