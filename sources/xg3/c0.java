package xg3;

import android.util.Base64;
import com.qq.taf.jce.HexUtil;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes8.dex */
public class c0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f423412d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f423413e;

    /* renamed from: f */
    public final String f423414f;

    /* renamed from: g */
    public final String f423415g;

    /* renamed from: h */
    public final String f423416h;

    public c0(int i16, String str, String str2, String str3, String str4) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        String strEncodeToString;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 586;
        this.f423414f = str;
        this.f423415g = str2;
        this.f423416h = str3;
        e eVar = new e();
        eVar.f423424d = i16;
        if (!x8.K0(str4)) {
            try {
                byte[] bArrHexStr2Bytes = HexUtil.hexStr2Bytes(str3);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArrHexStr2Bytes, "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(1, secretKeySpec, new IvParameterSpec(bArrHexStr2Bytes));
                char[] cArr = z2.f182641a;
                byte[] bytes = z2.b(str4.getBytes()).getBytes(rv.f32703b);
                byte[] bArrDoFinal = cipher.doFinal(bytes);
                HexUtil.bytes2HexStr(bArrHexStr2Bytes);
                HexUtil.bytes2HexStr(bytes);
                HexUtil.bytes2HexStr(bArrDoFinal);
                strEncodeToString = Base64.encodeToString(bArrDoFinal, 2);
            } catch (Exception e16) {
                m2.n("MicroMsg.NetSceneBindXmail", e16, "bind xmail encrypt second pwd error", new Object[0]);
                strEncodeToString = "";
            }
            eVar.f423428h = strEncodeToString;
        }
        eVar.f423426f = str;
        eVar.f423427g = str2;
        lVar.f66574a = eVar;
        lVar.f66575b = new f();
        lVar.f66576c = "/cgi-bin/micromsg-bin/commitbindxmail";
        this.f423412d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f423413e = u0Var;
        return dispatch(sVar, this.f423412d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 586;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f423413e.onSceneEnd(i17, i18, str, this);
    }
}
