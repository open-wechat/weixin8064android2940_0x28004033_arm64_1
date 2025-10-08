package com.tencent.mm.storage;

import java.util.HashSet;

/* loaded from: classes7.dex */
public class d3 extends com.tencent.mm.contact.l implements Cloneable {
    public static long E2 = 86400;
    public static final com.tencent.mm.sdk.platformtools.u2 F2 = new c3(64);
    public CharSequence C2;
    public String D2;

    public d3(String str) {
        c2(str == null ? "" : str);
        this.D2 = null;
    }

    public static boolean A3(String str) {
        return str != null && str.equalsIgnoreCase("appbrand_notify_message");
    }

    public static boolean A4(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return str.endsWith("@chatroom");
    }

    public static boolean B3(String str) {
        return str != null && str.equalsIgnoreCase("appbrandcustomerservicemsg");
    }

    public static boolean B4(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return D4(str);
    }

    public static boolean C3(int i16) {
        return (i16 & 8) > 0;
    }

    public static boolean C4(String str) {
        return "gh_25d9ac85a4bc".equals(str);
    }

    public static boolean D3(String str) {
        return str != null && str.endsWith("@bizfansmsg");
    }

    public static boolean D4(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return !str.contains("@") || str.endsWith("@micromsg.qq.com");
    }

    public static boolean E3(String str) {
        return str != null && (str.contains("@bottle:") || str.endsWith("@bottle"));
    }

    public static boolean E4(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return str.endsWith("@chatroom") || str.endsWith("@im.chatroom");
    }

    public static boolean F3(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        if (!str.endsWith("@findermsg") && !str.endsWith("@gamelifesess")) {
            String str2 = z2.f184811a;
            if (!str.endsWith("@status") && !str.endsWith("@bizfansmsg")) {
                return false;
            }
        }
        return true;
    }

    public static boolean F4(String str) {
        return "gh_3dfda90e39d6".equals(str);
    }

    public static boolean G3(String str) {
        return str != null && str.startsWith("wxid_wi_");
    }

    public static boolean G4(String str) {
        return "gh_f0a92aa7146c".equals(str);
    }

    public static boolean H3(String str) {
        return str != null && str.equalsIgnoreCase("conversationboxservice");
    }

    public static boolean H4(String str) {
        return F4(str) || "gh_b4af18eac3d5".equals(str) || G4(str) || "gh_e087bb5b95e6".equals(str);
    }

