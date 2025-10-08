package pd3;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelpay.JumpToOfflinePay;
import com.tencent.mm.plugin.offline.c0;
import com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI;
import com.tencent.mm.plugin.offline.v;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.model.i1;
import com.tencent.mm.wallet_core.model.n1;
import com.tencent.mm.wallet_core.ui.r1;
import ds.i0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import mq4.p;
import nt0.z9;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;
import rg0.j1;
import tw4.e1;

/* loaded from: classes10.dex */
public abstract class l {

    /* renamed from: a */
    public static String f326658a = "";

    /* renamed from: b */
    public static String f326659b = "";

    /* renamed from: c */
    public static String f326660c = "";

    /* renamed from: d */
    public static String f326661d = "";

    /* renamed from: e */
    public static String f326662e = "";

    /* renamed from: f */
    public static int f326663f = 0;

    /* renamed from: g */
    public static int f326664g = 1;

    /* renamed from: h */
    public static int f326665h = 0;

    /* renamed from: i */
    public static long f326666i = 0;

    /* renamed from: j */
    public static boolean f326667j = false;

    /* renamed from: k */
    public static String f326668k = "";

    /* renamed from: l */
    public static String f326669l = "";

    /* renamed from: m */
    public static String f326670m = "";

    public static void a() {
        m2.j("MicroMsg.WalletOfflineUtil", "clear offline data", null);
        c0.da().Ba(196630, "0");
        c0.da().Ba(196626, "");
        c0.da().Ba(196627, "");
        c0.da().Ba(196628, "");
        c0.da().Ba(196617, "");
        c0.da().Ba(196632, "");
        c0.da().Ba(196641, "");
        c0.da().Ba(196647, "");
        c0.da().Ba(196649, "");
        l();
        t("", "", "", "", 2);
        r(0);
        c0.da().Ba(196629, "0");
        c0.da().Ba(196631, "");
        c0.da().sa().f310277b = null;
        c0.da().ya().getClass();
        com.tencent.mm.wallet_core.model.g.c().a(c0.da().ma(196617));
        c0.da().Ba(196615, "");
        f326662e = "";
        c0.da().Ba(196656, "");
        f326660c = "";
    }

    public static void b(Activity activity, int i16) {
        String strMa = c0.da().ma(196640);
        int iO = 0;
        if (!TextUtils.isEmpty(strMa) && j(strMa)) {
            iO = x8.O(strMa, 0);
        }
        y(activity, "create", "", iO > 0 ? iO * 100 : 20000, i16);
    }

