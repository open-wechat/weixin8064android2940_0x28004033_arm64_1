package com.tencent.kinda.framework.module.impl;

import com.tencent.kinda.gen.KGenDigitalCrtReq;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.wallet_core.b;
import com.tencent.mm.wallet_core.model.f1;
import com.tencent.mm.wallet_core.model.i;
import com.tencent.mm.wallet_core.model.j;
import com.tencent.mm.wallet_core.model.p1;
import com.tencent.mm.wallet_core.tenpay.model.o;
import eo.r0;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import rg0.j1;
import rj.v;
import tq4.lf;
import vn.q;
import vn.w0;

/* loaded from: classes10.dex */
public class NetSceneKindaGenDigitalCert extends o {
    private final String TAG = "kinda.NetSceneKindaGenDigitalCert";
    i certEncryptType;

    /* renamed from: com.tencent.kinda.framework.module.impl.NetSceneKindaGenDigitalCert$1 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$mm$wallet_core$model$CertUtilWxNew$DigitalCertEncryptType;

        static {
            int[] iArr = new int[i.values().length];
            $SwitchMap$com$tencent$mm$wallet_core$model$CertUtilWxNew$DigitalCertEncryptType = iArr;
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$mm$wallet_core$model$CertUtilWxNew$DigitalCertEncryptType[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$mm$wallet_core$model$CertUtilWxNew$DigitalCertEncryptType[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public NetSceneKindaGenDigitalCert(KGenDigitalCrtReq kGenDigitalCrtReq) {
        i iVar = i.DigitalCertEncryptTypeRSA;
        this.certEncryptType = iVar;
        HashMap map = new HashMap();
        Map<String, String> map2 = new HashMap<>();
        int certEncryptType = kGenDigitalCrtReq.getCertEncryptType();
        m2.j("kinda.NetSceneKindaGenDigitalCert", "encrypt type: %d", Integer.valueOf(certEncryptType));
        if (certEncryptType < 0 || certEncryptType > 2) {
            this.certEncryptType = iVar;
        } else {
            this.certEncryptType = i.values()[certEncryptType];
        }
        map.put("cert_encrypt_type", r0.a(this.certEncryptType.ordinal() + ""));
        baseRequset(map);
        int i16 = kGenDigitalCrtReq.mType;
        if (i16 == 1) {
            map.put("type", r0.a("1"));
            map.put("id_no", r0.a(kGenDigitalCrtReq.getIdNo()));
            map.put("id_type", r0.a(kGenDigitalCrtReq.getIdType() + ""));
        } else if (i16 == 2) {
            map.put("type", r0.a("2"));
            map.put("crt_sms", r0.a(kGenDigitalCrtReq.getVerifyCode()));
            map.put("reqkey", r0.a(kGenDigitalCrtReq.getReqKey()));
        } else if (i16 == 3) {
            map.put("type", r0.a("3"));
            map.put("crt_token", r0.a(kGenDigitalCrtReq.getToken()));
        } else if (i16 == 4) {
            map.put("type", r0.a("4"));
            map.put("id_type", r0.a(kGenDigitalCrtReq.getIdType() + ""));
            map.put("cre_tail", r0.a(kGenDigitalCrtReq.getCreTail()));
            map.put("reqkey", r0.a(kGenDigitalCrtReq.getReqKey()));
        } else if (i16 == 5) {
            map.put("type", r0.a("5"));
            map.put("reqkey", r0.a(kGenDigitalCrtReq.getReqKey()));
        } else {
            m2.e("kinda.NetSceneKindaGenDigitalCert", "KGenDigitalCrtReq.mType is illeagl.", null);
        }
        setRequestData(map);
        setWXRequestData(map2);
    }

    private void baseRequset(Map<String, String> map) {
        String strG;
        j1.i();
        String strA = v.a(j1.b().h());
        String strG2 = w0.g(false);
        byte[] bArr = new byte[16];
        byte[] bytes = f1.a().getBytes();
        if (bytes == null || bytes.length <= 0) {
            bytes = ("" + System.currentTimeMillis()).getBytes();
        }
        int i16 = 0;
        int i17 = 0;
        do {
            bArr[i17] = bytes[i16];
            i17++;
            i16++;
            if (i16 >= bytes.length) {
                i16 = 0;
            }
        } while (i17 < 16);
        String str = new String(bArr);
        String strA2 = z2.a(strA + strG2);
        String strA3 = z2.a(strA + strG2 + bArr);
        StringBuilder sb6 = new StringBuilder("SN=");
        sb6.append(strA3);
        String string = sb6.toString();
        int iOrdinal = this.certEncryptType.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            strG = j.b().g("WeChatPay", string, this.certEncryptType, 0);
        } else {
            String strA4 = z2.a(strA + strA2 + new String(bArr));
            b.a().getClass();
            m2.j("MicroMsg.TenPaySdkAbTest", "isCertOpen2048 %s", Boolean.TRUE);
            strG = j.b().g("WeChatPay", strA4, this.certEncryptType, 1);
        }
        m2.j("kinda.NetSceneKindaGenDigitalCert", "salt ".concat(new String(bArr)), null);
        m2.j("kinda.NetSceneKindaGenDigitalCert", "crt_csr: %s", strG);
        try {
            map.put("sn_salt", r0.a(str));
            map.put("crt_csr", r0.a(strG));
            map.put("crt_device_id", strA2);
            int i18 = lf.f366620a;
            map.put("device_os", q.f384892a);
            map.put("device_name", lf.f366624e);
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1580;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1580;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o, com.tencent.mm.modelbase.n1
    public int getType() {
        return 1580;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/gendigitalcert";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd2(com.tencent.mm.wallet_core.model.o oVar, JSONObject jSONObject) {
        m2.j("kinda.NetSceneKindaGenDigitalCert", "errCode %d errMsg %s", Integer.valueOf(oVar.f200596b), oVar.f200597c);
        try {
            String strOptString = jSONObject.optString("crt_crt");
            String strOptString2 = jSONObject.optString("crt_no");
            i iVar = i.values()[jSONObject.optInt("cert_encrypt_type")];
            if (oVar.f200596b != 0) {
                j jVarB = j.b();
                synchronized (jVarB) {
                    jVarB.f200562a = false;
                }
                m2.e("kinda.NetSceneKindaGenDigitalCert", " importCert crt_crt was not executed because of cgi resp error", null);
            } else if (j.b().d(strOptString2, strOptString, iVar)) {
                m2.j("kinda.NetSceneKindaGenDigitalCert", "importCert crt_crt success", null);
                p1.e(strOptString2, iVar);
            } else {
                m2.e("kinda.NetSceneKindaGenDigitalCert", "importCert crt_crt fail", null);
            }
            m2.j("kinda.NetSceneKindaGenDigitalCert", "_crt_crt %s _crt_no %s", z2.a(strOptString), strOptString2);
        } catch (Exception e16) {
            m2.n("kinda.NetSceneKindaGenDigitalCert", e16, "", new Object[0]);
        }
    }
}
