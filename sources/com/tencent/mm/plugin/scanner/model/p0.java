package com.tencent.mm.plugin.scanner.model;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import go3.b3;
import go3.c3;
import go3.d3;
import go3.e3;
import go3.h3;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes13.dex */
public abstract class p0 {
    public static String a(int i16) {
        return (i16 != 4 && i16 == 3) ? "wx482a4001c37e2b74" : "wxfbc915ff7c30e335";
    }

    public static e3 b(String str, int i16) {
        Map mapC;
        Map mapC2;
        boolean z16;
        String str2;
        e3 e3Var = null;
        if (x8.K0(str)) {
            return null;
        }
        int iD = h3.d(str);
        if (iD != 3) {
            if (iD != 4 || str == null || (mapC = da.c(str, oa.a.SEARCH, null)) == null) {
                return null;
            }
            e3 e3Var2 = new e3();
            e3Var2.field_xmlType = 4;
            e3Var2.field_xml = str;
            e3Var2.f254886a = b.b(mapC, ".search");
            return e3Var2;
        }
        if (str != null) {
            if (str.startsWith("<productInfo")) {
                mapC2 = da.c(str, "productInfo", null);
                z16 = true;
                str2 = ".productInfo";
            } else {
                mapC2 = da.c(str, "product", null);
                z16 = false;
                str2 = "";
            }
            if (mapC2 != null) {
                e3Var = new e3();
                if (x8.K0((String) mapC2.get(str2.concat(".product.$type")))) {
                    e3Var.field_type = 0;
                } else {
                    e3Var.field_type = x8.O((String) mapC2.get(str2.concat(".product.$type")), 0);
                }
                String str3 = (String) mapC2.get(str2.concat(".product.id"));
                if (str3 == null) {
                    str3 = "";
                }
                e3Var.field_productid = str3;
                String str4 = (String) mapC2.get(str2.concat(".product.subtitle"));
                if (str4 == null) {
                    str4 = "";
                }
                e3Var.field_subtitle = str4;
                String str5 = (String) mapC2.get(str2.concat(".product.shareurl"));
                if (str5 == null) {
                    str5 = "";
                }
                e3Var.field_shareurl = str5;
                String str6 = (String) mapC2.get(str2.concat(".product.playurl"));
                if (str6 == null) {
                    str6 = "";
                }
                e3Var.field_playurl = str6;
                e3Var.field_xmlType = 3;
                String str7 = (String) mapC2.get(str2.concat(".product.title"));
                if (str7 == null) {
                    str7 = "";
                }
                e3Var.field_title = str7;
                String str8 = (String) mapC2.get(str2.concat(".product.thumburl"));
                if (str8 == null) {
                    str8 = "";
                }
                e3Var.field_thumburl = str8;
                String str9 = (String) mapC2.get(str2.concat(".product.source"));
                if (str9 == null) {
                    str9 = "";
                }
                e3Var.field_source = str9;
                String str10 = (String) mapC2.get(str2.concat(".product.feedbackurl"));
                if (str10 == null) {
                    str10 = "";
                }
                e3Var.field_feedbackurl = str10;
                String str11 = (String) mapC2.get(str2.concat(".product.extinfo"));
                if (str11 == null) {
                    str11 = "";
                }
                e3Var.field_extinfo = str11;
                String str12 = (String) mapC2.get(str2.concat(".product.introtitle"));
                if (str12 == null) {
                    str12 = "";
                }
                e3Var.field_introtitle = str12;
                String str13 = (String) mapC2.get(str2.concat(".product.introlink"));
                if (str13 == null) {
                    str13 = "";
                }
                e3Var.field_introlink = str13;
                e3Var.field_getaction = x8.O((String) mapC2.get(str2.concat(".product.getaction")), 0);
                String str14 = (String) mapC2.get(str2.concat(".product.certification"));
                if (str14 == null) {
                    str14 = "";
                }
                e3Var.field_certification = str14;
                String str15 = (String) mapC2.get(str2.concat(".product.headerbackgroundurl"));
                if (str15 == null) {
                    str15 = "";
                }
                e3Var.field_headerbackgroundurl = str15;
                String str16 = (String) mapC2.get(str2.concat(".product.headermask"));
                if (str16 == null) {
                    str16 = "";
                }
                e3Var.field_headermask = str16;
                String str17 = (String) mapC2.get(str2.concat(".product.detailurl"));
                if (str17 == null) {
                    str17 = "";
                }
                e3Var.field_detailurl = str17;
                String str18 = (String) mapC2.get(str2.concat(".product.certificationurl"));
                if (str18 == null) {
                    str18 = "";
                }
                e3Var.field_certificationurl = str18;
                String str19 = (String) mapC2.get(str2.concat(".product.exposeurl"));
                if (str19 == null) {
                    str19 = "";
                }
                e3Var.field_exposeurl = str19;
                e3Var.f254886a = b.b(mapC2, str2.concat(".product"));
                String strConcat = str2.concat(".product");
                d3 d3Var = new d3();
                e3Var.f254887b = d3Var;
                d3Var.f254867a = new LinkedList();
                String str20 = strConcat + ".bannerlist.banner";
                int i17 = 0;
                while (i17 < 1000) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(str20);
                    sb6.append(i17 > 0 ? Integer.valueOf(i17) : "");
                    String str21 = (String) mapC2.get(sb6.toString() + ".link");
                    if (x8.K0(str21)) {
                        break;
                    }
                    b3 b3Var = new b3();
                    b3Var.f254845a = str21;
                    e3Var.f254887b.f254867a.add(b3Var);
                    i17++;
                }
                e3Var.f254887b.f254868b = new LinkedList();
                String str22 = strConcat + ".detaillist.detail";
                int i18 = 0;
                while (i18 < 1000) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(str22);
                    sb7.append(i18 > 0 ? Integer.valueOf(i18) : "");
                    String string = sb7.toString();
                    String str23 = (String) mapC2.get(string + ".title");
                    String str24 = (String) mapC2.get(string + ".desc");
                    if (x8.K0(str23) && x8.K0(str24)) {
                        break;
                    }
                    c3 c3Var = new c3();
                    c3Var.f254851a = str23;
                    c3Var.f254852b = str24;
                    e3Var.f254887b.f254868b.add(c3Var);
                    i18++;
                }
                String str25 = (String) mapC2.get(str2.concat(".functionType"));
                if (x8.K0(str25)) {
                    e3Var.field_functionType = i16;
                } else {
                    e3Var.field_functionType = x8.O(str25, 0);
                }
                if (z16) {
                    e3Var.field_xml = str;
                } else {
                    StringBuilder sb8 = new StringBuilder(256);
                    sb8.append("<productInfo>");
                    sb8.append(str);
                    sb8.append("<functionType>" + e3Var.field_functionType + "</functionType>");
                    sb8.append("</productInfo>");
                    e3Var.field_xml = sb8.toString();
                }
            }
        }
        return e3Var;
    }

    public static String c(Context context, e3 e3Var) {
        rn0.q qVar = new rn0.q();
        qVar.f347415d = a(e3Var.field_functionType);
        qVar.f347423f = e3Var.field_title;
        qVar.f347427g = e3Var.field_source;
        qVar.f347435i = 10;
        qVar.f347439j = e3Var.field_shareurl;
        qVar.f347431h = "";
        qVar.G = h3.b(context, e3Var.field_type);
        qVar.f347499y = e3Var.field_thumburl;
        qVar.f347408b0 = e3Var.field_type;
        qVar.f347412c0 = h3.a(e3Var);
        return rn0.q.t(qVar, null, null);
    }
}
