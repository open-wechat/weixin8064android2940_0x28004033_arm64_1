package xz1;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayInputStream;
import java.util.LinkedList;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import kotlin.jvm.internal.o;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import pp2.h4;
import wq4.bm0;
import wq4.em0;
import wq4.gl0;
import wq4.hl0;
import wq4.il0;
import wq4.ll0;
import wq4.lm0;
import wq4.sl0;
import wq4.tl0;
import wq4.wk0;

/* loaded from: classes7.dex */
public abstract class c {
    public static tl0 a(tl0 tl0Var) {
        if (tl0Var == null) {
            return null;
        }
        tl0 tl0Var2 = new tl0();
        if (tl0Var.f410837e) {
            tl0Var2.o(tl0Var.f410836d);
        }
        if (tl0Var.f410839g) {
            tl0Var2.d(tl0Var.f410838f);
        }
        if (tl0Var.f410841i) {
            tl0Var2.i(tl0Var.f410840h);
        }
        if (tl0Var.f410843n) {
            tl0Var2.s(tl0Var.f410842m);
        }
        if (tl0Var.f410845p) {
            tl0Var2.f410844o = tl0Var.f410844o;
            tl0Var2.f410845p = true;
        }
        if (tl0Var.f410847r) {
            tl0Var2.p(tl0Var.f410846q);
        }
        if (tl0Var.f410849t) {
            tl0Var2.e(tl0Var.f410848s);
        }
        if (tl0Var.f410851v) {
            tl0Var2.f410850u = tl0Var.f410850u;
            tl0Var2.f410851v = true;
        }
        if (tl0Var.f410853x) {
            tl0Var2.c(tl0Var.f410852w);
        }
        if (tl0Var.f410855z) {
            tl0Var2.m(tl0Var.f410854y);
        }
        if (tl0Var.B) {
            tl0Var2.f(tl0Var.A);
        }
        if (tl0Var.D) {
            tl0Var2.r(tl0Var.C);
        }
        if (tl0Var.F) {
            tl0Var2.t(tl0Var.E);
        }
        if (tl0Var.H) {
            tl0Var2.k(tl0Var.G);
        }
        if (tl0Var.f410835J) {
            tl0Var2.b(tl0Var.I);
        }
        if (tl0Var.L) {
            tl0Var2.j(tl0Var.K);
        }
        if (tl0Var.N) {
            tl0Var2.g(tl0Var.M);
        }
        return tl0Var2;
    }