    public static List c(boolean z16) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListA = ((a3) n0.c(a3.class)).Ma().a(true);
        for (int i16 = 0; i16 < arrayListA.size(); i16++) {
            Bankcard bankcard = (Bankcard) arrayListA.get(i16);
            if (z16) {
                arrayList.add(bankcard);
            } else {
                arrayList.add(bankcard);
            }
        }
        m2.j("MicroMsg.WalletOfflineUtil", "getBindBankCardList() list size is " + arrayList.size(), null);
        return arrayList;
    }

    public static Bankcard d(boolean z16) {
        Bankcard bankcardA = e.f326649a.a(z16);
        if (bankcardA != null && bankcardA.field_support_micropay && x8.K0(bankcardA.field_forbidWord)) {
            return bankcardA;
        }
        ArrayList arrayListA = ((a3) n0.c(a3.class)).Ma().a(true);
        for (int i16 = 0; i16 < arrayListA.size(); i16++) {
            Bankcard bankcard = (Bankcard) arrayListA.get(i16);
            if (bankcard != null && bankcard.field_support_micropay) {
                return bankcard;
            }
        }
        return null;
    }

    public static String e() {
        if (!TextUtils.isEmpty(f326658a)) {
            return f326658a;
        }
        j1.n().f345592b.g(new z9(new i(), null));
        if (TextUtils.isEmpty(f326658a)) {
            m2.e("MicroMsg.WalletOfflineUtil", "token is null", null);
        }
        return f326658a;
    }

    public static int f() {
        if (f326663f == 0) {
            f326663f = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_OFFLINE_TOKEN_TYPE_INT_SYNC, 0)).intValue();
        }
        return f326663f;
    }

    public static int g() {
        String strMa = c0.da().ma(196649);
        if (TextUtils.isEmpty(strMa) || !j(strMa)) {
            return 0;
        }
        return x8.O(strMa, 0);
    }

    public static void h(String str) {
        m2.j("MicroMsg.WalletOfflineUtil", "launch 3rd app: %s", str);
        ((cs.c) ((i0) n0.c(i0.class))).getClass();
        m mVarG = w.g(str);
        if (mVarG == null) {
            m2.s("MicroMsg.WalletOfflineUtil", "can not find app info", null);
            return;
        }
        Bundle bundle = new Bundle();
        JumpToOfflinePay.Resp resp = new JumpToOfflinePay.Resp();
        resp.errCode = 0;
        resp.toBundle(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = mVarG.field_packageName;
        args.bundle = bundle;
        args.flags = 268435456;
        k1.g(bundle);
        k1.h(bundle);
        MMessageActV2.send(com.tencent.mm.sdk.platformtools.a3.f181960a, args);
    }

    public static boolean i() {
        com.tencent.mm.wallet_core.b.a().getClass();
        if (!((p) n0.c(p.class)).isKindaEnabled()) {
            m2.j("MicroMsg.WalletOfflineUtil", "isKindaEnabled false", null);
            return false;
        }
        boolean zIsOfflineReady = ((p) n0.c(p.class)).isOfflineReady();
        m2.j("MicroMsg.WalletOfflineUtil", "is kinda ready is %s", Boolean.valueOf(zIsOfflineReady));
        if (!k()) {
            m2.j("MicroMsg.WalletOfflineUtil", "offlinepay is not create, depend on isKindaReady", null);
            if (!zIsOfflineReady && w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                g0.INSTANCE.idkeyStat(1105L, 112L, 1L, false);
                com.tencent.mm.wallet_core.b.a().getClass();
                if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_android_offline_kinda_ready, true)) {
                    m2.j("MicroMsg.WalletOfflineUtil", "offline mainui cache is not ready, but user connect to network, abtest is on, return YES", null);
                    return true;
                }
            }
            return zIsOfflineReady;
        }
        if (!(f() == 2)) {
            m2.j("MicroMsg.WalletOfflineUtil", "abtest is on, but using v1authcode, request get token", null);
            c0.da().ya().b(1, 1);
            return false;
        }
        m2.j("MicroMsg.WalletOfflineUtil", "using v2authcode, depend on isKindaReady", null);
        if (!zIsOfflineReady && w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            g0.INSTANCE.idkeyStat(1105L, 111L, 1L, false);
            com.tencent.mm.wallet_core.b.a().getClass();
            if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_android_offline_kinda_ready, true)) {
                m2.j("MicroMsg.WalletOfflineUtil", "offline mainui cache is not ready, but user connect to network, abtest is on, return YES", null);
                return true;
            }
        }
        return zIsOfflineReady;
    }

    public static boolean j(String str) {
        if (str == null) {
            return false;
        }
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public static boolean k() {
        String strMa = c0.da().ma(196630);
        return strMa != null && strMa.equals("1");
    }

    public static int l() {
        com.tencent.mm.wallet_core.b.a().getClass();
        return 1;
    }

    public static boolean m() {
        String strMa = c0.da().ma(196641);
        return strMa != null && strMa.equals("1");
    }

    public static void n(Context context) {
        String strD = k2.d();
        boolean z16 = false;
        String strJ = qy1.d.g().j("clicfg_wcpay_host_change_to_cn_android", "", false, false);
        if (!x8.K0(strJ) && x8.O(strJ, 0) != 0) {
            z16 = true;
        }
        r1.Y(context, z16 ? "zh_CN".equals(strD) ? context.getString(R.string.k4m) : "zh_TW".equals(strD) ? context.getString(R.string.k4p) : "zh_HK".equals(strD) ? context.getString(R.string.k4o) : context.getResources().getString(R.string.k4n) : "zh_CN".equals(strD) ? context.getString(R.string.k4q) : "zh_TW".equals(strD) ? context.getString(R.string.k4t) : "zh_HK".equals(strD) ? context.getString(R.string.k4s) : context.getResources().getString(R.string.k4r), true);
    }

    public static LinkedList o(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i16);
            if (jSONObject != null) {
                j jVar = new j();
                jVar.f326654a = jSONObject.optInt("card_id");
                jSONObject.optString("bank_type");
                jVar.f326655b = jSONObject.optString("bind_serial");
                jSONObject.optString("forbid_word");
                linkedList.add(jVar);
            }
        }
        return linkedList;
    }

    public static LinkedList p(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return null;
            }
            LinkedList linkedList = new LinkedList();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                if (jSONObject != null) {
                    k kVar = new k();
                    kVar.f326656a = jSONObject.optString("bank_type");
                    kVar.f326657b = jSONObject.optString("icon_url");
                    linkedList.add(kVar);
                }
            }
            return linkedList;
        } catch (JSONException e16) {
            m2.n("MicroMsg.WalletOfflineUtil", e16, "", new Object[0]);
            return null;
        }
    }

    public static fl5.c q(Map map, int i16) {
        String str;
        String str2;
        StringBuilder sb6;
        String str3;
        if (i16 == 0) {
            str = ".sysmsg.paymsg.user_roll.activity_info.record.exposure_info.";
        } else {
            str = ".sysmsg.paymsg.user_roll.activity_info.record" + i16 + ".exposure_info.";
        }
        if (map == null) {
            return null;
        }
        fl5.c cVar = new fl5.c();
        cVar.f231570e = x8.O((String) map.get(str + "is_query_others"), 0);
        cVar.f231571f = (String) map.get(str + "draw_lottery_params");
        cVar.f231572g = x8.O((String) map.get(str + "is_show_btn"), 0);
        String str4 = (String) map.get(str + "exposure_info_modify_params");
        if (str4 == null) {
            str4 = "";
        }
        cVar.f231574i = str4;
        fl5.a aVar = new fl5.a();
        String str5 = str + "btn_info.";
        aVar.f231556d = (String) map.get(str5 + "btn_words");
        aVar.f231557e = (String) map.get(str5 + "btn_color");
        aVar.f231558f = x8.O((String) map.get(str5 + "btn_op_type"), 0);
        aVar.f231559g = (String) map.get(str5 + "url");
        aVar.f231561i = (String) map.get(str5 + "get_lottery_params");
        String str6 = str5 + "mini_app_info.";
        fl5.g gVar = new fl5.g();
        aVar.f231560h = gVar;
        gVar.f231607d = (String) map.get(str6 + "activity_tinyapp_username");
        aVar.f231560h.f231608e = (String) map.get(str6 + "activity_tinyapp_path");
        fl5.g gVar2 = aVar.f231560h;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(str6);
        String str7 = "activity_tinyapp_version";
        sb7.append("activity_tinyapp_version");
        gVar2.f231609f = x8.O((String) map.get(sb7.toString()), 0);
        if (!x8.K0(aVar.f231556d) || !x8.K0(aVar.f231559g) || !x8.K0(aVar.f231561i) || !x8.K0(aVar.f231560h.f231607d) || !x8.K0(aVar.f231560h.f231608e)) {
            cVar.f231573h = aVar;
        }
        cVar.f231575m = x8.O((String) map.get(str + "user_opertaion_type"), 0);
        cVar.f231576n = x8.O((String) map.get(str + "is_show_layer"), 0);
        cVar.f231578p = (String) map.get(str + "background_img_whole");
        cVar.f231569d = new LinkedList();
        int i17 = 0;
        while (true) {
            if (i17 >= 255) {
                str2 = str7;
                break;
            }
            if (i17 == 0) {
                sb6 = new StringBuilder();
                sb6.append(str);
                str3 = "single_exposure_info_list.record.";
            } else {
                sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append("single_exposure_info_list.record");
                sb6.append(i17);
                str3 = ".";
            }
            sb6.append(str3);
            String string = sb6.toString();
            fl5.i iVar = new fl5.i();
            StringBuilder sb8 = new StringBuilder();
            sb8.append(string);
            str2 = str7;
            sb8.append("logo");
            iVar.f231614d = (String) map.get(sb8.toString());
            iVar.f231615e = (String) map.get(string + "award_name");
            iVar.f231616f = (String) map.get(string + "award_description");
            iVar.f231617g = (String) map.get(string + "background_img");
            iVar.f231618h = (String) map.get(string + "award_name_color");
            iVar.f231619i = (String) map.get(string + "award_description_color");
            if (!x8.K0(iVar.f231614d) || !x8.K0(iVar.f231615e) || !x8.K0(iVar.f231616f) || !x8.K0(iVar.f231617g) || !x8.K0(iVar.f231618h) || !x8.K0(iVar.f231619i)) {
                cVar.f231569d.add(iVar);
            }
            if (x8.K0(iVar.f231615e) || x8.K0(iVar.f231616f)) {
                break;
            }
            i17++;
            str7 = str2;
        }
        cVar.f231577o = new fl5.f();
        String str8 = str + "layer_info.";
        cVar.f231577o.f231598d = (String) map.get(str8 + "layer_title");
        cVar.f231577o.f231599e = (String) map.get(str8 + "layer_logo");
        cVar.f231577o.f231600f = (String) map.get(str8 + "layer_type");
        cVar.f231577o.f231601g = (String) map.get(str8 + "layer_name");
        cVar.f231577o.f231602h = (String) map.get(str8 + "layer_description");
        cVar.f231577o.f231603i = x8.O((String) map.get(str8 + "is_show_layer_btn"), 0);
        cVar.f231577o.f231604m = new fl5.e();
        String str9 = str8 + "layer_btn_info.";
        cVar.f231577o.f231604m.f231592d = (String) map.get(str9 + "btn_words");
        cVar.f231577o.f231604m.f231593e = (String) map.get(str9 + "btn_color");
        cVar.f231577o.f231604m.f231594f = x8.O((String) map.get(str9 + "btn_op_type"), 0);
        cVar.f231577o.f231604m.f231595g = (String) map.get(str9 + "get_lottery_params");
        cVar.f231577o.f231604m.f231596h = (String) map.get(str9 + "url");
        String str10 = str9 + "mini_app_info.";
        cVar.f231577o.f231604m.f231597i = new fl5.g();
        cVar.f231577o.f231604m.f231597i.f231607d = (String) map.get(str10 + "activity_tinyapp_username");
        cVar.f231577o.f231604m.f231597i.f231608e = (String) map.get(str10 + "activity_tinyapp_path");
        fl5.g gVar3 = cVar.f231577o.f231604m.f231597i;
        StringBuilder sb9 = new StringBuilder();
        sb9.append(str10);
        String str11 = str2;
        sb9.append(str11);
        gVar3.f231609f = x8.O((String) map.get(sb9.toString()), 0);
        if (!x8.K0((String) map.get(str8 + "voice_url"))) {
            cVar.f231577o.f231605n = new com.tencent.mm.protobuf.g(((String) map.get(str8 + "voice_url")).getBytes());
        }
        if (!x8.K0((String) map.get(str8 + "voice_data"))) {
            cVar.f231577o.f231606o = new com.tencent.mm.protobuf.g(((String) map.get(str8 + "voice_data")).getBytes());
        }
        fl5.b bVar = new fl5.b();
        String str12 = str + "draw_lottery_info.";
        bVar.f231563e = (String) map.get(str12 + "url");
        bVar.f231564f = (String) map.get(str12 + "animation_wording");
        bVar.f231565g = (String) map.get(str12 + "animation_wording_color");
        bVar.f231566h = x8.O((String) map.get(str12 + "op_type"), 0);
        bVar.f231567i = (String) map.get(str12 + "after_animation_wording");
        bVar.f231568m = (String) map.get(str12 + "after_animation_wording_color");
        String str13 = str12 + "mini_app_info.";
        fl5.g gVar4 = new fl5.g();
        bVar.f231562d = gVar4;
        gVar4.f231607d = (String) map.get(str13 + "activity_tinyapp_username");
        bVar.f231562d.f231608e = (String) map.get(str13 + "activity_tinyapp_path");
        bVar.f231562d.f231609f = x8.O((String) map.get(str13 + str11), 0);
        if (!x8.K0(bVar.f231563e) || !x8.K0(bVar.f231564f) || !x8.K0(bVar.f231565g) || !x8.K0(bVar.f231562d.f231607d) || !x8.K0(bVar.f231562d.f231608e)) {
            cVar.f231579q = bVar;
        }
        return cVar;
    }

    public static void r(int i16) {
        if (i16 > 0) {
            boolean z16 = c0.f143653m;
            synchronized (c0.class) {
                j1.u().d().x(y2.BUSINESS_OFFLINE_REGET_TOKEN_NUM_SYNC_INT, Integer.valueOf(i16));
                c0.f143654n = i16;
                c0.f143655o = true;
            }
            m2.j("MicroMsg.WalletOfflineUtil", "set token num: %s", Integer.valueOf(i16));
        }
    }

    public static void s(String str) {
        ((a3) n0.c(a3.class)).Ma().E(str);
    }

    public static void t(String str, String str2, String str3, String str4, int i16) {
        f326658a = str;
        f326659b = str2;
        f326660c = str3;
        f326661d = str4;
        c0.da().Ba(196656, str3);
        f326660c = str3;
        u(i16);
        j1.u().d().x(y2.USERINFO_WALLET_OFFLINE_ENABLECODEPAGE_STRING_SYNC, "");
        j1.n().f345592b.g(new z9(new h(), null));
    }

    public static void u(int i16) {
        int i17 = f326663f;
        f326663f = i16;
        j1.u().d().x(y2.USERINFO_WALLET_OFFLINE_TOKEN_TYPE_INT_SYNC, Integer.valueOf(i16));
        if (i17 != i16) {
            e eVar = e.f326649a;
            m2.j("MicroMsg.OfflinePriorBankcardLogic", "onTokenTypeChanged: " + f(), null);
            eVar.b();
            Iterator it = e.f326651c.iterator();
            while (it.hasNext()) {
                WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = (WalletOfflineCoinPurseUI) ((d) it.next());
                walletOfflineCoinPurseUI.getClass();
                m2.j("MicroMsg.WalletOfflineCoinPurseUI", "on token type change", null);
                walletOfflineCoinPurseUI.T6();
                walletOfflineCoinPurseUI.Y6();
            }
        }
    }

    public static void v(Activity activity) {
        e1.S(activity, activity.getResources().getString(R.string.l1p));
        if (TextUtils.isEmpty(c0.da().ma(196616))) {
            return;
        }
        r1.Y(activity, c0.da().ma(196616), true);
    }

    public static void w(Activity activity, int i16, int i17) {
        PayInfo payInfo = new PayInfo();
        payInfo.f181648d = 5;
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_pay_info", payInfo);
        bundle.putBoolean("key_need_bind_response", true);
        bundle.putInt("key_req_bind_scene", 5);
        bundle.putInt("key_offline_add_fee", i16);
        if (i17 >= 0) {
            bundle.putInt("key_entry_scene", i17);
        }
        if (((a3) n0.c(a3.class)).Ma().w()) {
            com.tencent.mm.wallet_core.a.j(activity, com.tencent.mm.plugin.offline.i.class, bundle, null);
            return;
        }
        if (((a3) n0.c(a3.class)).Ma().y()) {
            bundle.putBoolean("key_is_bind_bankcard", true);
            com.tencent.mm.wallet_core.a.j(activity, com.tencent.mm.plugin.offline.l.class, bundle, null);
        } else if (!((a3) n0.c(a3.class)).Ma().x()) {
            com.tencent.mm.wallet_core.a.j(activity, com.tencent.mm.plugin.offline.i.class, bundle, null);
        } else {
            bundle.putBoolean("key_is_bind_bankcard", true);
            com.tencent.mm.wallet_core.a.j(activity, com.tencent.mm.plugin.offline.l.class, bundle, null);
        }
    }

    public static void x(Activity activity, int i16, int i17, Bundle bundle) {
        PayInfo payInfo = new PayInfo();
        payInfo.f181648d = 5;
        bundle.putParcelable("key_pay_info", payInfo);
        bundle.putBoolean("key_need_bind_response", true);
        bundle.putInt("key_req_bind_scene", 5);
        bundle.putInt("key_offline_add_fee", i16);
        if (i17 >= 0) {
            bundle.putInt("key_entry_scene", i17);
        }
        n1.d(6, bundle.getInt("key_bind_scene"));
        i1.b(bundle.getInt("key_bind_scene"));
        ((p) n0.c(p.class)).startBindCardUseCase(activity, bundle);
    }

    public static void y(Activity activity, String str, String str2, int i16, int i17) {
        Bundle bundle = new Bundle();
        bundle.putString("oper", str);
        bundle.putInt("offline_chg_fee", i16);
        bundle.putString("pwd_tips", str2);
        if (i17 >= 0) {
            bundle.putInt("offline_from_scene", i17);
        }
        com.tencent.mm.wallet_core.a.j(activity, v.class, bundle, null);
    }
}
