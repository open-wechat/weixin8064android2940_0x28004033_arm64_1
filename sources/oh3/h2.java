package oh3;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tav.coremedia.TimeUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.Map;
import pa0.m4;
import pp2.gb;
import pp2.h4;
import vj.k9;
import vz1.u3;
import wq4.al0;
import wq4.bl0;
import wq4.em0;
import wq4.hl0;
import wq4.il0;
import wq4.lm0;
import wq4.nm2;
import wq4.sl0;
import wq4.tm2;
import wq4.wk0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class h2 {
    public static long a(zk0 zk0Var) {
        long time;
        if (x8.K0(zk0Var.D1)) {
            return 0L;
        }
        try {
            time = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS).parse(zk0Var.D1).getTime() / 1000;
        } catch (ParseException unused) {
            time = 0;
        }
        if (time != 0) {
            return time;
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(zk0Var.D1).getTime() / 1000;
        } catch (ParseException unused2) {
            return time;
        }
    }

    public static zk0 b(Map map, String str, int i16) {
        String str2;
        String str3;
        String str4;
        String str5;
        if (map == null) {
            return null;
        }
        zk0 zk0Var = new zk0();
        zk0Var.k0(x8.O((String) map.get(".dataitem.$datatype"), 0));
        zk0Var.j0((String) map.get(".dataitem.$datasourceid"));
        zk0Var.f416116w1 = x8.O((String) map.get(".dataitem.$datastatus"), 0);
        zk0Var.f416119x1 = true;
        zk0Var.l0((String) map.get(".dataitem.datafmt"));
        zk0Var.R0((String) map.get(".dataitem.datatitle"));
        zk0Var.p0((String) map.get(".dataitem.datadesc"));
        zk0Var.g0((String) map.get(".dataitem.cdnthumburl"));
        zk0Var.f0((String) map.get(".dataitem.cdnthumbkey"));
        zk0Var.f416097o = x8.O((String) map.get(".dataitem.thumbwidth"), 0);
        zk0Var.f416099p = true;
        zk0Var.f416103q = x8.O((String) map.get(".dataitem.thumbheight"), 0);
        zk0Var.f416105r = true;
        zk0Var.e0((String) map.get(".dataitem.cdndataurl"));
        zk0Var.d0((String) map.get(".dataitem.cdndatakey"));
        zk0Var.U1 = (String) map.get(".dataitem.tpthumburl");
        zk0Var.V1 = (String) map.get(".dataitem.tpaeskey");
        zk0Var.W1 = (String) map.get(".dataitem.tpauthkey");
        zk0Var.X1 = (String) map.get(".dataitem.tpdataurl");
        zk0Var.Y1 = (String) map.get(".dataitem.tpthumbaeskey");
        String str6 = (String) map.get(".dataitem.duration");
        if (str6 != null && str6.length() > 0) {
            zk0Var.r0(x8.O(str6, 0));
        }
        zk0Var.L0((String) map.get(".dataitem.streamdataurl"));
        zk0Var.M0((String) map.get(".dataitem.streamlowbandurl"));
        zk0Var.N0((String) map.get(".dataitem.streamweburl"));
        zk0Var.t0((String) map.get(".dataitem.fullmd5"));
        zk0Var.v0((String) map.get(".dataitem.head256md5"));
        if (!x8.K0((String) map.get(".dataitem.datasize"))) {
            zk0Var.u0(x8.O(r6, 0));
        }
        zk0Var.s0((String) map.get(".dataitem.dataext"));
        zk0Var.Q0((String) map.get(".dataitem.thumbfullmd5"));
        zk0Var.P0((String) map.get(".dataitem.thumbhead256md5"));
        if (!x8.K0((String) map.get(".dataitem.thumbsize"))) {
            zk0Var.O0(x8.O(r6, 0));
        }
        zk0Var.W0((String) map.get(".dataitem.streamvideoid"));
        String strValueOf = (String) map.get(".dataitem.$dataid");
        if (x8.K0(strValueOf)) {
            strValueOf = String.valueOf(i16);
        }
        zk0Var.h0(strValueOf);
        String str7 = (String) map.get(".dataitem.$htmlid");
        if (!x8.K0(str7)) {
            zk0Var.w0(str7);
        }
        zk0Var.m0(x8.O((String) map.get(".dataitem.$dataillegaltype"), 0));
        zk0Var.f416122y1 = (String) map.get(".dataitem.sourcetitle");
        zk0Var.f416124z1 = true;
        zk0Var.n0((String) map.get(".dataitem.sourcename"));
        zk0Var.J0((String) map.get(".dataitem.sourcedesc"));
        zk0Var.f416075b2 = (String) map.get(".dataitem.sourceheadurl");
        zk0Var.f416076c2 = true;
        zk0Var.o0((String) map.get(".dataitem.sourcetime"));
        zk0Var.K0((String) map.get(".dataitem.statextstr"));
        if (str != null) {
            zk0Var.E0(str);
            zk0Var.f416102p2 = ((com.tencent.mm.pluginsdk.model.t1) ((u3) bv4.n0.c(u3.class))).da(str);
        }
        zk0Var.G0((String) map.get(".dataitem.songalbumurl"));
        zk0Var.H0((String) map.get(".dataitem.songlyric"));
        zk0Var.y0((String) map.get(".dataitem.messageuuid"));
        zk0Var.x0(x8.U((String) map.get(".dataitem.fromnewmsgid"), 0L));
        zk0Var.f416092l2 = x8.O((String) map.get(".dataitem.thumbfiletype"), 0);
        zk0Var.f416094m2 = true;
        zk0Var.f416096n2 = x8.O((String) map.get(".dataitem.filetype"), 0);
        zk0Var.f416098o2 = true;
        al0 al0Var = new al0();
        bl0 bl0Var = new bl0();
        bl0Var.m(x8.O((String) map.get(".dataitem.$sourcetype"), 0));
        String str8 = (String) map.get(".dataitem.dataitemsource.fromusr");
        if (!x8.K0(str8)) {
            bl0Var.i(str8);
        }
        String str9 = (String) map.get(".dataitem.dataitemsource.realchatname");
        if (!x8.K0(str9)) {
            bl0Var.k(str9);
        }
        bl0Var.f((String) map.get(".dataitem.appid"));
        bl0Var.j((String) map.get(".dataitem.link"));
        bl0Var.g((String) map.get(".dataitem.brandid"));
        bl0Var.D = (String) map.get(".dataitem.dataitemsource.hashusername");
        bl0Var.E = true;
        al0Var.f394860d = bl0Var;
        if (map.containsKey(".dataitem.locitem")) {
            il0 il0Var = new il0();
            if (!x8.K0((String) map.get(".dataitem.locitem.label"))) {
                il0Var.w((String) map.get(".dataitem.locitem.label"));
            }
            if (!x8.K0((String) map.get(".dataitem.locitem.poiname"))) {
                il0Var.E((String) map.get(".dataitem.locitem.poiname"));
            }
            String str10 = (String) map.get(".dataitem.locitem.lng");
            if (!x8.K0(str10)) {
                il0Var.y(x8.F(str10, 0.0d));
            }
            String str11 = (String) map.get(".dataitem.locitem.lat");
            if (!x8.K0(str11)) {
                il0Var.x(x8.F(str11, 0.0d));
            }
            String str12 = (String) map.get(".dataitem.locitem.scale");
            if (!x8.K0(str12)) {
                if (str12.indexOf(46) != -1) {
                    il0Var.G(x8.O(str12.substring(0, str12.indexOf(46)), -1));
                } else {
                    il0Var.G(x8.O(str12, -1));
                }
            }
            if (!x8.K0((String) map.get(".dataitem.locitem.poiid"))) {
                il0Var.D((String) map.get(".dataitem.locitem.poiid"));
            }
            if (!x8.K0((String) map.get(".dataitem.locitem.poiCategoryTips"))) {
                il0Var.A((String) map.get(".dataitem.locitem.poiCategoryTips"));
            }
            if (!x8.K0((String) map.get(".dataitem.locitem.poiBusinessHour"))) {
                il0Var.z((String) map.get(".dataitem.locitem.poiBusinessHour"));
            }
            if (!x8.K0((String) map.get(".dataitem.locitem.poiPhone"))) {
                il0Var.B((String) map.get(".dataitem.locitem.poiPhone"));
            }
            String str13 = (String) map.get(".dataitem.locitem.poiPriceTips");
            if (!x8.K0(str13)) {
                il0Var.C(x8.K(str13, 0.0f));
            }
            String str14 = (String) map.get(".dataitem.locitem.isFromPoiList");
            if (!x8.K0(str14)) {
                il0Var.u(x8.y(str14, false));
            }
            il0Var.s((String) map.get(".dataitem.locitem.buildingId"));
            il0Var.t((String) map.get(".dataitem.locitem.floorName"));
            al0Var.f394861e = il0Var;
        }
        if (map.containsKey(".dataitem.weburlitem")) {
            lm0 lm0Var = new lm0();
            lm0Var.r((String) map.get(".dataitem.weburlitem.title"));
            lm0Var.j((String) map.get(".dataitem.weburlitem.desc"));
            lm0Var.p((String) map.get(".dataitem.weburlitem.thumburl"));
            lm0Var.i((String) map.get(".dataitem.weburlitem.link"));
            lm0Var.o(x8.O((String) map.get(".dataitem.weburlitem.opencache"), 0));
            lm0Var.m(x8.O((String) map.get(".dataitem.weburlitem.forwardflag"), 0));
            lm0Var.k((String) map.get(".dataitem.weburlitem.extraparam"));
            al0Var.f394862f = lm0Var;
        }
        al0Var.f394878y = h4.k(".dataitem", map);
        al0Var.f394879z = h4.m(".dataitem", map);
        al0Var.F = h4.w(".dataitem", map);
        al0Var.I = h4.s(".dataitem", map);
        al0Var.E = h4.q(".dataitem", map);
        al0Var.D = h4.q(".dataitem", map);
        tm2 tm2Var = new tm2();
        if (map.isEmpty()) {
            tm2Var.set(0, "");
            tm2Var.set(1, "");
            tm2Var.set(2, "");
            tm2Var.set(3, "");
            tm2Var.set(4, -1);
        } else {
            String str15 = (String) map.get(".dataitem.finderShareNameCard.username");
            if (str15 == null) {
                str15 = "";
            }
            tm2Var.set(0, str15);
            String str16 = (String) map.get(".dataitem.finderShareNameCard.nickname");
            if (str16 == null) {
                str16 = "";
            }
            tm2Var.set(1, str16);
            String str17 = (String) map.get(".dataitem.finderShareNameCard.avatar");
            if (str17 == null) {
                str17 = "";
            }
            tm2Var.set(2, str17);
            String str18 = (String) map.get(".dataitem.finderShareNameCard.authJob");
            if (str18 == null) {
                str18 = "";
            }
            tm2Var.set(3, str18);
            tm2Var.set(4, Integer.valueOf(x8.O((String) map.get(".dataitem.finderShareNameCard.authIcon"), -1)));
            String str19 = (String) map.get(".dataitem.finderShareNameCard.lastGMsgID");
            if (str19 == null) {
                str19 = "";
            }
            tm2Var.set(7, str19);
        }
        al0Var.A = tm2Var;
        nm2 nm2Var = new nm2();
        if (map.isEmpty()) {
            nm2Var.set(0, "");
            nm2Var.set(1, "");
            nm2Var.set(2, "");
            nm2Var.set(5, null);
        } else {
            String str20 = (String) map.get(".dataitem.finderContentColumnSharedItem.cardbuffer");
            if (str20 == null) {
                str20 = "";
            }
            nm2Var.set(5, new com.tencent.mm.protobuf.g(Base64.decode(str20, 0)));
            String str21 = (String) map.get(".dataitem.finderContentColumnSharedItem.iconUrl");
            if (str21 == null) {
                str21 = "";
            }
            String str22 = (String) map.get(".dataitem.finderContentColumnSharedItem.iconUrl_1");
            if (str22 == null) {
                str22 = "";
            }
            String str23 = (String) map.get(".dataitem.finderContentColumnSharedItem.iconUrl_2");
            if (str23 == null) {
                str23 = "";
            }
            String str24 = (String) map.get(".dataitem.finderContentColumnSharedItem.iconUrl_3");
            if (str24 == null) {
                str24 = "";
            }
            String[] strArrSplit = str21.split("&token");
            nm2Var.getList(3).add(strArrSplit[0]);
            LinkedList list = nm2Var.getList(4);
            if (strArrSplit.length > 1) {
                str2 = "&token" + strArrSplit[1];
            } else {
                str2 = "";
            }
            list.add(str2);
            String[] strArrSplit2 = str22.split("&token");
            nm2Var.getList(3).add(strArrSplit2[0]);
            LinkedList list2 = nm2Var.getList(4);
            if (strArrSplit2.length > 1) {
                str3 = "&token" + strArrSplit2[1];
            } else {
                str3 = "";
            }
            list2.add(str3);
            String[] strArrSplit3 = str23.split("&token");
            nm2Var.getList(3).add(strArrSplit3[0]);
            LinkedList list3 = nm2Var.getList(4);
            if (strArrSplit3.length > 1) {
                str4 = "&token" + strArrSplit3[1];
            } else {
                str4 = "";
            }
            list3.add(str4);
            String[] strArrSplit4 = str24.split("&token");
            nm2Var.getList(3).add(strArrSplit4[0]);
            LinkedList list4 = nm2Var.getList(4);
            if (strArrSplit4.length > 1) {
                str5 = "&token" + strArrSplit4[1];
            } else {
                str5 = "";
            }
            list4.add(str5);
            String str25 = (String) map.get(".dataitem.finderContentColumnSharedItem.cardId");
            if (str25 == null) {
                str25 = "";
            }
            nm2Var.set(0, str25);
            String str26 = (String) map.get(".dataitem.finderContentColumnSharedItem.title");
            if (str26 == null) {
                str26 = "";
            }
            nm2Var.set(1, str26);
            String str27 = (String) map.get(".dataitem.finderContentColumnSharedItem.secondTitle");
            nm2Var.set(2, str27 != null ? str27 : "");
        }
        al0Var.B = nm2Var;
        if (map.containsKey(".dataitem.productitem")) {
            sl0 sl0Var = new sl0();
            sl0Var.g((String) map.get(".dataitem.productitem.title"));
            sl0Var.d((String) map.get(".dataitem.productitem.desc"));
            sl0Var.f((String) map.get(".dataitem.productitem.thumburl"));
            sl0Var.e((String) map.get(".dataitem.productitem.productinfo"));
            sl0Var.i(x8.O((String) map.get(".dataitem.productitem.$type"), 0));
            al0Var.f394863g = sl0Var;
        }
        if (map.containsKey(".dataitem.tvitem")) {
            em0 em0Var = new em0();
            em0Var.g((String) map.get(".dataitem.tvitem.title"));
            em0Var.d((String) map.get(".dataitem.tvitem.desc"));
            em0Var.f((String) map.get(".dataitem.tvitem.thumburl"));
            em0Var.e((String) map.get(".dataitem.tvitem.tvinfo"));
            al0Var.f394864h = em0Var;
        }
        if (map.containsKey(".dataitem.appbranditem")) {
            wk0 wk0Var = new wk0();
            wk0Var.f413500d = (String) map.get(".dataitem.appbranditem.username");
            wk0Var.f413501e = (String) map.get(".dataitem.appbranditem.appid");
            wk0Var.f413502f = x8.O((String) map.get(".dataitem.appbranditem.pkgtype"), 0);
            wk0Var.f413503g = (String) map.get(".dataitem.appbranditem.iconurl");
            wk0Var.f413504h = x8.O((String) map.get(".dataitem.appbranditem.type"), 0);
            wk0Var.f413505i = (String) map.get(".dataitem.appbranditem.pagepath");
            wk0Var.f413506m = (String) map.get(".dataitem.appbranditem.sourcedisplayname");
            wk0Var.f413507n = x8.O((String) map.get(".dataitem.appbranditem.version"), 0);
            wk0Var.f413508o = x8.O((String) map.get(".dataitem.appbranditem.disableforward"), 0);
            wk0Var.f413512s = x8.O((String) map.get(".dataitem.appbranditem.showRelievedBuyFlag"), 0);
            wk0Var.f413510q = (String) map.get(".dataitem.appbranditem.messageextradata");
            wk0Var.f413511r = x8.O((String) map.get(".dataitem.appbranditem.subtype"), 0);
            al0Var.f394875v = wk0Var;
        }
        if (map.containsKey(".dataitem.weburlitem.appmsgshareitem")) {
            al0Var.f394876w = xz1.b.a(".dataitem.weburlitem.appmsgshareitem", map);
        }
        if (map.containsKey(".dataitem.favbrandmpvideo")) {
            al0Var.f394877x = xz1.b.b(".dataitem.favbrandmpvideo", map);
        }
        al0Var.C = gb.b(".dataitem", map);
        al0Var.G = ((m4) ((k9) bv4.n0.c(k9.class))).Ia(".dataitem", map);
        if (map.containsKey(".dataitem.liteappshareditem")) {
            hl0 hl0Var = new hl0();
            hl0Var.f400874q = (String) map.get(".dataitem.liteappshareditem.appId");
            hl0Var.f400873p = (String) map.get(".dataitem.liteappshareditem.query");
            hl0Var.f400872o = (String) map.get(".dataitem.liteappshareditem.path");
            hl0Var.f400875r = x8.O((String) map.get(".dataitem.liteappshareditem.source"), 0);
            hl0Var.f400876s = x8.O((String) map.get(".dataitem.liteappshareditem.isTransparent"), 0) == 1;
            hl0Var.f400877t = x8.O((String) map.get(".dataitem.liteappshareditem.forbidForward"), 0) == 1;
            al0Var.H = hl0Var;
        }
        al0Var.f394859J = h4.o(".dataitem", map);
        zk0Var.A1 = al0Var;
        return zk0Var;
    }
}
