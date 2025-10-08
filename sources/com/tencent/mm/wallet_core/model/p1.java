package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tenpay.ndk.CertUtil;
import com.tenpay.ndk.WxSmCertUtil;
import java.util.Iterator;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class p1 {

    /* renamed from: h */
    public static p1 f200618h;

    /* renamed from: a */
    public int f200619a = 0;

    /* renamed from: b */
    public String f200620b = "";

    /* renamed from: c */
    public String f200621c = "";

    /* renamed from: d */
    public String f200622d = "";

    /* renamed from: e */
    public String f200623e = "";

    /* renamed from: f */
    public i f200624f = i.DigitalCertEncryptTypeRSA;

    /* renamed from: g */
    public Vector f200625g = new Vector();

    public static String b() {
        rg0.j1.i();
        return (String) rg0.j1.u().d().m(y2.USERINFO_WALLETDIGITAL_CERT_NO_STRING_SYNC, "");
    }

    public static p1 c() {
        if (f200618h == null) {
            f200618h = new p1();
        }
        return f200618h;
    }

    public static void e(String str, i iVar) {
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_WALLETDIGITAL_CERT_NO_STRING_SYNC, str);
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_WALLETDIGITAL_CERT_ENCRYPT_TYPE_INT_SYNC, Integer.valueOf(iVar.ordinal()));
    }

    public void a(String str) {
        if (x8.K0(str)) {
            return;
        }
        if (str.equals(b())) {
            this.f200619a = 0;
            rg0.j1.i();
            rg0.j1.u().d().x(y2.USERINFO_WALLETDIGITAL_CERT_NO_STRING_SYNC, "");
            m2.j("MicroMsg.WalletDigCertManager", "clean token %s  stack %s ", str, c4.b(true));
            j.b().getClass();
            if (!x8.K0(str)) {
                c4.b(true);
                if (CertUtil.getInstance().isCertExist(str)) {
                    CertUtil.getInstance().clearCert(str);
                } else if (WxSmCertUtil.getInstance().hasCert(str)) {
                    WxSmCertUtil.getInstance().clearCert(str);
                }
            }
        }
        Iterator it = this.f200625g.iterator();
        while (it.hasNext()) {
            o1 o1Var = (o1) it.next();
            if (x8.D0(str, o1Var.f200603c)) {
                this.f200625g.remove(o1Var);
                return;
            }
        }
    }

    public void d(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cert_info");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        this.f200625g = new Vector();
        int iOptInt = jSONObjectOptJSONObject.optInt("show_crt_info");
        this.f200619a = jSONObjectOptJSONObject.optInt("is_crt_install");
        this.f200623e = jSONObjectOptJSONObject.optString("crt_item_logo_url");
        this.f200620b = jSONObjectOptJSONObject.optString("crt_entry_desc");
        this.f200621c = jSONObjectOptJSONObject.optString("crt_entry_title");
        this.f200622d = jSONObjectOptJSONObject.optString("crt_status_name");
        int iOptInt2 = jSONObjectOptJSONObject.optInt("use_cert_encrypt_type");
        m2.j("NetSceneKindaGenDigitalCert", "encrypt type: %d", Integer.valueOf(iOptInt2));
        i iVar = i.DigitalCertEncryptTypeRSA;
        i iVar2 = (iOptInt2 < 0 || iOptInt2 > 2) ? iVar : i.values()[iOptInt2];
        i iVar3 = i.DigitalCertEncryptTypeCa;
        if (iVar2 == iVar3) {
            this.f200624f = iVar3;
        } else {
            i iVar4 = i.DigitalCertEncryptTypeTw;
            if (iVar2 == iVar4) {
                this.f200624f = iVar4;
            } else {
                this.f200624f = iVar;
            }
        }
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_WALLETDIGITAL_CERT_SHOW_INT_SYNC, Integer.valueOf(iOptInt));
        String strB = b();
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("crt_list");
        if (jSONArrayOptJSONArray != null) {
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                try {
                    o1 o1Var = new o1(jSONArrayOptJSONArray.getJSONObject(i16));
                    String str = o1Var.f200603c;
                    if (o1Var.f200604d == 0) {
                        this.f200625g.add(o1Var);
                    } else if (x8.K0(strB)) {
                        m2.j("MicroMsg.WalletDigCertManager", "drop crt list no exist local drop: %s", str);
                    } else if (str.equals(strB)) {
                        this.f200625g.add(o1Var);
                    } else {
                        m2.j("MicroMsg.WalletDigCertManager", "drop crt list %s drop: %s", strB, str);
                    }
                } catch (Exception e16) {
                    m2.j("MicroMsg.WalletDigCertManager", "WalletDigCertManager error %s", e16.getMessage());
                }
            }
        }
    }
}
