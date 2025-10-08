package go3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes13.dex */
public abstract class h3 {
    public static String a(e3 e3Var) {
        StringBuilder sb6 = new StringBuilder(256);
        if (x8.K0(e3Var.field_productid)) {
            String str = e3Var.field_xml;
            if (str == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Scanner.ScanXmlHelper", "product.field_xml == null in getProductInfoXml()", null);
                return "";
            }
            if (str.startsWith("<productInfo")) {
                return e3Var.field_xml;
            }
            sb6.append("<productInfo>");
            sb6.append(e3Var.field_xml);
            sb6.append("<functionType>" + e3Var.field_functionType + "</functionType>");
            sb6.append("</productInfo>");
        } else {
            sb6.append("<productInfo><product type=\"" + e3Var.field_type + "\">");
            sb6.append("<id>" + x8.p(e3Var.field_productid) + "</id>");
            sb6.append("<title>" + x8.p(e3Var.field_title) + "</title>");
            sb6.append("<subtitle>" + x8.p(e3Var.field_subtitle) + "</subtitle>");
            sb6.append("<thumburl>" + x8.p(e3Var.field_thumburl) + "</thumburl>");
            sb6.append("<source>" + x8.p(e3Var.field_source) + "</source>");
            sb6.append("<shareurl>" + x8.p(e3Var.field_shareurl) + "</shareurl>");
            sb6.append("<playurl>" + x8.p(e3Var.field_playurl) + "</playurl>");
            sb6.append("<extinfo>" + x8.p(e3Var.field_extinfo) + "</extinfo>");
            StringBuilder sb7 = new StringBuilder("<getaction>");
            sb7.append(x8.p(e3Var.field_getaction + ""));
            sb7.append("</getaction>");
            sb6.append(sb7.toString());
            StringBuilder sb8 = new StringBuilder("<certification>");
            sb8.append(x8.p(e3Var.field_certification + ""));
            sb8.append("</certification>");
            sb6.append(sb8.toString());
            StringBuilder sb9 = new StringBuilder("<headerbackgroundurl>");
            sb9.append(x8.p(e3Var.field_headerbackgroundurl + ""));
            sb9.append("</headerbackgroundurl>");
            sb6.append(sb9.toString());
            StringBuilder sb10 = new StringBuilder("<headermask>");
            sb10.append(x8.p(e3Var.field_headermask + ""));
            sb10.append("</headermask>");
            sb6.append(sb10.toString());
            StringBuilder sb11 = new StringBuilder("<detailurl>");
            sb11.append(x8.p(e3Var.field_detailurl + ""));
            sb11.append("</detailurl>");
            sb6.append(sb11.toString());
            StringBuilder sb12 = new StringBuilder("<certificationurl>");
            sb12.append(x8.p(e3Var.field_certificationurl + ""));
            sb12.append("</certificationurl>");
            sb6.append(sb12.toString());
            sb6.append("</product>");
            sb6.append("<functionType>" + e3Var.field_functionType + "</functionType>");
            sb6.append("</productInfo>");
        }
        return sb6.toString();
    }

    public static String b(Context context, int i16) {
        if (context == null || i16 < 0) {
            return "";
        }
        if (i16 == 0) {
            context.getString(R.string.iam);
        } else if (i16 == 1) {
            context.getString(R.string.iaf);
        } else if (i16 == 2) {
            context.getString(R.string.ial);
        } else if (i16 == 3) {
            context.getString(R.string.iag);
        }
        return context.getString(R.string.iam);
    }

    public static a3 c(String str) {
        Map mapC;
        if (str == null || (mapC = da.c(str, oa.a.SEARCH, null)) == null) {
            return null;
        }
        String str2 = (String) mapC.get(".search.query");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) mapC.get(".search.extInfo");
        return new a3(str2, str3 != null ? str3 : "");
    }

    public static int d(String str) {
        if (str == null) {
            return 0;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("<user")) {
            return 1;
        }
        if (strTrim.startsWith("<url")) {
            return 2;
        }
        if (strTrim.startsWith("<product")) {
            return 3;
        }
        return strTrim.startsWith("<search") ? 4 : 0;
    }
}
