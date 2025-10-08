package nd3;

import android.text.TextUtils;
import com.tencent.mm.autogen.mmdata.rpt.AndroidCertErrorStruct;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tenpay.ndk.CertUtil;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import nt0.z9;
import org.json.JSONObject;
import rg0.j1;
import vn.w0;
import wq4.hg0;

/* loaded from: classes10.dex */
public class l extends h {

    /* renamed from: r */
    public String f310323r;

    /* renamed from: s */
    public int f310324s;

    /* renamed from: t */
    public String f310325t;

    /* renamed from: w */
    public final int f310328w;

    /* renamed from: x */
    public final String f310329x;

    /* renamed from: f */
    public String f310314f = "";

    /* renamed from: g */
    public String f310315g = "";

    /* renamed from: h */
    public String f310316h = "";

    /* renamed from: i */
    public String f310317i = "";

    /* renamed from: m */
    public String f310318m = "";

    /* renamed from: n */
    public int f310319n = 0;

    /* renamed from: o */
    public String f310320o = "";

    /* renamed from: p */
    public String f310321p = "";

    /* renamed from: q */
    public String f310322q = "";

    /* renamed from: u */
    public int f310326u = 0;

    /* renamed from: v */
    public int f310327v = 0;

    public l(String str, int i16, int i17) throws NoSuchAlgorithmException {
        String str2;
        int i18;
        String str3;
        Object[] objArr;
        String strGenUserSig;
        String str4;
        String strG = rj.k.g((System.currentTimeMillis() + "").getBytes());
        this.f310329x = strG;
        boolean z16 = x8.f182599a;
        c4.b(true);
        String strE = pd3.l.e();
        String strMa = com.tencent.mm.plugin.offline.c0.da().ma(196628);
        strMa = TextUtils.isEmpty(strMa) ? w0.k() : strMa;
        if (TextUtils.isEmpty(strE)) {
            str2 = strMa + "&" + str + "&" + (((int) (Math.random() * 1000000.0d)) + 1000000);
        } else {
            str2 = strMa + "&" + str + "&" + (((int) (Math.random() * 1000000.0d)) + 1000000) + "&" + strE;
        }
        HashMap map = new HashMap();
        map.put("token_src", str2);
        String strMa2 = com.tencent.mm.plugin.offline.c0.da().ma(196617);
        switch (i17) {
            case 1:
                i18 = 13;
                break;
            case 2:
                i18 = 14;
                break;
            case 3:
                i18 = 15;
                break;
            case 4:
                i18 = 16;
                break;
            case 5:
                i18 = 17;
                break;
            case 6:
                i18 = 18;
                break;
            case 7:
                i18 = 19;
                break;
            case 8:
                i18 = 20;
                break;
            case 9:
                i18 = 24;
                break;
            case 10:
                i18 = 72;
                break;
            default:
                i18 = 12;
                break;
        }
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(135L, i18, 1L, true);
        AndroidCertErrorStruct androidCertErrorStruct = new AndroidCertErrorStruct();
        androidCertErrorStruct.f52385h = androidCertErrorStruct.b("session2", strG, true);
        androidCertErrorStruct.f52381d = 1L;
        if (com.tencent.mm.wallet_core.model.g.c().g(strMa2)) {
            androidCertErrorStruct.f52382e = 1;
            androidCertErrorStruct.f52383f = com.tencent.mm.wallet_core.model.g.c().d();
            androidCertErrorStruct.k();
            AndroidCertErrorStruct androidCertErrorStruct2 = new AndroidCertErrorStruct();
            androidCertErrorStruct2.f52385h = androidCertErrorStruct2.b("session2", strG, true);
            androidCertErrorStruct2.f52381d = 3L;
            com.tencent.mm.wallet_core.model.g.c().getClass();
            c4.b(true);
            strGenUserSig = CertUtil.getInstance().genUserSig(strMa2, str2);
            if (x8.K0(strGenUserSig)) {
                androidCertErrorStruct2.f52382e = 0;
                androidCertErrorStruct2.f52383f = com.tencent.mm.wallet_core.model.g.c().d();
                androidCertErrorStruct2.k();
            } else {
                androidCertErrorStruct2.f52382e = 1;
                androidCertErrorStruct2.f52383f = com.tencent.mm.wallet_core.model.g.c().d();
                androidCertErrorStruct2.k();
            }
            m2.j("MicroMsg.NetSceneTenpayWxOfflineGetToken", "CertUtil.getInstance().isCertExist(cn) true", null);
            objArr = null;
            str3 = "MicroMsg.NetSceneTenpayWxOfflineGetToken";
        } else {
            m2.e("MicroMsg.NetSceneTenpayWxOfflineGetToken", "NetSceneTenpayWxOfflineGetToken CertUtil.getInstance().getLastError():" + com.tencent.mm.wallet_core.model.g.c().d(), null);
            androidCertErrorStruct.f52382e = 0;
            androidCertErrorStruct.f52383f = (long) com.tencent.mm.wallet_core.model.g.c().d();
            androidCertErrorStruct.k();
            str3 = "MicroMsg.NetSceneTenpayWxOfflineGetToken";
            g0Var.idkeyStat(135L, 6L, 1L, true);
            AndroidCertErrorStruct androidCertErrorStruct3 = new AndroidCertErrorStruct();
            androidCertErrorStruct3.f52385h = androidCertErrorStruct3.b("session2", strG, true);
            androidCertErrorStruct3.f52381d = 2L;
            j1.i();
            String str5 = (String) j1.u().d().m(y2.USERINFO_WALLET_OFFLINE_IEMI_STRING_SYNC, "");
            if (str5 == null || !str5.equals(w0.g(true))) {
                androidCertErrorStruct3.f52382e = 0;
                androidCertErrorStruct3.f52383f = com.tencent.mm.wallet_core.model.g.c().d();
                m2.j(str3, " NetSceneTenpayWxOfflineGetToken iemi is diff between create and getToken", null);
                g0Var.idkeyStat(135L, 5L, 1L, true);
            } else {
                m2.j(str3, " NetSceneTenpayWxOfflineGetToken iemi is same between create and getToken", null);
                androidCertErrorStruct3.f52382e = 1;
                androidCertErrorStruct3.f52383f = com.tencent.mm.wallet_core.model.g.c().d();
            }
            androidCertErrorStruct3.k();
            objArr = null;
            m2.e(str3, " NetSceneTenpayWxOfflineGetToken CertUtil.getInstance().isCertExist return false! cn: " + strMa2, null);
            strGenUserSig = "";
        }
        if (TextUtils.isEmpty(strGenUserSig)) {
            m2.e(str3, " NetSceneTenpayWxOfflineGetToken sign is empty!", objArr);
            g0Var.idkeyStat(135L, 4L, 1L, true);
        } else {
            m2.j(str3, "sign is valid", null);
        }
        map.put("sign", strGenUserSig);
        map.put("cert_no", strMa2);
        int i19 = k.f310300t;
        map.put("type", "3");
        map.put("version_number", "3");
        String strMa3 = com.tencent.mm.plugin.offline.c0.da().ma(196644);
        if (((TextUtils.isEmpty(strMa3) || !pd3.l.j(strMa3)) ? 0 : x8.O(strMa3, 0)) == 2) {
            if (TextUtils.isEmpty(pd3.l.f326659b)) {
                j1.n().f345592b.g(new z9(new pd3.i(), null));
                if (TextUtils.isEmpty(pd3.l.f326659b)) {
                    m2.e("MicroMsg.WalletOfflineUtil", "offline_token_v2 is null", null);
                }
                str4 = pd3.l.f326659b;
            } else {
                str4 = pd3.l.f326659b;
            }
            map.put("last_token", str4);
        } else {
            map.put("last_token", pd3.l.e());
        }
        m2.j(str3, "inOfflineUI: %B", Boolean.valueOf(com.tencent.mm.plugin.offline.c0.f143653m));
        if (i16 == 65281) {
            map.put("fetch_tag", String.valueOf(2));
        } else if (com.tencent.mm.plugin.offline.c0.f143653m) {
            map.put("fetch_tag", String.valueOf(1));
        } else {
            map.put("fetch_tag", String.valueOf(0));
        }
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "" + (i16 == 65281 ? 3 : i16));
        pd3.l.l();
        this.f310328w = 1;
        map.put("is_new_authcodes", "1");
        map.put("code_ver", "" + j1.u().d().m(y2.USERINFO_WALLET_OFFLINE_CODE_VER_STRING, ""));
        setRequestData(map);
    }

    public static hg0 L(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        hg0 hg0Var = new hg0();
        hg0Var.f400772d = jSONObject.optInt("is_need_show", 0);
        hg0Var.f400774f = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
        hg0Var.f400775g = jSONObject.optString("button");
        hg0Var.f400773e = jSONObject.optString("icon");
        j1.u().d().x(y2.USERINFO_WALLET_OFFLINE_ENABLECODEPAGE_STRING_SYNC, jSONObject.toString());
        return hg0Var;
    }

    @Override // nd3.h
    public void K(int i16, String str, String str2) {
        try {
            L(new JSONObject(str2).optJSONObject("enable_code_page"));
        } catch (Exception e16) {
            m2.n("MicroMsg.NetSceneTenpayWxOfflineGetToken", e16, "", new Object[0]);
        }
    }

    public boolean M() {
        m2.j("MicroMsg.NetSceneTenpayWxOfflineGetToken", "do save token", null);
        com.tencent.mm.plugin.offline.c0.da().Ba(196626, this.f310315g);
        com.tencent.mm.plugin.offline.c0.da().Ba(196627, this.f310316h);
        com.tencent.mm.plugin.offline.c0.da().Ba(196628, this.f310317i);
        com.tencent.mm.plugin.offline.c0.da().Ba(196632, "" + (System.currentTimeMillis() / 1000));
        pd3.l.t(this.f310314f, this.f310318m, this.f310320o, this.f310321p, this.f310328w == 1 ? 2 : 1);
        int i16 = this.f310319n;
        com.tencent.mm.plugin.offline.c0.da().Ba(196644, "" + i16);
        com.tencent.mm.plugin.offline.c0.da().Ba(196647, this.f310322q);
        String strMa = com.tencent.mm.plugin.offline.c0.da().ma(196617);
        com.tencent.mm.wallet_core.model.g.c().a(strMa);
        boolean zH = com.tencent.mm.wallet_core.model.g.c().h(strMa, this.f310323r, this.f310327v == 1);
        AndroidCertErrorStruct androidCertErrorStruct = new AndroidCertErrorStruct();
        androidCertErrorStruct.f52385h = androidCertErrorStruct.b("session2", this.f310329x, true);
        androidCertErrorStruct.f52381d = 3L;
        if (zH) {
            androidCertErrorStruct.f52382e = 1;
            androidCertErrorStruct.f52383f = com.tencent.mm.wallet_core.model.g.c().d();
            m2.j("MicroMsg.NetSceneTenpayWxOfflineGetToken", "CertUtil.getInstance().setTokens success!", null);
        } else {
            androidCertErrorStruct.f52382e = 0;
            androidCertErrorStruct.f52383f = com.tencent.mm.wallet_core.model.g.c().d();
            m2.e("MicroMsg.NetSceneTenpayWxOfflineGetToken", "CertUtil.getInstance().setTokens failed!", null);
            m2.e("MicroMsg.NetSceneTenpayWxOfflineGetToken", "WalletOfflineEntranceUI CertUtil.getInstance().getLastError():" + com.tencent.mm.wallet_core.model.g.c().d(), null);
        }
        androidCertErrorStruct.k();
        com.tencent.mm.plugin.offline.c0.da().Ba(196649, "" + this.f310324s);
        j1.i();
        j1.u().d().x(y2.USERINFO_WALLET_OFFLINE_CODE_VER_STRING, this.f310325t);
        return zH;
    }

    @Override // nd3.h
    public int getFuncId() {
        return com.tencent.mm.plugin.offline.c0.f143653m ? 571 : 1725;
    }

    @Override // nd3.h
    public int getTenpayCgicmd() {
        return com.tencent.mm.plugin.offline.c0.f143653m ? 52 : 1725;
    }

    @Override // nd3.h
    public String getUri() {
        return com.tencent.mm.plugin.offline.c0.f143653m ? "/cgi-bin/mmpay-bin/tenpay/offlinegettoken" : "/cgi-bin/mmpay-bin/tenpay/offlinegettokenbackground";
    }

    @Override // nd3.h
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 != 0 || jSONObject == null) {
            return;
        }
        this.f310314f = jSONObject.optString("token");
        this.f310315g = jSONObject.optString("valid_end");
        this.f310316h = jSONObject.optString("encrypt_str");
        this.f310317i = jSONObject.optString("deviceid");
        this.f310318m = jSONObject.optString("token_v2");
        this.f310319n = jSONObject.optInt("algorithm_type");
        this.f310320o = jSONObject.optString("card_list");
        this.f310321p = jSONObject.optString("key_list");
        this.f310322q = jSONObject.optString("token_pin");
        this.f310323r = jSONObject.optString("auth_codes");
        this.f310324s = jSONObject.optInt("update_interval");
        this.f310325t = jSONObject.optString("code_ver");
        this.f310326u = jSONObject.optInt("reget_token_num", 0);
        this.f310327v = jSONObject.optInt("cipher_type", 0);
        pd3.l.r(this.f310326u);
        jSONObject.toString();
    }
}
