package fn3;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tenpay.ndk.WxSmCryptoUtil;
import java.nio.charset.Charset;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.nc;

/* loaded from: classes8.dex */
public final class i implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f232221a;

    public i(k kVar) {
        this.f232221a = kVar;
    }

    public void a(String str, Object obj, int i16, JSONObject jSONObject, Map map, Map map2) throws JSONException {
        boolean zB = kotlin.jvm.internal.o.b("ok", str);
        boolean z16 = true;
        k kVar = this.f232221a;
        if (!zB || i16 != 200 || obj == null) {
            m2.e(kVar.f232222a, "connect failed statusCode:%d,error:%s", Integer.valueOf(i16), obj);
            ((gn3.a) kVar.f232227f).a(1, i16, "");
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(obj.toString());
            int i17 = jSONObject2.getInt("errcode");
            kVar.f232226e.f232231a = Integer.valueOf(i17);
            if (i17 != 0) {
                m2.e(kVar.f232222a, "JSON MISSMatch obj: errcode", null);
                ((gn3.a) kVar.f232227f).a(1, i17, "");
                return;
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("data");
            kotlin.jvm.internal.o.f(jSONObject3, "getJSONObject(...)");
            kVar.f232224c = jSONObject3;
            try {
                kVar.f232226e.f232233c = WxSmCryptoUtil.getInstance().sm2DecryptWithMode(Base64.decode(kVar.f232224c.getString("data_encrypt_key"), 0), kVar.f232223b[0], WxSmCryptoUtil.SM2CipherMode.SM2CipherMode_C1C3C2_ASN1);
                if (x8.M0(kVar.f232226e.f232233c)) {
                    m2.e(kVar.f232222a, "SM4 Encrypt Key get failed", null);
                    ((gn3.a) kVar.f232227f).a(5, 10006, "");
                    return;
                }
                m2.j(kVar.f232222a, "SM4 Encrypt Key get success " + kVar.f232226e.f232233c, null);
                JSONObject jSONObject4 = kVar.f232224c.getJSONObject("bankcard_res");
                kotlin.jvm.internal.o.f(jSONObject4, "getJSONObject(...)");
                kVar.f232225d = jSONObject4;
                kVar.f232226e.f232232b.f232212e = Integer.valueOf(kVar.f232225d.getInt("key_seq"));
                String string = kVar.f232225d.getString("aad");
                kotlin.jvm.internal.o.f(string, "getString(...)");
                a aVar = kVar.f232226e.f232232b;
                Charset charset = wk5.c.f393260a;
                byte[] bytes = string.getBytes(charset);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                aVar.f232211d = bytes;
                String string2 = kVar.f232225d.getString("tag");
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                kVar.f232226e.f232232b.f232209b = Base64.decode(string2, 0);
                String string3 = kVar.f232225d.getString("iv");
                a aVar2 = kVar.f232226e.f232232b;
                kotlin.jvm.internal.o.d(string3);
                byte[] bytes2 = string3.getBytes(charset);
                kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                aVar2.f232210c = bytes2;
                m2.j(kVar.f232222a, "SM4 Encrypt Param aad " + kVar.f232226e.f232232b.f232211d + ",tag " + kVar.f232226e.f232232b.f232209b + ",iv " + kVar.f232226e.f232232b.f232210c, null);
                kVar.f232226e.f232232b.f232208a = Base64.decode(kVar.f232225d.getString("cipher_text"), 0);
                if (x8.M0(kVar.f232226e.f232232b.f232208a)) {
                    m2.e(kVar.f232222a, "Decode Base64 get failed", null);
                    ((gn3.a) kVar.f232227f).a(5, 10006, "");
                    return;
                }
                a aVar3 = kVar.f232226e.f232232b;
                WxSmCryptoUtil wxSmCryptoUtil = WxSmCryptoUtil.getInstance();
                m mVar = kVar.f232226e;
                a aVar4 = mVar.f232232b;
                aVar3.f232208a = wxSmCryptoUtil.sm4GcmDecrypt(aVar4.f232208a, aVar4.f232209b, mVar.f232233c, aVar4.f232210c, aVar4.f232211d);
                if (x8.M0(kVar.f232226e.f232232b.f232208a)) {
                    m2.e(kVar.f232222a, "SM4 GCM Decode Failed", null);
                    ((gn3.a) kVar.f232227f).a(5, 10006, "");
                    return;
                }
                m2.j(kVar.f232222a, "SM4 GCM Decode OCR Data Success " + kVar.f232226e.f232232b.f232208a, null);
                nc ncVar = new nc();
                ncVar.parseFrom(kVar.f232226e.f232232b.f232208a);
                String str2 = ncVar.f405569e.f401720d;
                if (str2 != null && str2.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    m2.e(kVar.f232222a, "Protobuf Decode Failed", null);
                    ((gn3.a) kVar.f232227f).a(5, 10006, "");
                } else {
                    j jVar = kVar.f232227f;
                    String text = ncVar.f405569e.f401720d;
                    kotlin.jvm.internal.o.f(text, "text");
                    ((gn3.a) jVar).a(0, 0, text);
                }
            } catch (JSONException e16) {
                m2.e(kVar.f232222a, "JSON MISSMatch obj: %s", e16.getMessage());
                ((gn3.a) kVar.f232227f).a(1, 10005, "");
            }
        } catch (JSONException unused) {
            m2.e(kVar.f232222a, "JSON MISSMatch obj: errcode", null);
            ((gn3.a) kVar.f232227f).a(1, 10005, "");
        }
    }
}