    public static boolean I3(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return true;
        }
        for (String str2 : "wx_;wxid_;gh_;a0;a1;a2;a3;a4;a5;a6;a7;a8;a9;q0;q1;q2;q3;q4;q5;q6;q7;q8;q9;qq0;qq1;qq2;qq3;qq4;qq5;qq6;qq7;qq8;qq9;f0;f1;f2;f3;f4;f5;f6;f7;f8;f9;F0;F1;F2;F3;F4;F5;F6;F7;F8;F9;".split(";")) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2) && str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean I4(String str) {
        return str != null && str.equals("wxid_wi_1d142z0zdj03");
    }

    public static boolean J3(String str) {
        return str != null && str.equalsIgnoreCase("facebookapp");
    }

    public static boolean K3(String str) {
        return "filehelper".equalsIgnoreCase(str);
    }

    public static String K4(String str) {
        if (E3(str)) {
            String[] strArrSplit = str.split(":");
            return (strArrSplit == null || strArrSplit.length < 1) ? str : strArrSplit[0];
        }
        if (str != null && str.contains("@")) {
            return "";
        }
        return str + "@bottle";
    }

    public static boolean L3(String str) {
        return str != null && str.endsWith("@finder");
    }

    public static boolean M3(String str) {
        return str != null && str.endsWith("@findermsgalias");
    }

    public static boolean N3(String str) {
        return str != null && str.endsWith("@findermsgstranger");
    }

    public static boolean O3(String str) {
        return str != null && str.endsWith("@findermsg");
    }

    public static boolean P3(String str) {
        return str != null && str.equalsIgnoreCase("floatbottle");
    }

    public static boolean Q3(String str) {
        return str != null && str.equalsIgnoreCase("message_fold");
    }

    public static boolean R3(String str) {
        return str != null && str.equalsIgnoreCase("fmessage");
    }

    public static boolean S3(String str) {
        return str != null && str.endsWith("@gamelife");
    }

    public static boolean T3(String str) {
        return str != null && str.endsWith("@gamelifesess");
    }

    public static boolean U3(String str) {
        return str != null && str.equalsIgnoreCase("helper_entry");
    }

    public static boolean V3(String str) {
        return str != null && str.equalsIgnoreCase("lbsapp");
    }

    public static boolean W3(String str) {
        return str != null && str.equalsIgnoreCase("masssendapp");
    }

    public static boolean X3(String str) {
        return str != null && str.equalsIgnoreCase("medianote");
    }

    public static boolean Y3(String str) {
        return str != null && str.equalsIgnoreCase("tmessage");
    }

    public static boolean Z3(String str) {
        return str != null && str.equalsIgnoreCase("notification_messages");
    }

    public static boolean a4(String str) {
        return str != null && str.equalsIgnoreCase("notifymessage");
    }

    public static boolean b4(String str) {
        return str != null && str.equalsIgnoreCase("officialaccounts");
    }

    public static boolean c4(String str) {
        if ("weixin".equalsIgnoreCase(str)) {
            return true;
        }
        String str2 = (String) rg0.j1.u().d().l(21, null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        return str2.equalsIgnoreCase(str);
    }

    public static boolean d4(String str) {
        return str != null && str.endsWith("@openim");
    }

    public static boolean e4(String str) {
        return str != null && str.endsWith("@im.chatroom");
    }

    public static boolean f4(String str) {
        return str != null && str.equalsIgnoreCase("opencustomerservicemsg");
    }

    public static boolean g4(String str) {
        return str != null && str.endsWith("@kefu.openim");
    }

    public static boolean h4(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return str.endsWith("@im.chatroom");
    }

    public static boolean i4(String str) {
        return "gh_051d9102de63".equals(str);
    }

    public static boolean j4(String str) {
        return str != null && str.endsWith("@qqim");
    }

    public static boolean k4(String str) {
        return str != null && str.equalsIgnoreCase("qqmail");
    }

    public static boolean l4(String str) {
        return str != null && str.equalsIgnoreCase("qmessage");
    }

    public static boolean m4(String str) {
        return "qqsync".equalsIgnoreCase(str);
    }

    public static boolean n4(String str) {
        return str != null && str.equalsIgnoreCase("newsapp");
    }

    public static boolean o4(String str) {
        return str != null && str.equalsIgnoreCase("blogapp");
    }

    public static boolean p4(String str) {
        return c4(str) || nt0.b2.B(str) || b4(str) || U3(str) || v4(str);
    }

    public static boolean q4(String str) {
        return str != null && (str.equalsIgnoreCase("weixin") || str.equalsIgnoreCase("gh_9639b5a92773"));
    }

    public static boolean r4(String str) {
        return str != null && str.equalsIgnoreCase("service_officialaccounts");
    }

    public static boolean s4(String str) {
        return str != null && str.equalsIgnoreCase("shakeapp");
    }

    public static boolean t4(String str) {
        return "gh_43f2581f6fd6".equals(str);
    }

    public static HashSet u3() {
        HashSet hashSet = new HashSet();
        hashSet.add("gh_3dfda90e39d6");
        hashSet.add("gh_b4af18eac3d5");
        hashSet.add("gh_f0a92aa7146c");
        hashSet.add("gh_e087bb5b95e6");
        return hashSet;
    }

    public static boolean u4(String str) {
        return str != null && str.endsWith("@stranger");
    }

    public static boolean v4(String str) {
        return str != null && str.equalsIgnoreCase("BrandEcsTemplateMsg@fakeuser");
    }

    public static boolean w4(String str) {
        return str != null && str.endsWith("@t.qq.com");
    }

    public static boolean x4(String str) {
        if (str != null) {
            String str2 = z2.f184811a;
            if (str.endsWith("@status")) {
                return true;
            }
        }
        return false;
    }

    public static boolean y3(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Contact", "Contact invisibleUsername username == null or nil", null);
            return false;
        }
        if (d4(str)) {
            return true;
        }
        String strB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a().b(1, "HideWechatID", "idprefix");
        if (strB != null) {
            for (String str2 : strB.split(";")) {
                if (str2 != null && str.startsWith(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean y4(String str) {
        return str != null && str.equalsIgnoreCase("gh_22b87fa7cb3c");
    }

    public static boolean z3(String str) {
        return str != null && str.endsWith("@app");
    }

    public static boolean z4(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return str.equalsIgnoreCase("weixin");
    }

    @Override // gl.b2
    public String E0() {
        return this.X;
    }

    public boolean J4() {
        return ((long) (((int) com.tencent.mm.sdk.platformtools.x8.i1()) - this.f248406p1)) > E2;
    }

    public void L4() {
        String str = this.f248400l1;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        String[] strArr = (String[]) F2.get(str);
        if (strArr.length > 0) {
            if (strArr.length > 2) {
                if (e9.r(strArr[0])) {
                    super.c3(e9.k().j(strArr[0], strArr[1]));
                } else {
                    super.c3(e9.k().i(strArr[0]));
                }
                super.O2(e9.k().h(strArr[0], strArr[1], strArr[2]));
                return;
            }
            if (strArr.length == 2) {
                super.c3(e9.k().i(strArr[0]));
                super.O2(e9.k().j(strArr[0], strArr[1]));
            } else {
                super.c3(e9.k().i(strArr[0]));
                super.O2("");
            }
        }
    }

    @Override // com.tencent.mm.contact.l
    public void O2(String str) {
        super.O2(str);
    }

    @Override // gl.b2
    public String W0() {
        return this.W;
    }

    @Override // com.tencent.mm.contact.l
    public void c3(String str) {
        super.c3(str);
    }

    @Override // com.tencent.mm.contact.l
    public void d3(String str) {
        super.d3(str);
        L4();
    }

    public d3 t3() {
        try {
            return (d3) clone();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Contact", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Contact", "clone Contact error. e: " + e16.toString(), null);
            return null;
        }
    }

    public String v3() {
        String[] strArrSplit;
        String str;
        String str2 = this.f248400l1;
        return (com.tencent.mm.sdk.platformtools.x8.K0(str2) || (strArrSplit = str2.split("_")) == null || strArrSplit.length < 3 || (str = strArrSplit[2]) == null) ? "" : str;
    }

    public String w3() {
        String[] strArrSplit;
        String str;
        String str2 = this.f248400l1;
        return (com.tencent.mm.sdk.platformtools.x8.K0(str2) || (strArrSplit = str2.split("_")) == null || strArrSplit.length < 1 || (str = strArrSplit[0]) == null) ? "" : str;
    }

    public String x3() {
        String[] strArrSplit;
        String str;
        String str2 = this.f248400l1;
        return (com.tencent.mm.sdk.platformtools.x8.K0(str2) || (strArrSplit = str2.split("_")) == null || strArrSplit.length < 2 || (str = strArrSplit[1]) == null) ? "" : str;
    }

    public d3() {
        this.D2 = null;
    }
}