    public static void b(String str, tl0 tl0Var) {
        NodeList childNodes;
        tl0Var.f410838f.clear();
        try {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(str.getBytes())));
            document.normalize();
            NodeList elementsByTagName = document.getDocumentElement().getElementsByTagName("datalist");
            if (elementsByTagName == null || elementsByTagName.getLength() <= 0 || elementsByTagName.item(0) == null || (childNodes = elementsByTagName.item(0).getChildNodes()) == null || childNodes.getLength() <= 0) {
                return;
            }
            int length = childNodes.getLength();
            for (int i16 = 0; i16 < length; i16++) {
                try {
                    Node nodeItem = childNodes.item(i16);
                    String strB = da.b(nodeItem);
                    if (nodeItem instanceof Element) {
                        NodeList elementsByTagName2 = ((Element) nodeItem).getElementsByTagName("recordxml");
                        String strB2 = (elementsByTagName2 == null || elementsByTagName2.getLength() <= 0) ? null : da.b(elementsByTagName2.item(0).getFirstChild());
                        Map mapC = strB.trim().startsWith("<dataitem") ? da.c(strB, "dataitem", null) : null;
                        if (mapC != null) {
                            tl0Var.f410838f.add(a.e(str, mapC, strB2));
                        }
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.FavProtoItemParser", e16, null, new Object[0]);
                }
            }
        } catch (Exception e17) {
            m2.e("MicroMsg.FavProtoItemParser", "[parser] parseXML exception:%s", e17.toString());
        }
    }

    public static void c(String originXml, Map map, tl0 tl0Var) {
        int i16;
        int i17;
        tl0Var.p((String) map.get(".favitem.title"));
        tl0Var.e((String) map.get(".favitem.desc"));
        tl0Var.f410844o = (String) map.get(".favitem.remark");
        tl0Var.f410845p = true;
        tl0Var.f410850u = x8.U((String) map.get(".favitem.remark.$time"), 0L);
        tl0Var.f410851v = true;
        String str = (String) map.get(".favitem.edittime");
        tl0Var.t(x8.O((String) map.get(".favitem.version"), 0));
        tl0Var.f(x8.U(str, 0L));
        tl0Var.c(x8.O((String) map.get(".favitem.ctrlflag"), -1));
        bm0 bm0Var = tl0Var.f410836d;
        bm0Var.g(x8.O((String) map.get(".favitem.source.$sourcetype"), 0));
        bm0Var.i((String) map.get(".favitem.source.$sourceid"));
        if (x8.K0(bm0Var.f395709m)) {
            bm0Var.i((String) map.get(".favitem.source.sourceid"));
        }
        bm0Var.e((String) map.get(".favitem.source.fromusr"));
        bm0Var.j((String) map.get(".favitem.source.tousr"));
        bm0Var.f395711o = (String) map.get(".favitem.source.realchatname");
        bm0Var.f395712p = true;
        bm0Var.c(x8.U((String) map.get(".favitem.source.createtime"), 0L));
        bm0Var.f395715s = (String) map.get(".favitem.source.msgid");
        bm0Var.f395716t = true;
        bm0Var.d((String) map.get(".favitem.source.eventid"));
        bm0Var.b((String) map.get(".favitem.source.appid"));
        bm0Var.f((String) map.get(".favitem.source.link"));
        bm0Var.B = (String) map.get(".favitem.source.brandid");
        bm0Var.C = true;
        b(originXml, tl0Var);
        il0 il0Var = tl0Var.f410840h;
        if (!x8.K0((String) map.get(".favitem.locitem.label"))) {
            il0Var.w((String) map.get(".favitem.locitem.label"));
        }
        if (!x8.K0((String) map.get(".favitem.locitem.poiname"))) {
            il0Var.E((String) map.get(".favitem.locitem.poiname"));
        }
        String str2 = (String) map.get(".favitem.locitem.lng");
        if (!x8.K0(str2)) {
            il0Var.y(x8.F(str2, 0.0d));
        }
        String str3 = (String) map.get(".favitem.locitem.lat");
        if (!x8.K0(str3)) {
            il0Var.x(x8.F(str3, 0.0d));
        }
        String str4 = (String) map.get(".favitem.locitem.scale");
        if (!x8.K0(str4)) {
            if (str4.indexOf(46) != -1) {
                il0Var.G(x8.O(str4.substring(0, str4.indexOf(46)), -1));
            } else {
                il0Var.G(x8.O(str4, -1));
            }
        }
        if (!x8.K0((String) map.get(".favitem.locitem.poiid"))) {
            il0Var.D((String) map.get(".favitem.locitem.poiid"));
        }
        if (!x8.K0((String) map.get(".favitem.locitem.poiCategoryTips"))) {
            il0Var.A((String) map.get(".favitem.locitem.poiCategoryTips"));
        }
        if (!x8.K0((String) map.get(".favitem.locitem.poiBusinessHour"))) {
            il0Var.z((String) map.get(".favitem.locitem.poiBusinessHour"));
        }
        if (!x8.K0((String) map.get(".favitem.locitem.poiPhone"))) {
            il0Var.B((String) map.get(".favitem.locitem.poiPhone"));
        }
        String str5 = (String) map.get(".favitem.locitem.poiPriceTips");
        if (!x8.K0(str5)) {
            il0Var.C(x8.K(str5, 0.0f));
        }
        String str6 = (String) map.get(".favitem.locitem.isfrompoilist");
        if (!x8.K0(str6)) {
            il0Var.u(x8.O(str6, 0) == 1);
        }
        il0Var.s((String) map.get(".favitem.locitem.buildingId"));
        il0Var.t((String) map.get(".favitem.locitem.floorName"));
        lm0 lm0Var = tl0Var.f410842m;
        lm0Var.i((String) map.get(".favitem.weburlitem.clean_url"));
        lm0Var.j((String) map.get(".favitem.weburlitem.pagedesc"));
        lm0Var.p((String) map.get(".favitem.weburlitem.pagethumb_url"));
        lm0Var.r((String) map.get(".favitem.weburlitem.pagetitle"));
        lm0Var.o(x8.O((String) map.get(".favitem.weburlitem.opencache"), 0));
        lm0Var.f404228q = x8.O((String) map.get(".favitem.weburlitem.contentattr"), 0);
        lm0Var.f404229r = true;
        lm0Var.f404230s = (String) map.get(".favitem.weburlitem.canvasPageXml");
        lm0Var.f404231t = true;
        lm0Var.s((String) map.get(".favitem.weburlitem.wsVideoFlowXml"));
        lm0Var.m(x8.O((String) map.get(".favitem.weburlitem.forwardflag"), 0));
        lm0Var.k((String) map.get(".favitem.weburlitem.extraparam"));
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        try {
            LinkedList linkedList = new LinkedList();
            Document document = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(originXml.getBytes())));
            document.normalize();
            NodeList elementsByTagName = document.getDocumentElement().getElementsByTagName("excerptlist");
            if (elementsByTagName != null && elementsByTagName.getLength() > 0 && elementsByTagName.item(0) != null) {
                NodeList childNodes = elementsByTagName.item(0).getChildNodes();
                int length = childNodes.getLength();
                for (int i18 = 0; i18 < length; i18++) {
                    try {
                        Node nodeItem = childNodes.item(i18);
                        String strB = da.b(nodeItem);
                        if (nodeItem instanceof Element) {
                            Map mapC = strB.trim().startsWith("<excerptitem") ? da.c(strB, "excerptitem", null) : null;
                            if (mapC != null) {
                                gl0 gl0Var = new gl0();
                                gl0Var.f400017e = (String) mapC.get(".excerptitem.content");
                                gl0Var.f400016d = (String) mapC.get(".excerptitem.excerptkey");
                                gl0Var.f400018f = (String) mapC.get(".excerptitem.excerpturl");
                                linkedList.add(gl0Var);
                            }
                        }
                    } catch (Exception e16) {
                        m2.n("MicroMsg.FavUrlItemParser", e16, null, new Object[0]);
                    }
                }
            }
            lm0Var.f404236y = linkedList;
            lm0Var.f404237z = true;
        } catch (Exception e17) {
            m2.e("MicroMsg.FavUrlItemParser", "[setUrlItem] parseXML exception:%s", e17.toString());
        }
        o.g(originXml, "originXml");
        hl0 hl0Var = tl0Var.P;
        hl0Var.f400864d = (String) map.get(".favitem.liteappitem.fallbackurl");
        String str7 = (String) map.get(".favitem.liteappitem.bizId");
        if (str7 == null) {
            str7 = (String) map.get(".favitem.liteappitem.subtype");
        }
        hl0Var.f400865e = x8.O(str7, -1);
        hl0Var.f400867g = (String) map.get(".favitem.liteappitem.nickname");
        hl0Var.f400869i = (String) map.get(".favitem.liteappitem.title");
        hl0Var.f400870m = (String) map.get(".favitem.liteappitem.des");
        hl0Var.f400871n = x8.O((String) map.get(".favitem.liteappitem.jumptype"), -1);
        hl0Var.f400873p = (String) map.get(".favitem.liteappitem.query");
        hl0Var.f400872o = (String) map.get(".favitem.liteappitem.page");
        if (((String) map.get(".favitem.liteappitem.mediatype")) == null) {
        }
        hl0Var.f400868h = x8.O((String) map.get(".favitem.liteappitem.mediatype"), 0);
        String str8 = (String) map.get(".favitem.liteappitem.pagepath");
        if (str8 == null) {
            str8 = (String) map.get(".favitem.liteappitem.page");
        }
        hl0Var.f400872o = str8;
        String str9 = (String) map.get(".favitem.liteappitem.thumburl");
        if (str9 == null) {
            str9 = (String) map.get(".favitem.liteappitem.thumbUrl");
        }
        hl0Var.f400866f = str9;
        String str10 = (String) map.get(".favitem.liteappitem.appid");
        if (str10 == null) {
            str10 = (String) map.get(".favitem.liteappitem.appId");
        }
        String str11 = (String) map.get(".favitem.liteappitem.istransparent");
        if (str11 != null) {
            i16 = 0;
            i17 = 1;
            hl0Var.f400876s = x8.O(str11, 0) == 1;
        } else {
            i16 = 0;
            i17 = 1;
        }
        String str12 = (String) map.get(".favitem.liteappitem.forbidforward");
        if (str12 != null) {
            hl0Var.f400877t = x8.O(str12, i16) == i17;
        }
        hl0Var.f400874q = str10;
        String strValueOf = "";
        int i19 = 0;
        while (true) {
            if (map.get(".favitem.liteappitem.excerptlist.excerptitem" + strValueOf) == null) {
                break;
            }
            gl0 gl0Var2 = new gl0();
            gl0Var2.f400016d = (String) map.get(".favitem.liteappitem.excerptlist.excerptitem" + strValueOf + ".excerptkey");
            gl0Var2.f400018f = (String) map.get(".favitem.liteappitem.excerptlist.excerptitem" + strValueOf + ".excerpturl");
            gl0Var2.f400017e = (String) map.get(".favitem.liteappitem.excerptlist.excerptitem" + strValueOf + ".content");
            if (!x8.K0(gl0Var2.f400016d) && !x8.K0(gl0Var2.f400017e) && !x8.K0(gl0Var2.f400018f)) {
                hl0Var.f400878u.add(gl0Var2);
            }
            i19++;
            if (i19 > 0) {
                strValueOf = String.valueOf(i19);
            }
        }
        tl0Var.g(h4.k(".favitem", map));
        tl0Var.Q = h4.o(".favitem", map);
        if (tl0Var.K != null) {
            tl0Var.j(b.a(".favitem.weburlitem.appmsgshareitem", map));
        }
        sl0 sl0Var = tl0Var.f410854y;
        sl0Var.g((String) map.get(".favitem.productitem.producttitle"));
        sl0Var.d((String) map.get(".favitem.productitem.productdesc"));
        sl0Var.f((String) map.get(".favitem.productitem.productthumb_url"));
        sl0Var.e((String) map.get(".favitem.productitem.productinfo"));
        sl0Var.i(x8.O((String) map.get(".favitem.productitem.$type"), 0));
        em0 em0Var = tl0Var.C;
        em0Var.g((String) map.get(".favitem.tvitem.tvtitle"));
        em0Var.d((String) map.get(".favitem.tvitem.tvdesc"));
        em0Var.f((String) map.get(".favitem.tvitem.tvthumb_url"));
        em0Var.e((String) map.get(".favitem.tvitem.tvinfo"));
        ll0 ll0Var = tl0Var.G;
        ll0Var.f404199d = (String) map.get(".favitem.noteinfo.noteauthor");
        ll0Var.f404200e = (String) map.get(".favitem.noteinfo.noteeditor");
        if (map.containsKey(".favitem.appbranditem")) {
            wk0 wk0Var = new wk0();
            wk0Var.f413500d = (String) map.get(".favitem.appbranditem.username");
            wk0Var.f413501e = (String) map.get(".favitem.appbranditem.appid");
            wk0Var.f413502f = x8.O((String) map.get(".favitem.appbranditem.pkgtype"), 0);
            wk0Var.f413503g = (String) map.get(".favitem.appbranditem.iconurl");
            wk0Var.f413504h = x8.O((String) map.get(".favitem.appbranditem.type"), 0);
            wk0Var.f413505i = (String) map.get(".favitem.appbranditem.pagepath");
            wk0Var.f413506m = (String) map.get(".favitem.appbranditem.sourcedisplayname");
            wk0Var.f413507n = x8.O((String) map.get(".favitem.appbranditem.version"), 0);
            wk0Var.f413508o = x8.O((String) map.get(".favitem.appbranditem.disableforward"), 0);
            wk0Var.f413509p = x8.O((String) map.get(".favitem.appbranditem.tradingguaranteeflag"), 0);
            wk0Var.f413512s = x8.O((String) map.get(".favitem.appbranditem.showRelievedBuyFlag"), 0);
            wk0Var.f413510q = (String) map.get(".favitem.appbranditem.messageextradata");
            wk0Var.f413511r = x8.O((String) map.get(".favitem.appbranditem.subtype"), 0);
            tl0Var.b(wk0Var);
        }
        if (tl0Var.K != null) {
            tl0Var.j(b.a(".favitem.weburlitem.appmsgshareitem", map));
        }
    }
}
