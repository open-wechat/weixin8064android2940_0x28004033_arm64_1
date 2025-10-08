package nd3;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.autogen.events.WalletOfflineRealNameNotifyEvent;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import pb0.a3;
import rf4.w0;
import rg0.j1;

/* loaded from: classes10.dex */
public class c0 {

    /* renamed from: a */
    public List f310276a = new ArrayList();

    /* renamed from: b */
    public t f310277b = null;

    /* renamed from: c */
    public final ArrayList f310278c;

    /* renamed from: d */
    public final HashSet f310279d;

    public c0() {
        Map mapC;
        int iO;
        ArrayList arrayList = new ArrayList();
        this.f310278c = arrayList;
        this.f310279d = new HashSet();
        String strMa = com.tencent.mm.plugin.offline.c0.da().ma(196631);
        if (!TextUtils.isEmpty(strMa) && (mapC = da.c(strMa, "sysmsg", null)) != null && (iO = x8.O((String) mapC.get(".sysmsg.paymsg.PayMsgType"), -1)) >= 0 && iO == 4) {
            m2.j("MicroMsg.WalletOfflineMsgManager", "msg type is 4 ", null);
            b(c(mapC));
        }
        arrayList.clear();
    }

    public void a(String str, boolean z16) {
        int iO = x8.O((String) da.c(str, "sysmsg", null).get(".sysmsg.paymsg.PayMsgType"), -1);
        HashSet hashSet = new HashSet();
        int i16 = com.tencent.mm.plugin.offline.q.f143677c;
        hashSet.add(5);
        hashSet.add(6);
        hashSet.add(20);
        hashSet.add(23);
        hashSet.add(24);
        if (hashSet.contains(Integer.valueOf(iO))) {
            j1.e().j(new r(this, z16));
        }
    }

    public void b(v vVar) {
        s sVar;
        if (this.f310276a == null) {
            return;
        }
        for (int i16 = 0; i16 < this.f310276a.size(); i16++) {
            WeakReference weakReference = (WeakReference) this.f310276a.get(i16);
            if (weakReference != null && (sVar = (s) weakReference.get()) != null && sVar.onNotify(vVar)) {
                return;
            }
        }
    }

    public final t c(Map map) {
        if (this.f310277b == null) {
            this.f310277b = new t(this);
        }
        this.f310277b.f310348a = x8.O((String) map.get(".sysmsg.paymsg.PayMsgType"), -1);
        this.f310277b.f310345d = (String) map.get(".sysmsg.paymsg.isfreeze");
        t tVar = this.f310277b;
        tVar.getClass();
        this.f310277b.f310346e = (String) map.get(".sysmsg.paymsg.freezemsg");
        return this.f310277b;
    }

    public final w d(Map map) {
        w wVar = new w(this);
        wVar.f310348a = x8.O((String) map.get(".sysmsg.paymsg.PayMsgType"), -1);
        wVar.f310351d = (String) map.get(".sysmsg.paymsg.req_key");
        return wVar;
    }

    public final x e(Map map) {
        x xVar = new x(this);
        xVar.f310348a = x8.O((String) map.get(".sysmsg.paymsg.PayMsgType"), -1);
        xVar.f310352d = (String) map.get(".sysmsg.paymsg.cftretcode");
        xVar.f310353e = (String) map.get(".sysmsg.paymsg.cftretmsg");
        xVar.f310354f = (String) map.get(".sysmsg.paymsg.wxretcode");
        xVar.f310355g = (String) map.get(".sysmsg.paymsg.wxretmsg");
        xVar.f310356h = (String) map.get(".sysmsg.paymsg.error_detail_url");
        xVar.f310357i = x8.O((String) map.get(".sysmsg.paymsg.pay_cmd"), -1);
        xVar.f310358j = (String) map.get(".sysmsg.paymsg.error_icon_url");
        xVar.f310359k = x8.U((String) map.get(".sysmsg.paymsg.error_icon_lightmode_color"), 0L);
        xVar.f310360l = x8.U((String) map.get(".sysmsg.paymsg.error_icon_darkmode_color"), 0L);
        xVar.f310361m = (String) map.get(".sysmsg.paymsg.view_id");
        xVar.f310362n = (String) map.get(".sysmsg.paymsg.right_btn_title");
        xVar.f310363o = (String) map.get(".sysmsg.paymsg.tinyapp_username");
        xVar.f310364p = (String) map.get(".sysmsg.paymsg.tinyapp_path");
        return xVar;
    }

