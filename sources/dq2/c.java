package dq2;

import com.tencent.mm.plugin.fingerprint.FingerPrintAuth;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.f1;
import com.tencent.rtmp.TXLiveConstants;
import cq2.d2;
import cq2.n0;
import org.json.JSONException;
import org.json.JSONObject;
import vn.w0;

/* loaded from: classes10.dex */
public class c {

    /* renamed from: a */
    public int f215465a = -1;

    /* renamed from: b */
    public int f215466b = 0;

    /* renamed from: c */
    public String f215467c;

    /* renamed from: d */
    public String f215468d;

    /* renamed from: e */
    public String f215469e;

    /* renamed from: f */
    public String f215470f;

    public static c a(String str, int i16, int i17, int i18, int i19) {
        c cVar = new c();
        cVar.f215465a = i16;
        cVar.f215466b = i17;
        cVar.f215467c = FingerPrintAuth.genPayFPEncrypt(n0.a(a3.f181960a), n0.b(), w0.k(), String.valueOf(i17), f1.a(), str, w0.m());
        cVar.f215468d = FingerPrintAuth.genOpenFPSign(n0.a(a3.f181960a), n0.b(), w0.k(), cVar.f215467c);
        return cVar;
    }

    public static c b(ld5.a aVar) throws JSONException {
        c cVar = new c();
        boolean zA = aVar.a();
        d2 d2Var = d2.IML;
        if (zA) {
            gd5.s sVar = (gd5.s) aVar.f297893c;
            if (sVar != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("json", sVar.f237640j);
                    jSONObject.put("signature", sVar.f237641k);
                    String str = sVar.f237640j;
                    cVar.f215469e = str;
                    String str2 = sVar.f237641k;
                    cVar.f215470f = str2;
                    d2Var.f205295g = sVar;
                    cVar.f215465a = 0;
                    m2.j("MicroMsg.BiometricPayAuthenticationResult", "soter authen result: %s, sign: %s", str, str2);
                } catch (JSONException e16) {
                    m2.n("MicroMsg.BiometricPayAuthenticationResult", e16, "", new Object[0]);
                    cVar.f215465a = 3000;
                }
            } else {
                m2.e("MicroMsg.BiometricPayAuthenticationResult", "signature result is null", null);
                cVar.f215465a = 3000;
            }
        } else {
            int i16 = aVar.f237616a;
            if (i16 == 1007 || i16 == 1027 || i16 == 1018) {
                m2.j("MicroMsg.BiometricPayAuthenticationResult", "init error, maybe key invalid. remove former key and give suggestion", null);
                cVar.f215465a = TXLiveConstants.PLAY_EVT_PLAY_LOADING;
                d2Var.f205294f = true;
            } else if (i16 == 1021 || i16 == 1022) {
                m2.j("MicroMsg.BiometricPayAuthenticationResult", "too many trial", null);
                cVar.f215465a = 10308;
            } else if (i16 == 1020) {
                m2.j("MicroMsg.BiometricPayAuthenticationResult", "user cancelled", null);
                cVar.f215465a = 2000;
            } else if (i16 == 1023) {
                m2.e("MicroMsg.BiometricPayAuthenticationResult", "add authenticate task failed", null);
                cVar.f215465a = TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION;
            } else if (i16 == 1029) {
                m2.e("MicroMsg.BiometricPayAuthenticationResult", "clicked negative button", null);
                cVar.f215465a = TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC;
            } else {
                cVar.f215465a = TXLiveConstants.PLAY_EVT_PLAY_PROGRESS;
            }
        }
        return cVar;
    }
}
