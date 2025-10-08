package xz1;

import bv4.n0;
import com.tencent.mm.pluginsdk.model.t1;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import pa0.m4;
import pp2.gb;
import pp2.h4;
import r74.g;
import vj.k9;
import vz1.o1;
import vz1.r1;
import vz1.u3;
import wq4.a96;
import wq4.al0;
import wq4.bl0;
import wq4.cl0;
import wq4.em0;
import wq4.gl0;
import wq4.il0;
import wq4.jl0;
import wq4.lm0;
import wq4.om2;
import wq4.rh4;
import wq4.s12;
import wq4.sl0;
import wq4.um2;
import wq4.wk0;
import wq4.wm2;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class a {
    public static void a(al0 al0Var, StringBuffer stringBuffer) {
        wk0 wk0Var;
        if (al0Var == null || (wk0Var = al0Var.f394875v) == null || wk0Var == null) {
            return;
        }
        stringBuffer.append("<appbranditem>");
        stringBuffer.append("<username>");
        stringBuffer.append(x8.p(wk0Var.f413500d));
        stringBuffer.append("</username>");
        stringBuffer.append("<appid>");
        stringBuffer.append(x8.p(wk0Var.f413501e));
        stringBuffer.append("</appid>");
        stringBuffer.append("<pkgtype>");
        stringBuffer.append(wk0Var.f413502f);
        stringBuffer.append("</pkgtype>");
        stringBuffer.append("<iconurl>");
        stringBuffer.append(x8.p(wk0Var.f413503g));
        stringBuffer.append("</iconurl>");
        stringBuffer.append("<type>");
        stringBuffer.append(wk0Var.f413504h);
        stringBuffer.append("</type>");
        stringBuffer.append("<pagepath>");
        stringBuffer.append(x8.p(wk0Var.f413505i));
        stringBuffer.append("</pagepath>");
        stringBuffer.append("<sourcedisplayname>");
        stringBuffer.append(x8.p(wk0Var.f413506m));
        stringBuffer.append("</sourcedisplayname>");
        stringBuffer.append("<version>");
        stringBuffer.append(wk0Var.f413507n);
        stringBuffer.append("</version>");
        stringBuffer.append("<disableforward>");
        stringBuffer.append(wk0Var.f413508o);
        stringBuffer.append("</disableforward>");
        stringBuffer.append("<tradingguaranteeflag>");
        stringBuffer.append(wk0Var.f413509p);
        stringBuffer.append("</tradingguaranteeflag>");
        stringBuffer.append("<showRelievedBuyFlag>");
        stringBuffer.append(wk0Var.f413512s);
        stringBuffer.append("</showRelievedBuyFlag>");
        stringBuffer.append("<messageextradata>");
        stringBuffer.append(String.format("<![CDATA[%s]]>", wk0Var.f413510q));
        stringBuffer.append("</messageextradata>");
        stringBuffer.append("<subtype>");
        stringBuffer.append(wk0Var.f413511r);
        stringBuffer.append("</subtype>");
        stringBuffer.append("</appbranditem>");
    }

    public static void b(String str, Map map, al0 al0Var) {
        jl0 jl0VarA = b.a(str + ".weburlitem.appmsgshareitem", map);
        if (al0Var == null || jl0VarA == null) {
            return;
        }
        al0Var.f394876w = jl0VarA;
    }

    public static void c(String str, Map map, al0 al0Var) {
        jl0 jl0VarB = b.b(str + ".favbrandmpvideo", map);
        if (al0Var == null || jl0VarB == null) {
            return;
        }
        al0Var.f394877x = jl0VarB;
    }

    public static String d(List list) {
        em0 em0Var;
        sl0 sl0Var;
        jl0 jl0Var;
        wm2 wm2Var;
        wm2 wm2Var2;
        s12 s12Var;
        a96 a96Var;
        rh4 rh4Var;
        om2 om2Var;
        um2 um2Var;
        lm0 lm0Var;
        LinkedList linkedList;
        il0 il0Var;
        bl0 bl0Var;
        al0 al0Var;
        lm0 lm0Var2;
        if (list == null || list.size() == 0) {
            return "";
        }
        int size = list.size();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<datalist count='");
        stringBuffer.append(size);
        stringBuffer.append("'>");
        for (int i16 = 0; i16 < size; i16++) {
            zk0 zk0Var = (zk0) list.get(i16);
            stringBuffer.append("<dataitem ");
            if (zk0Var.f416073J) {
                stringBuffer.append("datatype='");
                stringBuffer.append(zk0Var.I);
                stringBuffer.append("'");
            }
            if (zk0Var.f416119x1) {
                stringBuffer.append(" datastatus='");
                stringBuffer.append(zk0Var.f416116w1);
                stringBuffer.append("'");
            }
            if (zk0Var.U && zk0Var.T != null) {
                stringBuffer.append(" dataid='");
                stringBuffer.append(zk0Var.T);
                stringBuffer.append("'");
            }
            if (zk0Var.H1 && zk0Var.G1 != null) {
                stringBuffer.append(" htmlid='");
                stringBuffer.append(x8.p(zk0Var.G1));
                stringBuffer.append("'");
            }
            if (zk0Var.P1) {
                stringBuffer.append(" dataillegaltype='");
                stringBuffer.append(zk0Var.O1);
                stringBuffer.append("'");
            }
            if (zk0Var.f416101p1 && zk0Var.f416091l1 != null) {
                stringBuffer.append(" datasourceid='");
                stringBuffer.append(x8.p(zk0Var.f416091l1));
                stringBuffer.append("'");
            }
            stringBuffer.append(">");
            if (zk0Var.L && zk0Var.K != null) {
                stringBuffer.append("<datafmt>");
                stringBuffer.append(x8.p(zk0Var.K));
                stringBuffer.append("</datafmt>");
            }
            if (zk0Var.f416079e && zk0Var.f416077d != null) {
                stringBuffer.append("<datatitle>");
                stringBuffer.append(x8.p(zk0Var.f416077d));
                stringBuffer.append("</datatitle>");
            }
            if (zk0Var.f416083g && zk0Var.f416081f != null) {
                stringBuffer.append("<datadesc>");
                stringBuffer.append(x8.p(zk0Var.f416081f));
                stringBuffer.append("</datadesc>");
            }
            if (zk0Var.f416087i && zk0Var.f416085h != null) {
                stringBuffer.append("<cdn_thumburl>");
                stringBuffer.append(x8.p(zk0Var.f416085h));
                stringBuffer.append("</cdn_thumburl>");
            }
            if (zk0Var.f416099p) {
                stringBuffer.append("<thumb_width>");
                stringBuffer.append(zk0Var.f416097o);
                stringBuffer.append("</thumb_width>");
            }
            if (zk0Var.f416105r) {
                stringBuffer.append("<thumb_height>");
                stringBuffer.append(zk0Var.f416103q);
                stringBuffer.append("</thumb_height>");
            }
            if (zk0Var.f416109t && zk0Var.f416107s != null) {
                stringBuffer.append("<cdn_dataurl>");
                stringBuffer.append(x8.p(zk0Var.f416107s));
                stringBuffer.append("</cdn_dataurl>");
            }
            if (zk0Var.f416095n && zk0Var.f416093m != null) {
                stringBuffer.append("<cdn_thumbkey>");
                stringBuffer.append(x8.p(zk0Var.f416093m));
                stringBuffer.append("</cdn_thumbkey>");
            }
            if (zk0Var.f416113v && zk0Var.f416111u != null) {
                stringBuffer.append("<cdn_datakey>");
                stringBuffer.append(x8.p(zk0Var.f416111u));
                stringBuffer.append("</cdn_datakey>");
            }
            if (zk0Var.f416117x) {
                stringBuffer.append("<cdn_encryver>");
                stringBuffer.append(zk0Var.f416115w);
                stringBuffer.append("</cdn_encryver>");
            }
            if (zk0Var.f416123z) {
                stringBuffer.append("<duration>");
                stringBuffer.append(zk0Var.f416120y);
                stringBuffer.append("</duration>");
            }
            if (zk0Var.B && zk0Var.A != null) {
                stringBuffer.append("<stream_weburl>");
                stringBuffer.append(x8.p(zk0Var.A));
                stringBuffer.append("</stream_weburl>");
            }
            if (zk0Var.f416080e2 && zk0Var.f416078d2 != null) {
                stringBuffer.append("<songalbumurl>");
                stringBuffer.append(x8.p(zk0Var.f416078d2));
                stringBuffer.append("</songalbumurl>");
            }
            if (zk0Var.f416084g2 && zk0Var.f416082f2 != null) {
                stringBuffer.append("<songlyric>");
                stringBuffer.append(x8.p(zk0Var.f416082f2));
                stringBuffer.append("</songlyric>");
            }
            if (zk0Var.D && zk0Var.C != null) {
                stringBuffer.append("<stream_dataurl>");
                stringBuffer.append(x8.p(zk0Var.C));
                stringBuffer.append("</stream_dataurl>");
            }
            if (zk0Var.F && zk0Var.E != null) {
                stringBuffer.append("<stream_lowbandurl>");
                stringBuffer.append(x8.p(zk0Var.E));
                stringBuffer.append("</stream_lowbandurl>");
            }
            if (zk0Var.H && zk0Var.G != null) {
                stringBuffer.append("<dataext>");
                stringBuffer.append(x8.p(zk0Var.G));
                stringBuffer.append("</dataext>");
            }
            if (zk0Var.N && zk0Var.M != null) {
                stringBuffer.append("<fullmd5>");
                stringBuffer.append(zk0Var.M);
                stringBuffer.append("</fullmd5>");
            }
            if (zk0Var.Q && zk0Var.P != null) {
                stringBuffer.append("<head256md5>");
                stringBuffer.append(zk0Var.P);
                stringBuffer.append("</head256md5>");
            }
            if (zk0Var.S) {
                stringBuffer.append("<fullsize>");
                stringBuffer.append(zk0Var.R);
                stringBuffer.append("</fullsize>");
            }
            if (zk0Var.Y && zk0Var.X != null) {
                stringBuffer.append("<thumbfullmd5>");
                stringBuffer.append(zk0Var.X);
                stringBuffer.append("</thumbfullmd5>");
            }
            if (zk0Var.f416100p0 && zk0Var.Z != null) {
                stringBuffer.append("<thumbhead256md5>");
                stringBuffer.append(zk0Var.Z);
                stringBuffer.append("</thumbhead256md5>");
            }
            if (zk0Var.f416121y0) {
                stringBuffer.append("<thumbfullsize>");
                stringBuffer.append(zk0Var.f416118x0);
                stringBuffer.append("</thumbfullsize>");
            }
            if (zk0Var.f416106r1 && zk0Var.f416104q1 != null) {
                stringBuffer.append("<stream_videoid>");
                stringBuffer.append(x8.p(zk0Var.f416104q1));
                stringBuffer.append("</stream_videoid>");
            }
            if (zk0Var.f416124z1 && zk0Var.f416122y1 != null) {
                stringBuffer.append("<datasrctitle>");
                stringBuffer.append(x8.p(zk0Var.f416122y1));
                stringBuffer.append("</datasrctitle>");
            }
            if (zk0Var.C1 && zk0Var.B1 != null) {
                stringBuffer.append("<datasrcname>");
                stringBuffer.append(x8.p(zk0Var.B1));
                stringBuffer.append("</datasrcname>");
            }
            if (zk0Var.E1 && zk0Var.D1 != null) {
                stringBuffer.append("<datasrctime>");
                stringBuffer.append(x8.p(zk0Var.D1));
                stringBuffer.append("</datasrctime>");
            }
            if (zk0Var.L1 && zk0Var.K1 != null && ((al0Var = zk0Var.A1) == null || (lm0Var2 = al0Var.f394862f) == null || lm0Var2.computeSize() == 0)) {
                stringBuffer.append("<canvasPageXml>");
                stringBuffer.append(x8.p(zk0Var.K1));
                stringBuffer.append("</canvasPageXml>");
            }
            if (zk0Var.J1 && zk0Var.I1 != null) {
                stringBuffer.append("<statextstr>");
                stringBuffer.append(x8.p(zk0Var.I1));
                stringBuffer.append("</statextstr>");
            }
            if (zk0Var.R1 && zk0Var.Q1 != null) {
                stringBuffer.append("<recordxml>");
                stringBuffer.append(zk0Var.Q1);
                stringBuffer.append("</recordxml>");
            }
            if (zk0Var.f416088i2 && zk0Var.f416086h2 != null) {
                stringBuffer.append("<messageuuid>");
                stringBuffer.append(x8.p(zk0Var.f416086h2));
                stringBuffer.append("</messageuuid>");
            }
            if (zk0Var.f416090k2) {
                stringBuffer.append("<fromnewmsgid>");
                stringBuffer.append(zk0Var.f416089j2);
                stringBuffer.append("</fromnewmsgid>");
            }
            if (zk0Var.f416076c2) {
                stringBuffer.append("<sourceheadurl>");
                stringBuffer.append(x8.p(zk0Var.f416075b2));
                stringBuffer.append("</sourceheadurl>");
            }
            if (zk0Var.f416098o2) {
                stringBuffer.append("<filetype>");
                stringBuffer.append(zk0Var.f416096n2);
                stringBuffer.append("</filetype>");
            }
            if (zk0Var.f416094m2) {
                stringBuffer.append("<thumbfiletype>");
                stringBuffer.append(zk0Var.f416092l2);
                stringBuffer.append("</thumbfiletype>");
            }
            if (zk0Var.f416074a2) {
                stringBuffer.append("<datasrcnamepost>");
                stringBuffer.append(zk0Var.Z1);
                stringBuffer.append("</datasrcnamepost>");
            }
            cl0 cl0Var = zk0Var.F1;
            if (cl0Var != null) {
                stringBuffer.append("<streamvideo>");
                stringBuffer.append("<streamvideourl>");
                stringBuffer.append(x8.p(cl0Var.f396531d));
                stringBuffer.append("</streamvideourl>");
                stringBuffer.append("<streamvideototaltime>");
                stringBuffer.append(cl0Var.f396532e);
                stringBuffer.append("</streamvideototaltime>");
                stringBuffer.append("<streamvideotitle>");
                stringBuffer.append(x8.p(cl0Var.f396535h));
                stringBuffer.append("</streamvideotitle>");
                stringBuffer.append("<streamvideowording>");
                stringBuffer.append(x8.p(cl0Var.f396533f));
                stringBuffer.append("</streamvideowording>");
                stringBuffer.append("<streamvideoweburl>");
                stringBuffer.append(x8.p(cl0Var.f396534g));
                stringBuffer.append("</streamvideoweburl>");
                stringBuffer.append("<streamvideoaduxinfo>");
                stringBuffer.append(x8.p(cl0Var.f396537m));
                stringBuffer.append("</streamvideoaduxinfo>");
                stringBuffer.append("<streamvideopublishid>");
                stringBuffer.append(x8.p(cl0Var.f396538n));
                stringBuffer.append("</streamvideopublishid>");
                stringBuffer.append("</streamvideo>");
            }
            al0 al0Var2 = zk0Var.A1;
            if (al0Var2 != null && (bl0Var = al0Var2.f394860d) != null && bl0Var.computeSize() != 0) {
                bl0 bl0Var2 = al0Var2.f394860d;
                stringBuffer.append("<dataitemsource");
                if (bl0Var2.f395663e) {
                    stringBuffer.append(" sourcetype='");
                    stringBuffer.append(bl0Var2.f395662d);
                    stringBuffer.append("'");
                }
                if (bl0Var2.f395669n) {
                    stringBuffer.append(" sourceid='");
                    stringBuffer.append(bl0Var2.f395668m);
                    stringBuffer.append("'");
                }
                stringBuffer.append(">");
                if (bl0Var2.f395665g) {
                    stringBuffer.append("<fromusr>");
                    stringBuffer.append(x8.p(bl0Var2.f395664f));
                    stringBuffer.append("</fromusr>");
                }
                if (bl0Var2.f395667i) {
                    stringBuffer.append("<tousr>");
                    stringBuffer.append(x8.p(bl0Var2.f395666h));
                    stringBuffer.append("</tousr>");
                }
                if (bl0Var2.f395671p) {
                    stringBuffer.append("<realchatname>");
                    stringBuffer.append(x8.p(bl0Var2.f395670o));
                    stringBuffer.append("</realchatname>");
                }
                if (bl0Var2.f395675t) {
                    stringBuffer.append("<msgid>");
                    stringBuffer.append(bl0Var2.f395674s);
                    stringBuffer.append("</msgid>");
                }
                if (bl0Var2.f395677v) {
                    stringBuffer.append("<eventid>");
                    stringBuffer.append(bl0Var2.f395676u);
                    stringBuffer.append("</eventid>");
                }
                if (bl0Var2.f395679x) {
                    stringBuffer.append("<appid>");
                    stringBuffer.append(bl0Var2.f395678w);
                    stringBuffer.append("</appid>");
                }
                if (bl0Var2.f395681z) {
                    stringBuffer.append("<link>");
                    stringBuffer.append(x8.p(bl0Var2.f395680y));
                    stringBuffer.append("</link>");
                }
                if (bl0Var2.C) {
                    stringBuffer.append("<brandid>");
                    stringBuffer.append(x8.p(bl0Var2.B));
                    stringBuffer.append("</brandid>");
                }
                stringBuffer.append("</dataitemsource>");
            }
            al0 al0Var3 = zk0Var.A1;
            if (al0Var3 != null && (il0Var = al0Var3.f394861e) != null && il0Var.computeSize() != 0) {
                il0 il0Var2 = al0Var3.f394861e;
                stringBuffer.append("<locitem>");
                if (il0Var2.f401694n) {
                    stringBuffer.append("<label>");
                    stringBuffer.append(x8.p(il0Var2.f401693m));
                    stringBuffer.append("</label>");
                }
                if (il0Var2.f401690g) {
                    stringBuffer.append("<lat>");
                    stringBuffer.append(il0Var2.f401689f);
                    stringBuffer.append("</lat>");
                }
                if (il0Var2.f401688e) {
                    stringBuffer.append("<lng>");
                    stringBuffer.append(il0Var2.f401687d);
                    stringBuffer.append("</lng>");
                }
                if (il0Var2.f401692i) {
                    stringBuffer.append("<scale>");
                    stringBuffer.append(il0Var2.f401691h);
                    stringBuffer.append("</scale>");
                }
                if (il0Var2.f401696p) {
                    stringBuffer.append("<poiname>");
                    stringBuffer.append(il0Var2.f401695o);
                    stringBuffer.append("</poiname>");
                }
                if (il0Var2.f401698r) {
                    stringBuffer.append("<poiid>");
                    stringBuffer.append(il0Var2.f401697q);
                    stringBuffer.append("</poiid>");
                }
                if (il0Var2.f401700t) {
                    stringBuffer.append("<poiCategoryTips>");
                    stringBuffer.append(il0Var2.f401699s);
                    stringBuffer.append("</poiCategoryTips>");
                }
                if (il0Var2.f401702v) {
                    stringBuffer.append("<poiBusinessHour>");
                    stringBuffer.append(il0Var2.f401701u);
                    stringBuffer.append("</poiBusinessHour>");
                }
                if (il0Var2.f401704x) {
                    stringBuffer.append("<poiPhone>");
                    stringBuffer.append(il0Var2.f401703w);
                    stringBuffer.append("</poiPhone>");
                }
                if (il0Var2.f401706z) {
                    stringBuffer.append("<poiPriceTips>");
                    stringBuffer.append(il0Var2.f401705y);
                    stringBuffer.append("</poiPriceTips>");
                }
                if (il0Var2.B) {
                    stringBuffer.append("<isfrompoilist>");
                    stringBuffer.append(il0Var2.A ? "1" : "0");
                    stringBuffer.append("</isfrompoilist>");
                }
                if (il0Var2.D) {
                    stringBuffer.append("<buildingId>");
                    stringBuffer.append(il0Var2.C);
                    stringBuffer.append("</buildingId>");
                }
                if (il0Var2.F) {
                    stringBuffer.append("<floorName>");
                    stringBuffer.append(il0Var2.E);
                    stringBuffer.append("</floorName>");
                }
                stringBuffer.append("</locitem>");
            }
            al0 al0Var4 = zk0Var.A1;
            if (al0Var4 != null && (lm0Var = al0Var4.f394862f) != null && lm0Var.computeSize() != 0) {
                lm0 lm0Var3 = al0Var4.f394862f;
                stringBuffer.append("<weburlitem>");
                if (lm0Var3.f404223i) {
                    stringBuffer.append("<clean_url>");
                    stringBuffer.append(x8.p(lm0Var3.f404222h));
                    stringBuffer.append("</clean_url>");
                }
                if (lm0Var3.f404221g) {
                    stringBuffer.append("<pagedesc>");
                    stringBuffer.append(x8.p(lm0Var3.f404220f));
                    stringBuffer.append("</pagedesc>");
                }
                if (lm0Var3.f404225n) {
                    stringBuffer.append("<pagethumb_url>");
                    stringBuffer.append(x8.p(lm0Var3.f404224m));
                    stringBuffer.append("</pagethumb_url>");
                }
                if (lm0Var3.f404219e) {
                    stringBuffer.append("<pagetitle>");
                    stringBuffer.append(x8.p(lm0Var3.f404218d));
                    stringBuffer.append("</pagetitle>");
                }
                if (lm0Var3.f404227p) {
                    stringBuffer.append("<opencache>");
                    stringBuffer.append(lm0Var3.f404226o);
                    stringBuffer.append("</opencache>");
                }
                if (lm0Var3.f404229r) {
                    stringBuffer.append("<contentattr>");
                    stringBuffer.append(lm0Var3.f404228q);
                    stringBuffer.append("</contentattr>");
                }
                if (lm0Var3.f404231t) {
                    stringBuffer.append("<canvasPageXml>");
                    stringBuffer.append(x8.p(lm0Var3.f404230s));
                    stringBuffer.append("</canvasPageXml>");
                }
                if (lm0Var3.B) {
                    stringBuffer.append("<extraparam>");
                    stringBuffer.append(x8.p(lm0Var3.A));
                    stringBuffer.append("</extraparam>");
                }
                if (lm0Var3.f404233v) {
                    stringBuffer.append("<wsVideoFlowXml>");
                    stringBuffer.append(x8.p(lm0Var3.f404232u));
                    stringBuffer.append("</wsVideoFlowXml>");
                }
                stringBuffer.append("<forwardflag>");
                stringBuffer.append(lm0Var3.f404234w);
                stringBuffer.append("</forwardflag>");
                if (lm0Var3.f404237z && (linkedList = lm0Var3.f404236y) != null && linkedList.size() != 0) {
                    stringBuffer.append("<excerptlist>");
                    for (int i17 = 0; i17 < lm0Var3.f404236y.size(); i17++) {
                        gl0 gl0Var = (gl0) lm0Var3.f404236y.get(i17);
                        stringBuffer.append("<excerptitem>");
                        stringBuffer.append("<content>");
                        stringBuffer.append(x8.p(gl0Var.f400017e));
                        stringBuffer.append("</content>");
                        stringBuffer.append("<excerptkey>");
                        stringBuffer.append(x8.p(gl0Var.f400016d));
                        stringBuffer.append("</excerptkey>");
                        stringBuffer.append("<excerpturl>");
                        stringBuffer.append(x8.p(gl0Var.f400018f));
                        stringBuffer.append("</excerpturl>");
                        stringBuffer.append("</excerptitem>");
                    }
                    stringBuffer.append("</excerptlist>");
                }
                jl0 jl0Var2 = al0Var4.f394876w;
                if (jl0Var2 != null) {
                    stringBuffer.append(b.c(jl0Var2));
                }
                stringBuffer.append("</weburlitem>");
            }
            al0 al0Var5 = zk0Var.A1;
            if (al0Var5 != null && (um2Var = al0Var5.f394878y) != null) {
                stringBuffer.append(h4.f(um2Var));
            }
            al0 al0Var6 = zk0Var.A1;
            if (al0Var6 != null && (om2Var = al0Var6.f394859J) != null) {
                stringBuffer.append(h4.e(om2Var));
            }
            al0 al0Var7 = zk0Var.A1;
            if (al0Var7 != null && (rh4Var = al0Var7.C) != null) {
                stringBuffer.append(gb.a(rh4Var));
            }
            al0 al0Var8 = zk0Var.A1;
            if (al0Var8 != null && (a96Var = al0Var8.G) != null) {
                ((m4) ((k9) n0.c(k9.class))).getClass();
                stringBuffer.append(g.a(a96Var));
            }
            al0 al0Var9 = zk0Var.A1;
            if (al0Var9 != null && (s12Var = al0Var9.f394879z) != null) {
                stringBuffer.append(h4.c(s12Var));
            }
            al0 al0Var10 = zk0Var.A1;
            if (al0Var10 != null && (wm2Var2 = al0Var10.E) != null) {
                stringBuffer.append(h4.h(wm2Var2));
            }
            al0 al0Var11 = zk0Var.A1;
            if (al0Var11 != null && (wm2Var = al0Var11.D) != null) {
                stringBuffer.append(h4.h(wm2Var));
            }
            al0 al0Var12 = zk0Var.A1;
            if (al0Var12 != null && (jl0Var = al0Var12.f394877x) != null) {
                StringBuffer stringBuffer2 = new StringBuffer("<favbrandmpvideo><vid>");
                stringBuffer2.append(x8.p(jl0Var.f402509m));
                stringBuffer2.append("</vid><videourl>");
                stringBuffer2.append(x8.p(jl0Var.f402516t));
                stringBuffer2.append("</videourl><mpurl>");
                stringBuffer2.append(x8.p(jl0Var.f402515s));
                stringBuffer2.append("</mpurl><bizusrname>");
                stringBuffer2.append(x8.p(jl0Var.f402510n));
                stringBuffer2.append("</bizusrname><biznickname>");
                stringBuffer2.append(x8.p(jl0Var.f402511o));
                stringBuffer2.append("</biznickname><thumburl>");
                stringBuffer2.append(x8.p(jl0Var.f402514r));
                stringBuffer2.append("</thumburl><thumbwidth>");
                stringBuffer2.append(jl0Var.f402505f);
                stringBuffer2.append("</thumbwidth><thumbheight>");
                stringBuffer2.append(jl0Var.f402506g);
                stringBuffer2.append("</thumbheight><duration>");
                stringBuffer2.append(jl0Var.f402508i);
                stringBuffer2.append("</duration></favbrandmpvideo>");
                stringBuffer.append(stringBuffer2.toString());
            }
            al0 al0Var13 = zk0Var.A1;
            if (al0Var13 != null && (sl0Var = al0Var13.f394863g) != null && sl0Var.computeSize() != 0) {
                sl0 sl0Var2 = al0Var13.f394863g;
                stringBuffer.append("<productitem");
                if (sl0Var2.f409992p) {
                    stringBuffer.append(" type='");
                    stringBuffer.append(sl0Var2.f409991o);
                    stringBuffer.append("'");
                }
                stringBuffer.append(">");
                if (sl0Var2.f409984e) {
                    stringBuffer.append("<producttitle>");
                    stringBuffer.append(x8.p(sl0Var2.f409983d));
                    stringBuffer.append("</producttitle>");
                }
                if (sl0Var2.f409986g) {
                    stringBuffer.append("<productdesc>");
                    stringBuffer.append(x8.p(sl0Var2.f409985f));
                    stringBuffer.append("</productdesc>");
                }
                if (sl0Var2.f409988i) {
                    stringBuffer.append("<productthumb_url>");
                    stringBuffer.append(x8.p(sl0Var2.f409987h));
                    stringBuffer.append("</productthumb_url>");
                }
                if (sl0Var2.f409990n) {
                    stringBuffer.append("<productinfo>");
                    stringBuffer.append(x8.p(sl0Var2.f409989m));
                    stringBuffer.append("</productinfo>");
                }
                stringBuffer.append("</productitem>");
            }
            al0 al0Var14 = zk0Var.A1;
            if (al0Var14 != null && (em0Var = al0Var14.f394864h) != null && em0Var.computeSize() != 0) {
                em0 em0Var2 = al0Var14.f394864h;
                stringBuffer.append("<tvitem>");
                if (em0Var2.f398289e) {
                    stringBuffer.append("<tvtitle>");
                    stringBuffer.append(x8.p(em0Var2.f398288d));
                    stringBuffer.append("</tvtitle>");
                }
                if (em0Var2.f398291g) {
                    stringBuffer.append("<tvdesc>");
                    stringBuffer.append(x8.p(em0Var2.f398290f));
                    stringBuffer.append("</tvdesc>");
                }
                if (em0Var2.f398293i) {
                    stringBuffer.append("<tvthumb_url>");
                    stringBuffer.append(x8.p(em0Var2.f398292h));
                    stringBuffer.append("</tvthumb_url>");
                }
                if (em0Var2.f398295n) {
                    stringBuffer.append("<tvinfo>");
                    stringBuffer.append(x8.p(em0Var2.f398294m));
                    stringBuffer.append("</tvinfo>");
                }
                stringBuffer.append("</tvitem>");
            }
            a(zk0Var.A1, stringBuffer);
            stringBuffer.append("</dataitem>");
        }
        stringBuffer.append("</datalist>");
        return stringBuffer.toString();
    }

    public static zk0 e(String str, Map map, String str2) throws SAXException, IOException {
        zk0 zk0Var = new zk0();
        zk0Var.k0(x8.O((String) map.get(".dataitem.$datatype"), 0));
        zk0Var.j0((String) map.get(".dataitem.$datasourceid"));
        zk0Var.f416116w1 = x8.O((String) map.get(".dataitem.$datastatus"), 0);
        zk0Var.f416119x1 = true;
        zk0Var.l0((String) map.get(".dataitem.datafmt"));
        zk0Var.R0((String) map.get(".dataitem.datatitle"));
        zk0Var.p0((String) map.get(".dataitem.datadesc"));
        zk0Var.g0((String) map.get(".dataitem.cdn_thumburl"));
        zk0Var.f0((String) map.get(".dataitem.cdn_thumbkey"));
        zk0Var.f416097o = x8.O((String) map.get(".dataitem.thumb_width"), 0);
        zk0Var.f416099p = true;
        zk0Var.f416103q = x8.O((String) map.get(".dataitem.thumb_height"), 0);
        zk0Var.f416105r = true;
        zk0Var.e0((String) map.get(".dataitem.cdn_dataurl"));
        zk0Var.d0((String) map.get(".dataitem.cdn_datakey"));
        String str3 = (String) map.get(".dataitem.duration");
        if (str3 != null && str3.length() > 0) {
            zk0Var.r0(x8.O(str3, 0));
        }
        zk0Var.L0((String) map.get(".dataitem.stream_dataurl"));
        zk0Var.M0((String) map.get(".dataitem.stream_lowbandurl"));
        zk0Var.N0((String) map.get(".dataitem.stream_weburl"));
        zk0Var.G0((String) map.get(".dataitem.songalbumurl"));
        zk0Var.H0((String) map.get(".dataitem.songlyric"));
        zk0Var.c0((String) map.get(".dataitem.canvasPageXml"));
        zk0Var.t0((String) map.get(".dataitem.fullmd5"));
        zk0Var.v0((String) map.get(".dataitem.head256md5"));
        if (!x8.K0((String) map.get(".dataitem.fullsize"))) {
            zk0Var.u0(x8.O(r5, 0));
        }
        zk0Var.s0((String) map.get(".dataitem.dataext"));
        zk0Var.Q0((String) map.get(".dataitem.thumbfullmd5"));
        zk0Var.P0((String) map.get(".dataitem.thumbhead256md5"));
        if (!x8.K0((String) map.get(".dataitem.thumbfullsize"))) {
            zk0Var.O0(x8.O(r5, 0));
        }
        zk0Var.W0((String) map.get(".dataitem.stream_videoid"));
        String strD = (String) map.get(".dataitem.$dataid");
        if (x8.K0(strD) || strD.length() < 32) {
            String string = zk0Var.toString();
            int i16 = zk0Var.I;
            r4 r4Var = o1.f387406a;
            strD = r1.d(string, i16);
        }
        zk0Var.h0(strD);
        zk0Var.f416122y1 = (String) map.get(".dataitem.datasrctitle");
        zk0Var.f416124z1 = true;
        zk0Var.n0((String) map.get(".dataitem.datasrcname"));
        zk0Var.o0((String) map.get(".dataitem.datasrctime"));
        zk0Var.K0((String) map.get(".dataitem.statextstr"));
        zk0Var.w0((String) map.get(".dataitem.$htmlid"));
        zk0Var.m0(x8.O((String) map.get(".dataitem.$dataillegaltype"), 0));
        zk0Var.y0((String) map.get(".dataitem.messageuuid"));
        zk0Var.x0(x8.U((String) map.get(".dataitem.fromnewmsgid"), 0L));
        zk0Var.f416075b2 = (String) map.get(".dataitem.sourceheadurl");
        zk0Var.f416076c2 = true;
        zk0Var.f416096n2 = x8.O((String) map.get(".dataitem.filetype"), 0);
        zk0Var.f416098o2 = true;
        zk0Var.f416092l2 = x8.O((String) map.get(".dataitem.thumbfiletype"), 0);
        zk0Var.f416094m2 = true;
        zk0Var.J0((String) map.get(".dataitem.datasrcnamepost"));
        if (str2 != null) {
            zk0Var.E0(str2);
            zk0Var.f416102p2 = ((t1) ((u3) n0.c(u3.class))).da(str2);
        }
        if (map.containsKey(".dataitem.streamvideo")) {
            cl0 cl0Var = new cl0();
            String str4 = (String) map.get(".dataitem.streamvideo.streamvideourl");
            if (str4 == null) {
                str4 = "";
            }
            cl0Var.f396531d = str4;
            cl0Var.f396532e = x8.D1((String) map.get(".dataitem.streamvideo.streamvideototaltime"), 0);
            String str5 = (String) map.get(".dataitem.streamvideo.streamvideotitle");
            if (str5 == null) {
                str5 = "";
            }
            cl0Var.f396535h = str5;
            String str6 = (String) map.get(".dataitem.streamvideo.streamvideowording");
            if (str6 == null) {
                str6 = "";
            }
            cl0Var.f396533f = str6;
            String str7 = (String) map.get(".dataitem.streamvideo.streamvideoweburl");
            if (str7 == null) {
                str7 = "";
            }
            cl0Var.f396534g = str7;
            String str8 = (String) map.get(".dataitem.streamvideo.streamvideoaduxinfo");
            if (str8 == null) {
                str8 = "";
            }
            cl0Var.f396537m = str8;
            String str9 = (String) map.get(".dataitem.streamvideo.streamvideopublishid");
            cl0Var.f396538n = str9 != null ? str9 : "";
            zk0Var.F1 = cl0Var;
        }
        al0 al0Var = new al0();
        if (map.containsKey(".dataitem.dataitemsource")) {
            bl0 bl0Var = new bl0();
            bl0Var.m(x8.O((String) map.get(".dataitem.dataitemsource.$sourcetype"), 0));
            bl0Var.f395668m = (String) map.get(".dataitem.dataitemsource.$sourceid");
            bl0Var.f395669n = true;
            bl0Var.i((String) map.get(".dataitem.dataitemsource.fromusr"));
            bl0Var.o((String) map.get(".dataitem.dataitemsource.tousr"));
            bl0Var.k((String) map.get(".dataitem.dataitemsource.realchatname"));
            bl0Var.f395672q = x8.U((String) map.get(".dataitem.dataitemsource.createtime"), 0L);
            bl0Var.f395673r = true;
            bl0Var.f395674s = (String) map.get(".dataitem.dataitemsource.msgid");
            bl0Var.f395675t = true;
            bl0Var.f395676u = (String) map.get(".dataitem.dataitemsource.eventid");
            bl0Var.f395677v = true;
            bl0Var.f((String) map.get(".dataitem.dataitemsource.appid"));
            bl0Var.j((String) map.get(".dataitem.dataitemsource.link"));
            bl0Var.g((String) map.get(".dataitem.dataitemsource.brandid"));
            bl0Var.D = (String) map.get(".dataitem.dataitemsource.hashusername");
            bl0Var.E = true;
            al0Var.f394860d = bl0Var;
        }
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
            String str14 = (String) map.get(".dataitem.locitem.isfrompoilist");
            if (!x8.K0(str14)) {
                il0Var.u(x8.O(str14, 0) == 1);
            }
            il0Var.s((String) map.get(".dataitem.locitem.buildingId"));
            il0Var.t((String) map.get(".dataitem.locitem.floorName"));
            al0Var.f394861e = il0Var;
        }
        if (map.containsKey(".dataitem.weburlitem")) {
            lm0 lm0Var = new lm0();
            lm0Var.i((String) map.get(".dataitem.weburlitem.clean_url"));
            lm0Var.j((String) map.get(".dataitem.weburlitem.pagedesc"));
            lm0Var.p((String) map.get(".dataitem.weburlitem.pagethumb_url"));
            lm0Var.r((String) map.get(".dataitem.weburlitem.pagetitle"));
            lm0Var.o(x8.O((String) map.get(".dataitem.weburlitem.opencache"), 0));
            lm0Var.f404228q = x8.O((String) map.get(".dataitem.weburlitem.contentattr"), 0);
            lm0Var.f404229r = true;
            lm0Var.f404230s = (String) map.get(".dataitem.weburlitem.canvasPageXml");
            lm0Var.f404231t = true;
            lm0Var.s((String) map.get(".dataitem.weburlitem.wsVideoFlowXml"));
            lm0Var.m(x8.O((String) map.get(".dataitem.weburlitem.forwardflag"), 0));
            lm0Var.k((String) map.get(".dataitem.weburlitem.extraparam"));
            al0Var.f394862f = lm0Var;
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            try {
                LinkedList linkedList = new LinkedList();
                Document document = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(str.getBytes())));
                document.normalize();
                NodeList elementsByTagName = document.getDocumentElement().getElementsByTagName("excerptlist");
                if (elementsByTagName != null && elementsByTagName.getLength() > 0 && elementsByTagName.item(0) != null) {
                    NodeList childNodes = elementsByTagName.item(0).getChildNodes();
                    int length = childNodes.getLength();
                    for (int i17 = 0; i17 < length; i17++) {
                        try {
                            Node nodeItem = childNodes.item(i17);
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
                            m2.n("MicroMsg.FavDataItemParser", e16, null, new Object[0]);
                        }
                    }
                }
                lm0Var.f404236y = linkedList;
                lm0Var.f404237z = true;
            } catch (Exception e17) {
                m2.e("MicroMsg.FavDataItemParser", "[setUrlItem] parseXML exception:%s", e17.toString());
            }
        }
        al0Var.f394878y = h4.k(".dataitem", map);
        if (map.containsKey(".dataitem.musicShareItem") || map.containsKey(".dataitem.tingListenItem")) {
            al0Var.C = gb.b(".dataitem", map);
        }
        if (map.containsKey(".dataitem.tingCategoryItem")) {
            al0Var.G = ((m4) ((k9) n0.c(k9.class))).Ia(".dataitem", map);
        }
        al0Var.f394879z = h4.m(".dataitem", map);
        al0Var.E = h4.p(".dataitem", map);
        al0Var.D = h4.p(".dataitem", map);
        if (map.containsKey(".dataitem.productitem")) {
            sl0 sl0Var = new sl0();
            sl0Var.g((String) map.get(".dataitem.productitem.producttitle"));
            sl0Var.d((String) map.get(".dataitem.productitem.productdesc"));
            sl0Var.f((String) map.get(".dataitem.productitem.productthumb_url"));
            sl0Var.e((String) map.get(".dataitem.productitem.productinfo"));
            sl0Var.i(x8.O((String) map.get(".dataitem.productitem.$type"), 0));
            al0Var.f394863g = sl0Var;
        }
        if (map.containsKey(".dataitem.tvitem")) {
            em0 em0Var = new em0();
            em0Var.g((String) map.get(".dataitem.tvitem.tvtitle"));
            em0Var.d((String) map.get(".dataitem.tvitem.tvdesc"));
            em0Var.f((String) map.get(".dataitem.tvitem.tvthumb_url"));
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
            wk0Var.f413509p = x8.O((String) map.get(".dataitem.appbranditem.tradingguaranteeflag"), 0);
            wk0Var.f413512s = x8.O((String) map.get(".dataitem.appbranditem.showRelievedBuyFlag"), 0);
            wk0Var.f413510q = (String) map.get(".dataitem.appbranditem.messageextradata");
            wk0Var.f413511r = x8.O((String) map.get(".dataitem.appbranditem.subtype"), 0);
            al0Var.f394875v = wk0Var;
        }
        b(".dataitem", map, al0Var);
        c(".dataitem", map, al0Var);
        zk0Var.A1 = al0Var;
        return zk0Var;
    }
}
