package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import tq4.lf;

/* loaded from: classes10.dex */
public class t0 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public final int f200631d;

    /* renamed from: e */
    public final i f200632e;

    /* renamed from: f */
    public final boolean f200633f;

    /* renamed from: g */
    public final s0 f200634g;

    public t0(String str, int i16, String str2, i iVar) {
        this.f200631d = 0;
        this.f200632e = i.DigitalCertEncryptTypeRSA;
        this.f200633f = true;
        this.f200634g = null;
        HashMap map = new HashMap();
        Map<String, String> map2 = new HashMap<>();
        this.f200631d = 1;
        this.f200632e = iVar;
        baseRequset(map);
        map.put("type", eo.r0.a("1"));
        map.put("id_no", eo.r0.a(str));
        map.put("id_type", eo.r0.a(i16 + ""));
        map.put("cert_encrypt_type", eo.r0.a(iVar.ordinal() + ""));
        setRequestData(map);
        setWXRequestData(map2);
    }

    public final void baseRequset(Map map) {
        String strG;
        rg0.j1.i();
        String strA = rj.v.a(rg0.j1.b().h());
        String strG2 = vn.w0.g(false);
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
        i iVar = this.f200632e;
        int iOrdinal = iVar.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            strG = j.b().g("WeChatPay", string, iVar, 0);
        } else {
            String strA4 = z2.a(strA + strA2 + new String(bArr));
            com.tencent.mm.wallet_core.b.a().getClass();
            m2.j("MicroMsg.TenPaySdkAbTest", "isCertOpen2048 %s", Boolean.TRUE);
            strG = j.b().g("WeChatPay", strA4, iVar, 1);
        }
        m2.j("MicroMsg.NetSceneGendigitalcert", "salt ".concat(new String(bArr)), null);
        m2.j("MicroMsg.NetSceneGendigitalcert", "crt_csr: %s", strG);
        try {
            map.put("sn_salt", eo.r0.a(str));
            map.put("crt_csr", eo.r0.a(strG));
            map.put("crt_device_id", strA2);
            int i18 = lf.f366620a;
            map.put("device_os", vn.q.f384892a);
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

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/gendigitalcert";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public boolean isBlock() {
        return this.f200633f;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneGendigitalcert", "errCode %d errMsg %s", Integer.valueOf(i16), str);
        try {
            String strOptString = jSONObject.optString("crt_crt");
            String strOptString2 = jSONObject.optString("crt_no");
            i iVar = i.values()[jSONObject.optInt("cert_encrypt_type")];
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(414L, 0L, 1L, true);
            if (j.b().d(strOptString2, strOptString, iVar)) {
                g0Var.idkeyStat(414L, 1L, 1L, true);
                m2.j("MicroMsg.NetSceneGendigitalcert", "importCert crt_crt success", null);
                p1.e(strOptString2, iVar);
            } else {
                g0Var.idkeyStat(414L, 2L, 1L, true);
                m2.e("MicroMsg.NetSceneGendigitalcert", "importCert crt_crt fail", null);
            }
            int i17 = this.f200631d;
            if (i17 == 1) {
                g0Var.c(13731, 3);
            } else if (i17 == 2) {
                g0Var.c(13731, 7);
            }
            m2.j("MicroMsg.NetSceneGendigitalcert", "_crt_crt %s _crt_no %s", z2.a(strOptString), strOptString2);
        } catch (Exception e16) {
            m2.n("MicroMsg.NetSceneGendigitalcert", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd2(o oVar, JSONObject jSONObject) {
        j jVarB = j.b();
        synchronized (jVarB) {
            jVarB.f200562a = false;
        }
        if (oVar.f200596b != 0) {
            int i16 = this.f200631d;
            if (i16 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13731, 4);
            } else if (i16 == 2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13731, 8);
            }
        }
        s0 s0Var = this.f200634g;
        if (s0Var != null) {
            if (!this.f200633f) {
                s0Var.a(this, true);
            } else if (oVar.f200596b == 0) {
                s0Var.a(this, true);
            }
        }
    }

    public t0(String str, String str2, s0 s0Var, boolean z16, i iVar) {
        this.f200631d = 0;
        this.f200632e = i.DigitalCertEncryptTypeRSA;
        this.f200633f = true;
        this.f200634g = null;
        HashMap map = new HashMap();
        Map<String, String> map2 = new HashMap<>();
        this.f200633f = z16;
        this.f200631d = 2;
        this.f200632e = iVar;
        baseRequset(map);
        map.put("type", eo.r0.a("2"));
        map.put("crt_sms", eo.r0.a(str));
        map.put("reqkey", eo.r0.a(str2));
        map.put("cert_encrypt_type", eo.r0.a(iVar.ordinal() + ""));
        this.f200634g = s0Var;
        setRequestData(map);
        setWXRequestData(map2);
    }

    public t0(String str, String str2, String str3, s0 s0Var, boolean z16) {
        this.f200631d = 0;
        this.f200632e = i.DigitalCertEncryptTypeRSA;
        this.f200633f = true;
        this.f200634g = null;
        HashMap map = new HashMap();
        Map<String, String> map2 = new HashMap<>();
        this.f200631d = 4;
        this.f200634g = s0Var;
        this.f200633f = z16;
        baseRequset(map);
        map.put("type", eo.r0.a("4"));
        map.put("id_type", eo.r0.a(str));
        map.put("cre_tail", eo.r0.a(str2));
        map.put("reqkey", eo.r0.a(str3));
        setRequestData(map);
        setWXRequestData(map2);
    }
}
