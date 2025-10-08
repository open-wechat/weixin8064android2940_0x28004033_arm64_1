package nd3;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.ui.r1;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import rg0.j1;
import tq4.lf;
import vn.w0;

/* loaded from: classes10.dex */
public class k extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: t */
    public static final /* synthetic */ int f310300t = 0;

    /* renamed from: d */
    public String f310301d = "";

    /* renamed from: e */
    public String f310302e = "";

    /* renamed from: f */
    public String f310303f = "";

    /* renamed from: g */
    public String f310304g = "";

    /* renamed from: h */
    public String f310305h = "";

    /* renamed from: i */
    public String f310306i = "";

    /* renamed from: m */
    public String f310307m = "";

    /* renamed from: n */
    public int f310308n = 0;

    /* renamed from: o */
    public String f310309o = "";

    /* renamed from: p */
    public String f310310p = "";

    /* renamed from: q */
    public String f310311q = "";

    /* renamed from: r */
    public final int f310312r;

    /* renamed from: s */
    public final int f310313s;

    public k(Bankcard bankcard, String str, int i16) {
        this.f310313s = 20000;
        String strK = w0.k();
        String str2 = (String) vn.p.a().f384884a.get(256);
        if (!x8.K0(str2) && str2.equals(strK)) {
            g0.INSTANCE.y(965, 48);
        }
        m2.j("MicroMsg.NetSceneTenpayWxOfflineCreate", "old id: %s, new id: %s", str2, strK);
        HashMap map = new HashMap();
        map.put("passwd", str);
        map.put(TPDownloadProxyEnum.USER_DEVICE_ID, strK);
        map.put("weixin_ver", "0x" + Integer.toHexString(lf.f366626g));
        map.put("bind_serialno", bankcard.field_bindSerial);
        map.put("bank_type", bankcard.field_bankcardType);
        map.put("card_tail", bankcard.field_bankcardTail);
        map.put("open_limitfee", "" + i16);
        this.f310313s = i16;
        String strA = z2.a(z2.a(r1.F()) + z2.b(w0.k().getBytes()));
        map.put("user_id", strA);
        String strB = com.tencent.mm.wallet_core.model.g.c().b(strA, com.tencent.mm.wallet_core.b.a().f() ? 1 : 0);
        m2.j("MicroMsg.NetSceneTenpayWxOfflineCreate", "crt_csr %s %s", strB, Boolean.valueOf(com.tencent.mm.wallet_core.b.a().f()));
        if (x8.K0(strB)) {
            m2.s("MicroMsg.NetSceneTenpayWxOfflineCreate", "crt_csr is null!!! errorcode: %s", Integer.valueOf(com.tencent.mm.wallet_core.model.g.c().d()));
        }
        map.put("crt_csr", strB);
        map.put("type", "3");
        map.put("version_number", "3");
        pd3.l.l();
        this.f310312r = 1;
        map.put("is_new_authcodes", "1");
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 565;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 46;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/offlinecreate";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f310302e = jSONObject.optString("crt_crt");
            this.f310301d = jSONObject.optString("cn");
            this.f310303f = jSONObject.optString("token");
            this.f310304g = jSONObject.optString("valid_end");
            this.f310305h = jSONObject.optString("encrypt_str");
            this.f310306i = jSONObject.optString("deviceid");
            if (com.tencent.mm.wallet_core.model.g.c().e(this.f310301d, this.f310302e)) {
                m2.j("MicroMsg.NetSceneTenpayWxOfflineCreate", "importCert crt_crt success", null);
            } else {
                m2.e("MicroMsg.NetSceneTenpayWxOfflineCreate", "importCert crt_crt fail", null);
            }
            this.f310307m = jSONObject.optString("token_v2");
            this.f310308n = jSONObject.optInt("algorithm_type");
            this.f310309o = jSONObject.optString("card_list");
            this.f310310p = jSONObject.optString("key_list");
            this.f310311q = jSONObject.optString("token_pin");
            String strOptString = jSONObject.optString("notice_url");
            String strOptString2 = jSONObject.optString("auth_codes");
            int iOptInt = jSONObject.optInt("update_interval");
            String strOptString3 = jSONObject.optString("code_ver");
            int iOptInt2 = jSONObject.optInt("cipher_type", 0);
            com.tencent.mm.plugin.offline.c0.da().Ba(196617, this.f310301d);
            com.tencent.mm.plugin.offline.c0.da().Ba(196626, this.f310304g);
            com.tencent.mm.plugin.offline.c0.da().Ba(196627, this.f310305h);
            com.tencent.mm.plugin.offline.c0.da().Ba(196628, this.f310306i);
            com.tencent.mm.plugin.offline.c0.da().Ba(196630, "1");
            com.tencent.mm.plugin.offline.c0.da().Ba(196632, "" + (System.currentTimeMillis() / 1000));
            pd3.l.t(this.f310303f, this.f310307m, this.f310309o, this.f310310p, this.f310312r == 1 ? 2 : 1);
            int i17 = this.f310308n;
            com.tencent.mm.plugin.offline.c0.da().Ba(196644, "" + i17);
            com.tencent.mm.plugin.offline.c0.da().Ba(196647, this.f310311q);
            com.tencent.mm.plugin.offline.c0.da().Ba(196616, strOptString);
            com.tencent.mm.wallet_core.model.g.c().a(com.tencent.mm.plugin.offline.c0.da().ma(196617));
            boolean zH = com.tencent.mm.wallet_core.model.g.c().h(this.f310301d, strOptString2, iOptInt2 == 1);
            m2.j("MicroMsg.NetSceneTenpayWxOfflineCreate", "offlinecreate isOk %s cn: %s", Boolean.valueOf(zH), this.f310301d);
            if (zH) {
                m2.j("MicroMsg.NetSceneTenpayWxOfflineCreate", "CertUtil.getInstance().setTokens success!", null);
            } else {
                m2.e("MicroMsg.NetSceneTenpayWxOfflineCreate", "CertUtil.getInstance().setTokens failed!", null);
                m2.e("MicroMsg.NetSceneTenpayWxOfflineCreate", "WalletOfflineEntranceUI CertUtil.getInstance().getLastError():" + com.tencent.mm.wallet_core.model.g.c().d(), null);
            }
            com.tencent.mm.plugin.offline.c0.da().Ba(196649, "" + iOptInt);
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_OFFLINE_IEMI_STRING_SYNC, "" + w0.g(true));
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_OFFLINE_CODE_VER_STRING, strOptString3);
            j1.u().d().x(y2.USERINFO_KINDAOFFLINE_CERTTYPE_INT_SYNC, 1);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd2(com.tencent.mm.wallet_core.model.o oVar, JSONObject jSONObject) {
        com.tencent.mm.wallet_core.model.g gVarC = com.tencent.mm.wallet_core.model.g.c();
        synchronized (gVarC) {
            gVarC.f200541a = false;
        }
    }

    @Override // com.tencent.mm.wallet_core.model.d1, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.plugin.offline.c0.da().Ba(196630, "0");
        }
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(135);
        iDKey.SetValue(1L);
        iDKey.SetKey(11);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(135);
        iDKey2.SetValue(1L);
        if (i18 == 0 && i18 == 0) {
            iDKey2.SetKey(9);
        } else {
            iDKey2.SetKey(10);
        }
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        g0.INSTANCE.j(arrayList, true, false);
    }
}
