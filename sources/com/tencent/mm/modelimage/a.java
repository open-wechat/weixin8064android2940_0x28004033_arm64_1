package com.tencent.mm.modelimage;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public String f66809a;

    /* renamed from: b, reason: collision with root package name */
    public String f66810b;

    /* renamed from: c, reason: collision with root package name */
    public String f66811c;

    /* renamed from: d, reason: collision with root package name */
    public String f66812d;

    /* renamed from: e, reason: collision with root package name */
    public String f66813e;

    /* renamed from: f, reason: collision with root package name */
    public String f66814f;

    /* renamed from: g, reason: collision with root package name */
    public final String f66815g;

    public a(String str, String str2, String str3, String str4) {
        this.f66809a = str;
        this.f66810b = str2;
        this.f66812d = str3;
        this.f66811c = str4;
    }

    public static String a(a aVar) {
        StringBuilder sb6 = new StringBuilder();
        if (aVar != null && !x8.K0(aVar.f66809a)) {
            Object[] objArr = new Object[4];
            String str = aVar.f66809a;
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            String str2 = aVar.f66810b;
            if (str2 == null) {
                str2 = "";
            }
            objArr[1] = str2;
            String str3 = aVar.f66812d;
            if (str3 == null) {
                str3 = "";
            }
            objArr[2] = str3;
            String str4 = aVar.f66811c;
            objArr[3] = str4 != null ? str4 : "";
            sb6.append(String.format("<appinfo><appid>%s</appid><mediatagname>%s</mediatagname><messageext>%s</messageext><messageaction>%s</messageaction></appinfo>", objArr));
            String str5 = aVar.f66815g;
            if (!x8.K0(str5)) {
                sb6.append(str5);
            }
            if (!x8.K0(aVar.f66814f) && !x8.K0(aVar.f66813e)) {
                sb6.append("<platform_signature>");
                sb6.append(x8.p(aVar.f66814f));
                sb6.append("</platform_signature><imgdatahash>");
                sb6.append(x8.p(aVar.f66813e));
                sb6.append("</imgdatahash>");
            }
        }
        return sb6.toString();
    }

    public static String b(String str) {
        if (x8.K0(str)) {
            return "";
        }
        return "<msg>" + str + "</msg>";
    }

    public static a c(String str) {
        if (x8.K0(str)) {
            return null;
        }
        int iIndexOf = str.indexOf(60);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf);
        }
        Map mapC = da.c(str, "msg", null);
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgAppInfo", "parseImg failed", null);
            return null;
        }
        a aVar = new a();
        aVar.f66809a = (String) mapC.get(".msg.appinfo.appid");
        aVar.f66810b = (String) mapC.get(".msg.appinfo.mediatagname");
        aVar.f66812d = (String) mapC.get(".msg.appinfo.messageext");
        aVar.f66811c = (String) mapC.get(".msg.appinfo.messageaction");
        aVar.f66814f = (String) mapC.get(".msg.platform_signature");
        aVar.f66813e = (String) mapC.get(".msg.imgdatahash");
        return aVar;
    }

    public a(String str, String str2, String str3, String str4, String str5) {
        this.f66809a = str;
        this.f66810b = str2;
        this.f66812d = str3;
        this.f66811c = str4;
        this.f66815g = str5;
    }
}
