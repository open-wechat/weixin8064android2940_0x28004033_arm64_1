package com.tencent.mm.plugin.subapp.jdbiz;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nt0.n8;

/* loaded from: classes9.dex */
public class o {

    /* renamed from: c */
    public long f162239c;

    /* renamed from: i */
    public long f162245i;

    /* renamed from: j */
    public long f162246j;

    /* renamed from: a */
    public String f162237a = "";

    /* renamed from: b */
    public String f162238b = "";

    /* renamed from: d */
    public long f162240d = 0;

    /* renamed from: e */
    public boolean f162241e = false;

    /* renamed from: f */
    public boolean f162242f = false;

    /* renamed from: g */
    public String f162243g = "";

    /* renamed from: h */
    public String f162244h = "";

    /* renamed from: k */
    public String f162247k = "";

    /* renamed from: l */
    public String f162248l = "";

    /* renamed from: m */
    public String f162249m = "";

    /* renamed from: n */
    public String f162250n = "";

    /* renamed from: o */
    public String f162251o = "";

    /* renamed from: p */
    public String f162252p = "";

    /* renamed from: q */
    public String f162253q = "";

    /* renamed from: r */
    public int f162254r = 0;

    /* renamed from: s */
    public String f162255s = "";

    public static o a() {
        String str = (String) n8.b().q().l(327942, "");
        o oVar = new o();
        m2.j("MicroMsg.JdMsgContent", " create xml : " + str, null);
        oVar.b(str);
        return oVar;
    }

    public void b(String str) {
        this.f162237a = "";
        this.f162238b = "";
        this.f162240d = 0L;
        this.f162243g = "";
        this.f162241e = false;
        this.f162242f = false;
        this.f162248l = "";
        this.f162249m = "";
        this.f162250n = "";
        this.f162247k = "";
        this.f162251o = "";
        this.f162255s = str;
        if (x8.K0(str)) {
            return;
        }
        m2.j("MicroMsg.JdMsgContent", "feed xml %s", str);
        Map mapC = da.c(str, "sysmsg", null);
        if (mapC == null) {
            return;
        }
        String str2 = (String) mapC.get(".sysmsg.biztype");
        if (str2 == null) {
            str2 = "";
        }
        this.f162237a = str2;
        String str3 = (String) mapC.get(".sysmsg.alert");
        if (str3 == null) {
            str3 = "";
        }
        this.f162247k = str3;
        String str4 = (String) mapC.get(".sysmsg.activityid");
        if (str4 == null) {
            str4 = "";
        }
        this.f162238b = str4;
        this.f162239c = x8.E1((String) mapC.get(".sysmsg.starttime"));
        this.f162240d = x8.E1((String) mapC.get(".sysmsg.expiretime"));
        String str5 = (String) mapC.get(".sysmsg.content.jumpurl");
        if (str5 == null) {
            str5 = "";
        }
        this.f162251o = str5;
        String str6 = (String) mapC.get(".sysmsg.content.jumpweapp.username");
        if (str6 == null) {
            str6 = "";
        }
        this.f162252p = str6;
        String str7 = (String) mapC.get(".sysmsg.content.jumpweapp.path");
        if (str7 == null) {
            str7 = "";
        }
        this.f162253q = str7;
        this.f162254r = x8.D1((String) mapC.get(".sysmsg.content.jumpweapp.version"), 0);
        this.f162245i = x8.E1((String) mapC.get(".sysmsg.content.urlstarttime"));
        this.f162246j = x8.E1((String) mapC.get(".sysmsg.content.urlexpiretime"));
        String str8 = (String) mapC.get(".sysmsg.content.jdcelltitle");
        if (str8 == null) {
            str8 = "";
        }
        this.f162243g = str8;
        String str9 = (String) mapC.get(".sysmsg.content.jdcellicon");
        if (str9 == null) {
            str9 = "";
        }
        this.f162244h = str9;
        x8.E1((String) mapC.get(".sysmsg.content.titlestarttime"));
        x8.E1((String) mapC.get(".sysmsg.content.titleexpiretime"));
        this.f162241e = "1".equals(mapC.get(".sysmsg.content.findshowreddot"));
        this.f162242f = "1".equals(mapC.get(".sysmsg.content.jdcellshowred"));
        String str10 = (String) mapC.get(".sysmsg.content.alertviewtitle");
        if (str10 == null) {
            str10 = "";
        }
        this.f162248l = str10;
        String str11 = (String) mapC.get(".sysmsg.content.alertviewconfirm");
        if (str11 == null) {
            str11 = "";
        }
        this.f162249m = str11;
        String str12 = (String) mapC.get(".sysmsg.content.alertviewcancel");
        this.f162250n = str12 != null ? str12 : "";
    }

    public boolean c(o oVar) {
        if (oVar == null) {
            return true;
        }
        String str = this.f162238b;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = oVar.f162238b;
        return !str.equals(str2 != null ? str2 : "");
    }

    public boolean d() {
        long j16 = this.f162240d;
        return j16 != 0 && j16 < System.currentTimeMillis() / 1000;
    }

    public boolean e() {
        return this.f162239c < System.currentTimeMillis() / 1000;
    }
}