    public final y f(Map map) {
        Map map2;
        y yVar;
        Orders orders;
        Orders.Commodity commodity;
        Object obj;
        int i16;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Orders.Commodity commodity2;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        Map map3 = map;
        y yVar2 = new y(this);
        yVar2.f310348a = x8.O((String) map3.get(".sysmsg.paymsg.PayMsgType"), -1);
        yVar2.f310365d = (String) map3.get(".sysmsg.paymsg.transid");
        Orders orders2 = new Orders();
        Orders.Commodity commodity3 = new Orders.Commodity();
        commodity3.f169673d = (String) map3.get(".sysmsg.paymsg.user_roll.buy_uin");
        commodity3.f169674e = (String) map3.get(".sysmsg.paymsg.user_roll.buy_name");
        commodity3.f169675f = (String) map3.get(".sysmsg.paymsg.user_roll.sale_uin");
        commodity3.f169676g = (String) map3.get(".sysmsg.paymsg.user_roll.sale_name");
        commodity3.f169684r = (String) map3.get(".sysmsg.paymsg.user_roll.trans_id");
        commodity3.f169677h = (String) map3.get(".sysmsg.paymsg.user_roll.goods_name");
        commodity3.f169679m = x8.O((String) map3.get(".sysmsg.paymsg.user_roll.pay_num"), -1) / 100.0d;
        commodity3.f169681o = (String) map3.get(".sysmsg.paymsg.user_roll.trade_state");
        Object obj2 = ".sysmsg.paymsg.user_roll.trade_state_name";
        commodity3.f169682p = (String) map3.get(".sysmsg.paymsg.user_roll.trade_state_name");
        commodity3.f169685s = (String) map3.get(".sysmsg.paymsg.user_roll.buy_bank_name");
        commodity3.f169691y = (String) map3.get(".sysmsg.paymsg.user_roll.discount");
        commodity3.f169683q = x8.O((String) map3.get(".sysmsg.paymsg.user_roll.modify_timestamp"), 0);
        commodity3.f169686t = (String) map3.get(".sysmsg.paymsg.user_roll.fee_type");
        commodity3.f169687u = (String) map3.get(".sysmsg.paymsg.user_roll.appusername");
        commodity3.f169689w = (String) map3.get(".sysmsg.paymsg.user_roll.app_telephone");
        commodity3.f169680n = x8.O((String) map3.get(".sysmsg.paymsg.user_roll.buy_bank_name"), -1) / 100.0d;
        Orders.Promotions promotions = new Orders.Promotions();
        promotions.f169743f = (String) map3.get(".sysmsg.paymsg.user_roll.subscribe_biz_info.nickname");
        String str21 = (String) map3.get(".sysmsg.paymsg.user_roll.subscribe_biz_info.username");
        promotions.f169746i = str21;
        promotions.f169741d = 0;
        commodity3.f169688v = str21;
        promotions.f169742e = (String) map3.get(".sysmsg.paymsg.user_roll.subscribe_biz_info.logo_round_url");
        promotions.f169745h = (String) map3.get(".sysmsg.paymsg.user_roll.subscribe_biz_info.subscribe_biz_url");
        int iO = x8.O((String) map3.get(".sysmsg.paymsg.user_roll.subscribe_biz_info.recommend_level"), 1);
        commodity3.f169692z = iO;
        commodity3.B = (String) map3.get(".sysmsg.paymsg.user_roll.rateinfo");
        commodity3.C = (String) map3.get(".sysmsg.paymsg.user_roll.original_feeinfo");
        if (!x8.K0(promotions.f169743f)) {
            commodity3.I = true;
            ((ArrayList) commodity3.H).add(promotions);
        }
        int i17 = 0;
        while (true) {
            if (i17 >= 255) {
                map2 = map3;
                yVar = yVar2;
                orders = orders2;
                commodity = commodity3;
                obj = obj2;
                i16 = iO;
                break;
            }
            Orders.Promotions promotions2 = new Orders.Promotions();
            if (i17 == 0) {
                String str22 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.icon");
                String str23 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.wording");
                String str24 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.url");
                String str25 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.btn_text");
                String str26 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.type");
                String str27 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.title");
                String str28 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.activity_type");
                String str29 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.activity_id");
                String str30 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.send_record_id");
                String str31 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.award_id");
                String str32 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.user_record_id");
                String str33 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.small_title");
                String str34 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.activity_tinyapp_username");
                String str35 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.activity_tinyapp_path");
                String str36 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.activity_mch_id");
                String str37 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.activity_tinyapp_version");
                String str38 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.get_award_params");
                String str39 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record.query_award_status_params");
                str3 = str26;
                str5 = str32;
                str19 = str34;
                str6 = str37;
                str18 = str39;
                str12 = str23;
                yVar = yVar2;
                str16 = str33;
                str11 = str38;
                orders = orders2;
                str7 = str24;
                str9 = str29;
                obj = obj2;
                str14 = str25;
                str15 = str30;
                commodity2 = commodity3;
                str13 = str27;
                str4 = str28;
                i16 = iO;
                str8 = str22;
                str10 = str31;
                str20 = str35;
                str17 = str36;
            } else {
                String str40 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".icon");
                String str41 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".wording");
                String str42 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".url");
                String str43 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".btn_text");
                String str44 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".type");
                String str45 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".title");
                String str46 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".activity_type");
                String str47 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".activity_id");
                String str48 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".send_record_id");
                String str49 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".award_id");
                String str50 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".user_record_id");
                String str51 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".small_title");
                String str52 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".activity_tinyapp_username");
                String str53 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".activity_tinyapp_path");
                String str54 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".activity_mch_id");
                String str55 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".activity_tinyapp_version");
                String str56 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".get_award_params");
                String str57 = (String) map3.get(".sysmsg.paymsg.user_roll.activity_info.record" + i17 + ".query_award_status_params");
                str3 = str44;
                str4 = str46;
                str5 = str50;
                str6 = str55;
                orders = orders2;
                i16 = iO;
                str7 = str42;
                str8 = str40;
                str9 = str47;
                str10 = str49;
                str11 = str56;
                commodity2 = commodity3;
                str12 = str41;
                str13 = str45;
                yVar = yVar2;
                obj = obj2;
                str14 = str43;
                str15 = str48;
                str16 = str51;
                str17 = str54;
                str18 = str57;
                str19 = str52;
                str20 = str53;
            }
            if (x8.K0(str12)) {
                m2.j("MicroMsg.WalletOfflineUtil", "hy: activity end. total size: %d", Integer.valueOf(i17 + 1));
                map2 = map;
                commodity = commodity2;
                break;
            }
            promotions2.f169742e = str8;
            promotions2.f169743f = str12;
            promotions2.f169745h = str7;
            promotions2.f169744g = str14;
            promotions2.f169741d = 1;
            promotions2.f169748n = x8.O(str3, 0);
            promotions2.f169747m = str13;
            promotions2.f169750p = x8.O(str4, 0);
            promotions2.f169749o = x8.U(str9, 0L);
            promotions2.f169752r = x8.O(str15, 0);
            promotions2.f169751q = x8.O(str10, 0);
            promotions2.f169753s = x8.O(str5, 0);
            promotions2.f169754t = str16;
            promotions2.f169755u = str19;
            promotions2.f169756v = str20;
            promotions2.f169757w = x8.U(str17, 0L);
            promotions2.f169758x = x8.O(str6, 0);
            promotions2.f169759y = str11;
            promotions2.f169760z = str18;
            fl5.c cVarQ = pd3.l.q(map, i17);
            if (cVarQ != null) {
                promotions2.A = cVarQ;
            }
            Orders.Commodity commodity4 = commodity2;
            ((ArrayList) commodity4.H).add(promotions2);
            i17++;
            commodity3 = commodity4;
            yVar2 = yVar;
            iO = i16;
            obj2 = obj;
            orders2 = orders;
            map3 = map;
        }
        String str58 = (String) map2.get(".sysmsg.paymsg.user_roll.link_ativity_info.text");
        String str59 = (String) map2.get(".sysmsg.paymsg.user_roll.link_ativity_info.url");
        w0 w0Var = commodity.f169672J;
        w0Var.f345154a = str58;
        w0Var.f345155b = str59;
        String str60 = (String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.tinyapp_name");
        String str61 = (String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.tinyapp_logo");
        String str62 = (String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.tinyapp_desc");
        String str63 = (String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.tinyapp_username");
        String str64 = (String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.tinyapp_path");
        if (!x8.K0(str60) && !x8.K0(str61) && !x8.K0(str62) && !x8.K0(str63)) {
            Orders.RecommendTinyAppInfo recommendTinyAppInfo = new Orders.RecommendTinyAppInfo();
            commodity.D = recommendTinyAppInfo;
            recommendTinyAppInfo.f169761d = str60;
            recommendTinyAppInfo.f169762e = str61;
            recommendTinyAppInfo.f169763f = str62;
            recommendTinyAppInfo.f169764g = str63;
            recommendTinyAppInfo.f169765h = str64;
            recommendTinyAppInfo.f169766i = (String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.activity_tinyapp_btn_text");
            commodity.D.f169767m = x8.U((String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.activity_id"), 0L);
            Orders.RecommendTinyAppInfo recommendTinyAppInfo2 = commodity.D;
            x8.U((String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.activity_type"), 0L);
            recommendTinyAppInfo2.getClass();
            commodity.D.f169769o = x8.O((String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.send_record_id"), 0);
            commodity.D.f169770p = x8.O((String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.user_record_id"), 0);
            commodity.D.f169771q = x8.O((String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.activity_mch_id"), 0);
            commodity.D.f169768n = x8.O((String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.award_id"), 0);
            commodity.D.f169772r = x8.O((String) map2.get(".sysmsg.paymsg.user_roll.tinyapp_info.tinyapp_version"), 0);
        }
        commodity.E = new Orders.FinderInfo();
        int iO2 = x8.O((String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.route_info.type"), 0);
        String str65 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.route_info.url");
        String str66 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.route_info.tiny_app_uri.username");
        String str67 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.route_info.tiny_app_uri.path");
        String str68 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.route_info.tiny_app_uri.version");
        String str69 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.logo.url");
        String str70 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.logo.dark_mode_url");
        String str71 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.sub_logo.url");
        String str72 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.sub_logo.dark_mode_url");
        String str73 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.title");
        String str74 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.desc");
        int iO3 = x8.O((String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.route_info.finder_uri.type"), -1);
        String str75 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.route_info.finder_uri.username");
        String str76 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.route_info.finder_uri.feedid");
        String str77 = (String) map2.get(".sysmsg.paymsg.user_roll.finder_info_view.route_info.finder_uri.nonceid");
        m2.j("MicroMsg.WalletOfflineUtil", "finder jump type\uff1a%s", Integer.valueOf(iO2));
        m2.j("MicroMsg.WalletOfflineUtil", "finder h5 url\uff1a%s", str65);
        m2.j("MicroMsg.WalletOfflineUtil", "finder tinyapp username\uff1a%s \uff0cpath\uff1a%s\uff0cversion\uff1a%s", str66, str67, str68);
        m2.j("MicroMsg.WalletOfflineUtil", "finder finder_logo_normal\uff1a%s\uff0cfinder_title\uff1a%s\uff0cfinder_desc:%s\uff0cfinder_uri_type\uff1a%s\uff0cfinder_uri_username\uff1a%s\uff0cfinder_uri_feedid\uff1a%s,finder_uri_nonceid\uff1a%s", str69, str73, str74, Integer.valueOf(iO3), str75, str76, str77);
        Orders.FinderInfo finderInfo = commodity.E;
        finderInfo.f169712d = iO2;
        finderInfo.f169713e = str65;
        finderInfo.f169714f = str66;
        finderInfo.f169715g = str67;
        finderInfo.f169716h = str68;
        finderInfo.f169717i = str69;
        finderInfo.f169718m = str70;
        finderInfo.f169719n = str71;
        finderInfo.f169720o = str72;
        finderInfo.f169721p = str73;
        finderInfo.f169722q = str74;
        finderInfo.f169723r = iO3;
        finderInfo.f169724s = str75;
        finderInfo.f169725t = str76;
        finderInfo.f169726u = str77;
        Orders.LeadTailViewInfo leadTailViewInfo = new Orders.LeadTailViewInfo();
        commodity.F = leadTailViewInfo;
        leadTailViewInfo.f169727d = (String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.desc");
        commodity.F.f169728e = (String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.settled_logo.url");
        commodity.F.f169729f = (String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.settled_logo.dark_mode_url");
        commodity.F.f169730g = (String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.unsettled_logo.url");
        commodity.F.f169731h = (String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.unsettled_logo.dark_mode_url");
        commodity.F.f169732i = x8.O((String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.jump_info.type"), 0);
        commodity.F.f169733m = x8.O((String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.jump_info.route_info.type"), 0);
        commodity.F.f169734n = (String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.jump_info.route_info.url");
        commodity.F.f169735o = (String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.jump_info.route_info.tiny_app_uri.username");
        commodity.F.f169736p = (String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.jump_info.route_info.tiny_app_uri.path");
        commodity.F.f169737q = (String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.jump_info.route_info.tiny_app_uri.version");
        commodity.F.f169738r = (String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.jump_info.cmd_data.busi_param");
        commodity.F.f169739s = (String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.jump_info.cmd_data.trans_id");
        commodity.F.f169740t = (String) map.get(".sysmsg.paymsg.user_roll.lead_tail_view.jump_info.cmd_data.mmpay_mkt_sign");
        ArrayList arrayList = new ArrayList();
        Orders orders3 = orders;
        orders3.M = arrayList;
        arrayList.add(commodity);
        orders3.V = x8.O((String) map.get(".sysmsg.paymsg.user_roll.is_use_new_paid_succ_page"), 0);
        orders3.W = (String) map.get(".sysmsg.paymsg.user_roll.pay_succ_btn_wording");
        orders3.C = (String) map.get(obj);
        orders3.A = i16;
        orders3.f169643e = (String) map.get(".sysmsg.req_key");
        orders3.X = x8.O((String) map.get(".sysmsg.paymsg.user_roll.is_use_show_info"), 0);
        orders3.Z = new ArrayList();
        for (int i18 = 0; i18 < 255; i18++) {
            String str78 = i18 == 0 ? ".sysmsg.paymsg.user_roll.show_info.record." : ".sysmsg.paymsg.user_roll.show_info.record" + i18 + ".";
            Orders.ShowInfo showInfo = new Orders.ShowInfo();
            showInfo.f169775d = (String) map.get(str78 + TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            showInfo.f169776e = (String) map.get(str78 + "value");
            showInfo.f169777f = (String) map.get(str78 + "name_color");
            showInfo.f169778g = (String) map.get(str78 + "value_color");
            String str79 = str78 + "value_attr.";
            showInfo.f169779h = x8.O((String) map.get(str79 + "link_type"), 0);
            showInfo.f169780i = (String) map.get(str79 + "link_weapp");
            showInfo.f169781m = (String) map.get(str79 + "link_addr");
            showInfo.f169782n = (String) map.get(str79 + "link_url");
            showInfo.f169783o = x8.O((String) map.get(str79 + "text_attr"), 0);
            if (!x8.K0(showInfo.f169775d) || !x8.K0(showInfo.f169776e)) {
                orders3.Z.add(showInfo);
            }
        }
        commodity.f169680n = x8.F((String) map.get(".sysmsg.paymsg.user_roll.original_total_fee"), -1.0d) / 100.0d;
        if (TextUtils.isEmpty((String) map.get(".sysmsg.paymsg.user_roll.discount_array.record.favor_desc"))) {
            m2.e("MicroMsg.WalletOfflineUtil", ".sysmsg.paymsg.user_roll.discount_array.record.favor_desc value is empty", null);
        } else {
            int i19 = 0;
            while (true) {
                String str80 = i19 != 0 ? "" + i19 : "";
                str = ".sysmsg.paymsg.user_roll.discount_array.record" + str80 + ".favor_desc";
                str2 = ".sysmsg.paymsg.user_roll.discount_array.record" + str80 + ".payment_amount";
                if (TextUtils.isEmpty((CharSequence) map.get(str)) || TextUtils.isEmpty((CharSequence) map.get(str2))) {
                    break;
                }
                Orders.DiscountInfo discountInfo = new Orders.DiscountInfo();
                discountInfo.f169711e = (String) map.get(str);
                discountInfo.f169710d = x8.F((String) map.get(str2), 0.0d);
                ((ArrayList) commodity.A).add(discountInfo);
                i19++;
            }
            m2.e("MicroMsg.WalletOfflineUtil", "favor_desc_key is " + str + ", payment_amount_key is " + str2 + ", break", null);
        }
        y yVar3 = yVar;
        yVar3.f310366e = orders3;
        if (((ArrayList) orders3.M).size() > 0) {
            j1.u().d().x(y2.BUSINESS_OFFLINE_GETMSG_TRANS_ID_STRING, ((Orders.Commodity) ((ArrayList) yVar3.f310366e.M).get(0)).f169684r);
        }
        if (map.containsKey(".sysmsg.paymsg.real_name_info")) {
            yVar3.f310367f = new a0(this, map);
        }
        return yVar3;
    }

    public final z g(Map map) {
        z zVar = new z(this);
        zVar.f310348a = x8.O((String) map.get(".sysmsg.paymsg.PayMsgType"), -1);
        zVar.f310368d = (String) map.get(".sysmsg.paymsg.good_name");
        zVar.f310369e = (String) map.get(".sysmsg.paymsg.total_fee");
        zVar.f310372h = (String) map.get(".sysmsg.paymsg.req_key");
        zVar.f310370f = (String) map.get(".sysmsg.paymsg.id");
        String str = (String) map.get(".sysmsg.paymsg.confirm_type");
        m2.j("MicroMsg.WalletOfflineMsgManager", "msg confirm_type is" + zVar.f310371g, null);
        if (TextUtils.isEmpty(str) || !str.equals("1")) {
            zVar.f310371g = 0;
        } else {
            zVar.f310371g = 1;
        }
        return zVar;
    }

    public final void h(String str) {
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.BUSINESS_OFFLINE_GETMSG_ACK_KEY_STRING;
        r2VarD.x(y2Var, "");
        j1.u().d().x(y2.BUSINESS_OFFLINE_GETMSG_TRANS_ID_STRING, "");
        r2 r2VarD2 = j1.u().d();
        y2 y2Var2 = y2.BUSINESS_OFFLINE_GETMSG_REQ_KEY_STRING;
        r2VarD2.x(y2Var2, "");
        Map mapC = da.c(str, "sysmsg", null);
        if (mapC == null) {
            return;
        }
        int iO = x8.O((String) mapC.get(".sysmsg.paymsg.PayMsgType"), -1);
        int iO2 = x8.O((String) mapC.get(".sysmsg.paymsg.pay_cmd"), -1);
        String str2 = (String) mapC.get(".sysmsg.paymsg.req_key");
        j1.u().d().x(y2Var, (String) mapC.get(".sysmsg.paymsg.ack_key"));
        if (iO < 0) {
            iO = 0;
        }
        j1.u().d().x(y2.BUSINESS_OFFLINE_GETMSG_PAYMSG_TYPE_INT, Integer.valueOf(iO));
        j1.u().d().x(y2Var2, str2);
        int iO3 = x8.O((String) mapC.get(".sysmsg.paymsg.PayMsgType"), -1);
        m2.j("MicroMsg.WalletOfflineMsgManager", "msg type is " + iO3, null);
        if (iO3 >= 0 && iO3 == 4) {
            b(c(mapC));
            com.tencent.mm.plugin.offline.c0.da().Ba(196631, str);
            return;
        }
        if (iO3 >= 0 && iO3 == 5) {
            if (iO2 == 1) {
                m2.j("MicroMsg.WalletOfflineMsgManager", "payCmd is PAY_CMD_OFFLINE_PAY_REFRESH_TOKEN (value is 1), refresh offline token", null);
                com.tencent.mm.plugin.offline.c0.da().ya().a(4, 4);
            }
            b(e(mapC));
            return;
        }
        if (iO3 >= 0 && iO3 == 6) {
            String str3 = (String) mapC.get(".sysmsg.paymsg.transid");
            m2.j("helios", "MSG_TYPE_ORDER trasid=" + str3, null);
            if (!x8.K0(str3)) {
                j1.i();
                j1.u().d().x(y2.USERINFO_ADDRESS_HAS_SHOW_WALLETOFFLINE2_DIALOG_BOOLEAN_SYNC, Boolean.TRUE);
            }
            m2.j("MicroMsg.WalletOfflineMsgManager", "orders xml: %s", str);
            b(f(mapC));
            return;
        }
        if (iO3 >= 0 && iO3 == 7) {
            ((a3) n0.c(a3.class)).Ma().B();
            return;
        }
        if (iO3 >= 0 && iO3 == 8) {
            b(g(mapC));
            return;
        }
        if (iO3 >= 0 && iO3 == 10) {
            com.tencent.mm.plugin.offline.c0.da().ya().a(4, 4);
            return;
        }
        if (iO3 >= 0 && iO3 == 20) {
            WalletOfflineRealNameNotifyEvent walletOfflineRealNameNotifyEvent = new WalletOfflineRealNameNotifyEvent();
            walletOfflineRealNameNotifyEvent.f52303g.f213736a = new a0(this, mapC);
            walletOfflineRealNameNotifyEvent.e();
            return;
        }
        if (iO3 < 0 || iO3 != 23) {
            if (iO3 < 0 || iO3 != 24) {
                return;
            }
            b(i(mapC));
            return;
        }
        w wVarD = d(mapC);
        synchronized (this.f310279d) {
            if (this.f310279d.contains(wVarD.f310351d)) {
                m2.j("MicroMsg.WalletOfflineMsgManager", "pass this msg %s", wVarD.f310351d);
            } else {
                this.f310279d.add(wVarD.f310351d);
                b(wVarD);
            }
        }
    }

    public final w i(Map map) {
        w wVar = new w(this);
        wVar.f310348a = x8.O((String) map.get(".sysmsg.paymsg.PayMsgType"), -1);
        wVar.f310351d = (String) map.get(".sysmsg.paymsg.req_key");
        return wVar;
    }

    public void j(s sVar) {
        if (this.f310276a == null) {
            this.f310276a = new ArrayList();
        }
        if (sVar != null) {
            this.f310276a.add(new WeakReference(sVar));
        }
    }

    public void k(s sVar) {
        s sVar2;
        if (this.f310276a == null || sVar == null) {
            return;
        }
        for (int i16 = 0; i16 < this.f310276a.size(); i16++) {
            WeakReference weakReference = (WeakReference) this.f310276a.get(i16);
            if (weakReference != null && (sVar2 = (s) weakReference.get()) != null && sVar2.equals(sVar)) {
                this.f310276a.remove(weakReference);
                return;
            }
        }
    }
}
