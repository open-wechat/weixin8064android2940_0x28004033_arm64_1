package com.tencent.mm.storage;

import android.text.TextUtils;
import java.util.LinkedList;
import java.util.Map;
import wq4.dp3;
import wq4.q30;

/* loaded from: classes7.dex */
public final class h8 {
    public String A;
    public String B;
    public int C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: m */
    public String f183447m;

    /* renamed from: n */
    public String f183448n;

    /* renamed from: o */
    public int f183449o;

    /* renamed from: p */
    public String f183450p;

    /* renamed from: q */
    public String f183451q;

    /* renamed from: s */
    public String f183453s;

    /* renamed from: t */
    public String f183454t;

    /* renamed from: w */
    public int f183457w;

    /* renamed from: x */
    public String f183458x;

    /* renamed from: y */
    public String f183459y;

    /* renamed from: a */
    public String f183435a = "";

    /* renamed from: b */
    public String f183436b = "";

    /* renamed from: c */
    public String f183437c = "";

    /* renamed from: d */
    public String f183438d = "";

    /* renamed from: e */
    public String f183439e = "";

    /* renamed from: f */
    public String f183440f = "";

    /* renamed from: g */
    public int f183441g = 0;

    /* renamed from: h */
    public int f183442h = 0;

    /* renamed from: i */
    public String f183443i = "";

    /* renamed from: j */
    public String f183444j = "";

    /* renamed from: k */
    public long f183445k = 0;

    /* renamed from: l */
    public String f183446l = "";

    /* renamed from: r */
    public int f183452r = 0;

    /* renamed from: u */
    public String f183455u = "";

    /* renamed from: v */
    public String f183456v = "";

    /* renamed from: z */
    public String f183460z = "";

    public static h8 f(String str) {
        h8 h8Var = new h8();
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(str, "msg", null);
        if (mapC != null) {
            try {
                h8Var.f183435a = (String) mapC.get(".msg.$fromusername");
                h8Var.f183436b = (String) mapC.get(".msg.$alias");
                h8Var.f183437c = (String) mapC.get(".msg.$fromnickname");
                h8Var.f183438d = (String) mapC.get(".msg.$fullpy");
                h8Var.f183439e = (String) mapC.get(".msg.$shortpy");
                h8Var.f183440f = (String) mapC.get(".msg.$content");
                h8Var.f183441g = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.$imagestatus"), 0);
                h8Var.f183442h = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.$scene"), 0);
                h8Var.f183443i = (String) mapC.get(".msg.$mhash");
                h8Var.f183444j = (String) mapC.get(".msg.$mfullhash");
                if (mapC.get(mapC.get(".msg.$qqnum")) != null && ((String) mapC.get(mapC.get(".msg.$qqnum"))).length() > 0) {
                    h8Var.f183445k = com.tencent.mm.sdk.platformtools.x8.U((String) mapC.get(".msg.$qqnum"), 0L);
                }
                h8Var.f183446l = (String) mapC.get(".msg.$qqnickname");
                h8Var.f183450p = (String) mapC.get(".msg.$sign");
                if (mapC.get(".msg.$sex") != null && ((String) mapC.get(".msg.$sex")).length() > 0) {
                    h8Var.f183449o = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.$sex"), 0);
                }
                h8Var.f183447m = (String) mapC.get(".msg.$city");
                h8Var.f183448n = (String) mapC.get(".msg.$province");
                h8Var.f183451q = (String) mapC.get(".msg.$country");
                if (mapC.get(".msg.$snsflag") != null) {
                    h8Var.f183452r = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.$snsflag"), 0);
                    h8Var.f183453s = (String) mapC.get(".msg.$snsbgimgid");
                }
                h8Var.f183454t = (String) mapC.get(".msg.$ticket");
                String str2 = (String) mapC.get(".msg.$bigheadimgurl");
                if (str2 == null) {
                    str2 = "";
                }
                h8Var.f183455u = str2;
                String str3 = (String) mapC.get(".msg.$smallheadimgurl");
                if (str3 == null) {
                    str3 = "";
                }
                h8Var.f183456v = str3;
                String str4 = (String) mapC.get(".msg.$openimappid");
                if (str4 == null) {
                    str4 = "";
                }
                h8Var.H = str4;
                String str5 = (String) mapC.get(".msg.$openimdescwordingid");
                if (str5 == null) {
                    str5 = "";
                }
                h8Var.I = str5;
                h8Var.f183457w = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.$opcode"), 0);
                String str6 = (String) mapC.get(".msg.$encryptusername");
                if (str6 == null) {
                    str6 = "";
                }
                h8Var.f183458x = str6;
                String str7 = (String) mapC.get(".msg.$googlecontact");
                if (str7 == null) {
                    str7 = "";
                }
                h8Var.f183459y = str7;
                String str8 = (String) mapC.get(".msg.$chatroomusername");
                if (str8 == null) {
                    str8 = "";
                }
                h8Var.f183460z = str8;
                h8Var.A = (String) mapC.get(".msg.$sourceusername");
                h8Var.B = (String) mapC.get(".msg.$sourcenickname");
                h8Var.F = (String) mapC.get(".msg.$sharecardusername");
                h8Var.G = (String) mapC.get(".msg.$sharecardnickname");
                int iO = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.Antispam.$isSuspiciousUser"), 0);
                h8Var.C = iO;
                if (iO == 1) {
                    h8Var.D = (String) mapC.get(".msg.Antispam.safetyWarning");
                    h8Var.E = (String) mapC.get(".msg.Antispam.safetyWarningDetail");
                }
                g(mapC);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgInfo", e16, "", new Object[0]);
            }
        }
        return h8Var;
    }

    public static dp3 g(Map map) {
        try {
            String str = (String) map.get(".msg.images.image.$url");
            String str2 = (String) map.get(".msg.images.image.$fileid");
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                return null;
            }
            String str3 = (String) map.get(".msg.images.image.$aeskey");
            if (TextUtils.isEmpty(str3)) {
                return null;
            }
            dp3 dp3Var = new dp3();
            LinkedList linkedList = dp3Var.f397477e;
            q30 q30Var = new q30();
            q30Var.f407969d = str;
            q30Var.f407970e = str3;
            q30Var.f407972g = str2;
            linkedList.add(q30Var);
            dp3Var.f397476d = linkedList.size();
            return dp3Var;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgInfo", th6, "parseImgInfoList fail", new Object[0]);
            return null;
        }
    }

    public String a() {
        return (com.tencent.mm.sdk.platformtools.x8.K0(this.f183451q) || com.tencent.mm.sdk.platformtools.x8.K0(this.f183448n)) ? this.f183447m : com.tencent.mm.sdk.platformtools.x8.K0(this.f183447m) ? e9.k().j(this.f183451q, this.f183448n) : e9.k().h(this.f183451q, this.f183448n, this.f183447m);
    }

    public String b() {
        String str = this.f183437c;
        if (str != null && str.length() > 0) {
            return this.f183437c;
        }
        com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.MsgInfo", "username is nullOrNil", null);
        return this.f183435a;
    }

    public String c() {
        return this.f183435a;
    }

    public String d() {
        return !com.tencent.mm.sdk.platformtools.x8.K0(this.f183451q) ? (com.tencent.mm.sdk.platformtools.x8.K0(this.f183448n) || com.tencent.mm.sdk.platformtools.x8.K0(this.f183447m) || !e9.r(this.f183451q)) ? e9.k().i(this.f183451q) : e9.k().j(this.f183451q, this.f183448n) : this.f183448n;
    }

    public int e() {
        return this.f183442h;
    }
}
