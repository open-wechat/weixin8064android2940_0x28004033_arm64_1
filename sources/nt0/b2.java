package nt0;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import wq4.nh5;
import wq4.oh5;
import wq4.uc4;
import wq4.xd4;
import wq4.yd4;

/* loaded from: classes7.dex */
public abstract class b2 {

    /* renamed from: b */
    public static volatile boolean f314096b;

    /* renamed from: d */
    public static final String[] f314098d;

    /* renamed from: e */
    public static final String f314099e;

    /* renamed from: f */
    public static final String f314100f;

    /* renamed from: g */
    public static final String f314101g;

    /* renamed from: h */
    public static final String f314102h;

    /* renamed from: i */
    public static final String f314103i;

    /* renamed from: j */
    public static final String f314104j;

    /* renamed from: k */
    public static final String f314105k;

    /* renamed from: l */
    public static final String f314106l;

    /* renamed from: m */
    public static final String f314107m;

    /* renamed from: n */
    public static final String f314108n;

    /* renamed from: o */
    public static final String f314109o;

    /* renamed from: p */
    public static final String[] f314110p;

    /* renamed from: a */
    public static final Set f314095a = new a2();

    /* renamed from: c */
    public static final HashMap f314097c = new HashMap();

    static {
        String[] strArr = {"@im.chatroom", "@chatroom", "@openim", "@micromsg.qq.com"};
        f314098d = strArr;
        f314099e = k("rconversation.username", strArr, new String[0]);
        f314100f = m("rcontact.usernameFlag", strArr, false, new String[0]);
        k("rconversation.username", new String[]{"@chatroom", "@micromsg.qq.com"}, new String[0]);
        k("rconversation.username", new String[]{"@t.qq.com"}, new String[0]);
        f314101g = k("rconversation.username", new String[]{"@qqim"}, new String[0]);
        f314102h = m("rcontact.usernameFlag", new String[]{"@qqim"}, false, new String[0]);
        k("rconversation.username", new String[]{"@chatroom_exclusive"}, new String[0]);
        f314103i = k("rconversation.username", new String[]{"@micromsg.qq.com"}, new String[0]);
        f314104j = m("rcontact.usernameFlag", new String[]{"@micromsg.qq.com"}, false, new String[0]);
        f314105k = k("rconversation.username", new String[]{"@app"}, new String[0]);
        f314106l = m("rcontact.usernameFlag", new String[]{"@app"}, false, new String[0]);
        f314107m = k("rconversation.username", new String[]{"@chatroom"}, new String[0]);
        f314108n = m("rcontact.usernameFlag", new String[]{"@chatroom"}, false, new String[0]);
        k("rconversation.username", new String[]{"@im.chatroom"}, new String[0]);
        f314109o = k("rconversation.username", new String[]{"@kefu.openim"}, new String[0]);
        f314110p = new String[]{"qqmail", "fmessage", "tmessage", "qmessage", "qqsync", "floatbottle", "lbsapp", "shakeapp", "medianote", "qqfriend", "newsapp", "blogapp", "facebookapp", "topstoryapp", "masssendapp", "feedsapp", "voipapp", "cardpackage", "voicevoipapp", "voiceinputapp", "officialaccounts", "linkedinplugin", "notifymessage", "appbrandcustomerservicemsg", "appbrand_notify_message", "opencustomerservicemsg", "conversationboxservice", "service_officialaccounts", "BrandEcsTemplateMsg@fakeuser"};
    }

    public static int A(String str) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        nh5.a.g(null, (str == null ? "" : str).length() > 0);
        String lowerCase = str.trim().toLowerCase();
        if (lowerCase.endsWith("@chatroom")) {
            return 1;
        }
        if (com.tencent.mm.storage.d3.w4(lowerCase)) {
            return 11;
        }
        if (com.tencent.mm.storage.d3.j4(lowerCase)) {
            return 36;
        }
        com.tencent.mm.storage.d3.E3(lowerCase);
        return 1;
    }

    public static void A0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN != null && !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3Var = d3VarN;
        }
        d3Var.setType(d3Var.getType() & (-262145));
        f0(d3Var);
    }

    public static boolean B(String str) {
        for (String str2 : f314110p) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static void B0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN != null && !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3Var = d3VarN;
        }
        d3Var.setType(d3Var.getType() & (-524289));
        e0(d3Var, true);
    }

    public static boolean C(String str) {
        if (!com.tencent.mm.storage.d3.A4(str)) {
            return false;
        }
        HashMap map = f314097c;
        Boolean bool = map.containsKey(str) ? (Boolean) map.get(str) : null;
        if (bool == null) {
            bool = Boolean.FALSE;
            com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
            if (e2VarG0 != null && (e2VarG0.field_chatroomStatus & 131072) == 131072) {
                bool = Boolean.TRUE;
            }
            map.put(str, bool);
        }
        return bool.booleanValue();
    }

    public static void C0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3VarN = d3Var;
        }
        d3VarN.r3();
        if (com.tencent.mm.storage.d3.d4(d3Var.h1()) && o() != null) {
            r7 r7VarO = o();
            String strH1 = d3Var.h1();
            ((lo.h) r7VarO).getClass();
            new mo.c(true).a(new rx0.w(strH1, 2));
        }
        e0(d3VarN, true);
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(d3Var.h1());
        if (p3VarP == null || !"@blacklist".equals(p3VarP.Z0())) {
            return;
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().R(new String[]{p3VarP.l1()}, "");
    }

    public static boolean D(String str) {
        com.tencent.mm.storage.e2 e2VarG0;
        if (!com.tencent.mm.storage.d3.A4(str) || (e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str)) == null) {
            return false;
        }
        int i16 = e2VarG0.field_chatroomStatus;
        return (i16 & 131072) != 131072 && (i16 & 65536) == 65536;
    }

    public static void D0(String str) {
        com.tencent.mm.storage.d3 d3VarN;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true)) == null) {
            return;
        }
        d3VarN.j3(0);
        d3VarN.setType(0);
        d3VarN.b2(0L);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(str, d3VarN);
    }

    public static boolean E(String str) {
        com.tencent.mm.storage.d3 d3VarN;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true)) == null) {
            return false;
        }
        return com.tencent.mm.storage.d3.C3(d3VarN.l1());
    }

    public static boolean F(int i16) {
        return com.tencent.mm.storage.d3.C3(i16);
    }

    public static boolean G(String str) {
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true).T == 1;
    }

    public static boolean H(String str) {
        if (str == null || str.length() <= 0) {
            return true;
        }
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true).u2();
    }

    public static boolean I(String str) {
        return "downloaderapp".equals(str);
    }

    public static boolean J(String str) {
        return "1@fackuser".equals(str);
    }

    public static boolean K(String str) {
        com.tencent.mm.storage.d3 d3VarN;
        return str != null && str.length() > 0 && com.tencent.mm.storage.d3.E4(str) && (d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true)) != null && d3VarN.u2();
    }

    public static boolean L(String str) {
        return "gh_579db1f2cf89".equals(str);
    }

    public static boolean M(String str) {
        return "msginfo@fakeuser".equals(str);
    }

    public static boolean N(com.tencent.mm.storage.d3 d3Var) {
        if (d3Var == null) {
            return false;
        }
        return (d3Var.p2() && !d(d3Var.h1()) && w1.w()) ? (d3Var.getType() & Integer.MIN_VALUE) == 0 : (d3Var.getType() & 512) != 0;
    }

    public static boolean O(String str) {
        return N(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true));
    }

    public static boolean P(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return str.endsWith("@im.chatroom") || C(str);
    }

    public static boolean Q(String str) {
        if (str == null || str.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorageLogic", "union luckymoney logic\uff1aisOpenImIncludeAssociateRoomOrOpenIMUser :(username == null) || (username.length() <= 0) ", null);
            return false;
        }
        boolean z16 = P(str) || com.tencent.mm.storage.d3.d4(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorageLogic", "union luckymoney logic\uff1aisOpenImIncludeAssociateRoomOrOpenIMUser :%s ", Boolean.valueOf(z16));
        return z16;
    }

    public static boolean R(String str) {
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 == null) {
            return false;
        }
        return e2VarG0.R0(w1.s());
    }

    public static boolean S(String str) {
        return B(str) || com.tencent.mm.storage.d3.j4(str) || com.tencent.mm.storage.d3.w4(str) || com.tencent.mm.storage.d3.E3(str);
    }

    public static boolean T(String str) {
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 == null) {
            return false;
        }
        return e2VarG0.S0();
    }

    public static boolean U(com.tencent.mm.storage.p3 p3Var) {
        boolean zB4 = com.tencent.mm.storage.d3.b4(p3Var.l1());
        if (!zB4) {
            zB4 = p3Var.g2(2097152);
        }
        if (!zB4) {
            zB4 = p3Var.g2(8388608);
        }
        if (!zB4) {
            zB4 = p3Var.g2(TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        }
        if (!zB4) {
            zB4 = com.tencent.mm.storage.d3.B3(p3Var.l1());
        }
        return !zB4 ? com.tencent.mm.storage.d3.f4(p3Var.l1()) : zB4;
    }

    public static boolean V(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return str.startsWith("t.qq.com/") || str.startsWith("http://t.qq.com/");
    }

    public static boolean W(String str) {
        com.tencent.mm.storage.e2 e2VarG0;
        ((r53.r3) bv4.n0.c(r53.r3.class)).getClass();
        return com.tencent.mm.storage.d3.A4(str) && (e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str)) != null && e2VarG0.S0();
    }

    public static boolean X() {
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            return !"CN".equalsIgnoreCase(com.tencent.mm.sdk.platformtools.r4.H("wechat_reg_country").t("reg_country", "CN"));
        }
        if (!rg0.j1.a()) {
            return false;
        }
        String str = (String) rg0.j1.u().d().l(274436, null);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.r4.H("wechat_reg_country").A("reg_country", str);
        return !"CN".equalsIgnoreCase(str);
    }

    public static boolean Y(com.tencent.mm.storage.d3 d3Var) {
        return (d3Var.p1() & 1) != 0;
    }

    public static boolean Z(String str) {
        return str.equals("weixinsrc") || str.equalsIgnoreCase("gh_6e99ff560306");
    }

    public static String a(boolean z16, int i16) {
        switch (i16) {
            case 1:
                return z16 ? f314100f : f314099e;
            case 2:
                return z16 ? f314102h : f314101g;
            case 3:
                return z16 ? f314104j : f314103i;
            case 4:
                return z16 ? f314106l : f314105k;
            case 5:
                return z16 ? f314108n : f314107m;
            case 6:
                return f314109o;
            default:
                return "";
        }
    }

    public static void a0(com.tencent.mm.storage.d3 d3Var) {
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(2, l(d3Var)));
    }

    public static String b(String str, String str2, boolean z16, String... strArr) {
        if (com.tencent.mm.contact.d.f61766g.a()) {
            return m("usernameFlag", new String[]{str2}, z16, strArr);
        }
        StringBuilder sb6 = new StringBuilder(512);
        sb6.append(" and ( ");
        if ("@all.android".equals(str2)) {
            sb6.append(" 1 = 1");
        } else if ("@micromsg.qq.com".equals(str2)) {
            sb6.append(" ");
            sb6.append(str);
            sb6.append(" not like '%@%'");
        } else if ("@chatroom".equals(str2)) {
            sb6.append(" ");
            sb6.append(str);
            sb6.append(" like '%@chatroom'");
        } else if ("@talkroom".equals(str2)) {
            sb6.append(" ");
            sb6.append(str);
            sb6.append(" like '%@talkroom'");
        } else if ("@t.qq.com".equals(str2)) {
            sb6.append(" ");
            sb6.append(str);
            sb6.append(" like '%@t.qq.com'");
        } else if ("@qqim".equals(str2)) {
            sb6.append(" ");
            sb6.append(str);
            sb6.append(" like '%@qqim'");
        } else if ("@chatroom_exclusive".equals(str2)) {
            sb6.append(" ");
            sb6.append(str);
            sb6.append("not like %@chatroom");
        } else if ("@app".equals(str2)) {
            sb6.append(" ");
            sb6.append(str);
            sb6.append(" like '%@app'");
        } else if ("@openim".equals(str2)) {
            sb6.append(" ");
            sb6.append(str);
            sb6.append(" like '%@openim'");
        } else if ("@im.chatroom".equals(str2)) {
            sb6.append(" ");
            sb6.append(str);
            sb6.append(" like '%@im.chatroom'");
        }
        sb6.append(p(strArr));
        return sb6.toString();
    }

    public static void b0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        nh5.a.g(null, ((int) d3Var.f61774x2) != 0);
        nh5.a.g(null, d3Var.h1().length() > 0);
        d3Var.Q2();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(d3Var.h1(), d3Var);
        e0(d3Var, true);
    }

    public static String c(String str, String[] strArr, String... strArr2) {
        return com.tencent.mm.contact.d.f61766g.a() ? m("usernameFlag", strArr, false, strArr2) : k(str, strArr, strArr2);
    }

    public static void c0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        nh5.a.g(null, ((int) d3Var.f61774x2) != 0);
        nh5.a.g(null, d3Var.h1().length() > 0);
        d3Var.setType(d3Var.getType() | 32768);
        e0(d3Var, true);
    }

    public static boolean d(String str) {
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("BizServiceMuteWhitelist");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            String[] strArrSplit = strD.split(",");
            if (strArrSplit.length > 0) {
                for (String str2 : strArrSplit) {
                    if (str2.equals(str)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return f().contains(str);
    }

    public static void d0(com.tencent.mm.storage.d3 d3Var) {
        e0(d3Var, true);
    }

    public static boolean e(com.tencent.mm.storage.p3 p3Var) {
        String strL1 = p3Var.l1();
        if (B(strL1)) {
            if (!(strL1.equalsIgnoreCase("newsapp") || strL1.equalsIgnoreCase("qqmail"))) {
                return false;
            }
        }
        if (com.tencent.mm.storage.d3.c4(strL1) || com.tencent.mm.storage.d3.b4(strL1) || com.tencent.mm.storage.d3.U3(strL1) || p3Var.F0() == -1) {
            return false;
        }
        if (E(strL1)) {
            return true;
        }
        com.tencent.mm.storage.d3.Q3(strL1);
        return true;
    }

    public static void e0(com.tencent.mm.storage.d3 d3Var, boolean z16) {
        nh5.a.g(null, d3Var != null);
        if (((int) d3Var.f61774x2) == 0) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().i0(d3Var);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().m(d3Var.h1());
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(d3Var.h1(), d3Var);
        if (com.tencent.mm.storage.d3.d4(d3Var.h1()) || com.tencent.mm.storage.d3.g4(d3Var.h1()) || !z16) {
            return;
        }
        a0(d3Var);
    }

    public static HashSet f() {
        HashSet hashSet = new HashSet();
        hashSet.add("qqmail");
        hashSet.add("qmessage");
        hashSet.add("tmessage");
        hashSet.add("floatbottle");
        hashSet.add("facebookapp");
        hashSet.add("qqfriend");
        hashSet.add("newsapp");
        hashSet.add("feedsapp");
        hashSet.add("masssendapp");
        hashSet.add("blogapp");
        hashSet.add("voipapp");
        hashSet.add("voicevoipapp");
        hashSet.add("voiceinputapp");
        hashSet.add("googlecontact");
        hashSet.add("fmessage");
        hashSet.add("medianote");
        hashSet.add("qqsync");
        hashSet.add("lbsapp");
        hashSet.add("shakeapp");
        hashSet.add("linkedinplugin");
        hashSet.add("gh_43f2581f6fd6");
        hashSet.add("gh_3dfda90e39d6");
        hashSet.add("gh_f0a92aa7146c");
        hashSet.add("gh_579db1f2cf89");
        hashSet.add("gh_b4af18eac3d5");
        hashSet.add("gh_e087bb5b95e6");
        hashSet.add("weixin");
        hashSet.add("gh_25d9ac85a4bc");
        hashSet.add("gh_051d9102de63");
        return hashSet;
    }

    public static void f0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        if (((int) d3Var.f61774x2) == 0) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().i0(d3Var);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().m(d3Var.h1());
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(d3Var.h1(), d3Var);
    }

    public static HashSet g() {
        HashSet hashSet = new HashSet();
        hashSet.add("officialaccounts");
        hashSet.add("newsapp");
        for (String str : f314110p) {
            hashSet.add(str);
        }
        hashSet.add("weibo");
        hashSet.add("qqmail");
        hashSet.add("fmessage");
        hashSet.add("tmessage");
        hashSet.add("floatbottle");
        hashSet.add("lbsapp");
        hashSet.add("shakeapp");
        hashSet.add("medianote");
        hashSet.add("qqfriend");
        hashSet.add("readerapp");
        hashSet.add("newsapp");
        hashSet.add("blogapp");
        hashSet.add("facebookapp");
        hashSet.add("masssendapp");
        hashSet.add("meishiapp");
        hashSet.add("feedsapp");
        hashSet.add("voipapp");
        hashSet.add("filehelper");
        hashSet.add("officialaccounts");
        hashSet.add("service_officialaccounts");
        hashSet.add("BrandEcsTemplateMsg@fakeuser");
        hashSet.add("helper_entry");
        hashSet.add("pc_share");
        hashSet.add("cardpackage");
        hashSet.add("voicevoipapp");
        hashSet.add("voiceinputapp");
        hashSet.add("linkedinplugin");
        hashSet.add("appbrandcustomerservicemsg");
        hashSet.add("conversationboxservice");
        hashSet.add("message_fold");
        return hashSet;
    }

    public static void g0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        if (((int) d3Var.f61774x2) == 0) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().i0(d3Var);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().m(d3Var.h1());
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(d3Var.h1(), d3Var);
        xd4 xd4Var = new xd4();
        xd4Var.f414225d = d3Var.h1();
        if (d3Var.A2()) {
            xd4Var.f414226e = 1;
        } else {
            xd4Var.f414226e = 2;
        }
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(52, xd4Var));
    }

    public static List h() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorR = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().r();
        if (cursorR.moveToFirst()) {
            do {
                com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
                d3Var.convertFrom(cursorR);
                arrayList.add(d3Var);
            } while (cursorR.moveToNext());
        }
        cursorR.close();
        return arrayList;
    }

    public static void h0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        if (((int) d3Var.f61774x2) == 0) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().i0(d3Var);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().m(d3Var.h1());
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(d3Var.h1(), d3Var);
        yd4 yd4Var = new yd4();
        yd4Var.f415122d = d3Var.h1();
        if (d3Var.B2()) {
            yd4Var.f415123e = 1;
        } else {
            yd4Var.f415123e = 2;
        }
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(72, yd4Var));
    }

    public static int i() {
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        o3VarFa.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        Cursor cursorA = ((xu4.a0) o3VarFa.f183662d).a("select count(1) from (select verifyFlag from rcontact where type & 1 !=0 and type & 32 =0 and type & 8 =0  )", null, 2);
        int i16 = 0;
        if (cursorA != null && cursorA.moveToFirst()) {
            i16 = cursorA.getInt(0);
            cursorA.close();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "getNormalContactAndHelperCount, sql:%s, result:%d, time:%d", "select count(1) from (select verifyFlag from rcontact where type & 1 !=0 and type & 32 =0 and type & 8 =0  )", Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return i16;
    }

    public static void i0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3VarN = d3Var;
        }
        d3VarN.H2();
        if (com.tencent.mm.storage.d3.d4(d3Var.h1()) && o() != null) {
            r7 r7VarO = o();
            String strH1 = d3Var.h1();
            ((lo.h) r7VarO).getClass();
            new mo.c(true).a(new rx0.w(strH1, 1));
        }
        e0(d3VarN, true);
    }

    public static com.tencent.mm.storage.d3 j(String str) {
        return f314096b ? ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e0(str) : ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
    }

    public static void j0(String str, boolean z16) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            return;
        }
        if (z16) {
            d3VarN.setType(d3VarN.getType() | 256);
        } else {
            d3VarN.setType(d3VarN.getType() & (-257));
        }
        g0(d3VarN);
    }

    public static String k(String str, String[] strArr, String... strArr2) {
        StringBuilder sb6 = new StringBuilder(512);
        sb6.append(" and ( 1 != 1 ");
        for (String str2 : strArr) {
            if ("@all.android".equals(str2)) {
                sb6.append(" or 1 = 1");
            } else if ("@micromsg.qq.com".equals(str2)) {
                sb6.append(" or ");
                sb6.append(str);
                sb6.append(" not like '%@%'");
            } else if ("@chatroom".equals(str2)) {
                sb6.append(" or ");
                sb6.append(str);
                sb6.append(" like '%@chatroom'");
            } else if ("@talkroom".equals(str2)) {
                sb6.append(" or ");
                sb6.append(str);
                sb6.append(" like '%@talkroom'");
            } else if ("@t.qq.com".equals(str2)) {
                sb6.append(" or ");
                sb6.append(str);
                sb6.append(" like '%@t.qq.com'");
            } else if ("@qqim".equals(str2)) {
                sb6.append(" or ");
                sb6.append(str);
                sb6.append(" like '%@qqim'");
            } else if ("@chatroom_exclusive".equals(str2)) {
                sb6.append(" or ");
                sb6.append(str);
                sb6.append("not like %@chatroom");
            } else if ("@app".equals(str2)) {
                sb6.append(" or ");
                sb6.append(str);
                sb6.append(" like '%@app'");
            } else if ("@openim".equals(str2)) {
                sb6.append(" or ");
                sb6.append(str);
                sb6.append(" like '%@openim'");
            } else if ("@im.chatroom".equals(str2)) {
                sb6.append(" or ");
                sb6.append(str);
                sb6.append(" like '%@im.chatroom'");
            } else if ("@kefu.openim".equalsIgnoreCase(str2)) {
                sb6.append(" or ");
                sb6.append(str);
                sb6.append(" like '%@kefu.openim'");
            }
        }
        sb6.append(p(strArr2));
        return sb6.toString();
    }

    public static void k0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g("MicroMsg.ContactStorageLogic: user is null", d3Var != null);
        nh5.a.g("MicroMsg.ContactStorageLogic: contactId == 0", ((int) d3Var.f61774x2) != 0);
        nh5.a.g("MicroMsg.ContactStorageLogic: username length <= 0", d3Var.h1().length() > 0);
        d3Var.Q2();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(d3Var.h1(), d3Var);
    }

    public static uc4 l(com.tencent.mm.storage.d3 d3Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorageLogic", "oplog modContact user:%s remark:%s BitVal:%d BitValue2:%s isInConvBox:%s isTop:%s isMute:%s", d3Var.h1(), d3Var.F0(), Integer.valueOf(d3Var.getType()), Long.valueOf(d3Var.g1()), Boolean.valueOf(d3Var.y2()), Boolean.valueOf(d3Var.z2()), Boolean.valueOf(N(d3Var)));
        uc4 uc4Var = new uc4();
        oh5 oh5Var = new oh5();
        String strH1 = d3Var.h1();
        if (strH1 == null) {
            strH1 = "";
        }
        oh5Var.f406577d = strH1;
        oh5Var.f406578e = true;
        uc4Var.f411507d = oh5Var;
        oh5 oh5Var2 = new oh5();
        String strS0 = d3Var.S0();
        if (strS0 == null) {
            strS0 = "";
        }
        oh5Var2.f406577d = strS0;
        oh5Var2.f406578e = true;
        uc4Var.f411508e = oh5Var2;
        oh5 oh5Var3 = new oh5();
        String strY0 = d3Var.Y0();
        if (strY0 == null) {
            strY0 = "";
        }
        oh5Var3.f406577d = strY0;
        oh5Var3.f406578e = true;
        uc4Var.f411509f = oh5Var3;
        oh5 oh5Var4 = new oh5();
        String strZ0 = d3Var.Z0();
        if (strZ0 == null) {
            strZ0 = "";
        }
        oh5Var4.f406577d = strZ0;
        oh5Var4.f406578e = true;
        uc4Var.f411510g = oh5Var4;
        uc4Var.f411511h = d3Var.I;
        uc4Var.f411514m = -90206337;
        uc4Var.f411515n = d3Var.getType();
        uc4Var.N1 = 145L;
        uc4Var.O1 = d3Var.g1();
        oh5 oh5Var5 = new oh5();
        String strF0 = d3Var.F0();
        if (strF0 == null) {
            strF0 = "";
        }
        oh5Var5.f406577d = strF0;
        oh5Var5.f406578e = true;
        uc4Var.f411517p = oh5Var5;
        oh5 oh5Var6 = new oh5();
        String strI0 = d3Var.I0();
        if (strI0 == null) {
            strI0 = "";
        }
        oh5Var6.f406577d = strI0;
        oh5Var6.f406578e = true;
        uc4Var.f411520q = oh5Var6;
        oh5 oh5Var7 = new oh5();
        String strG0 = d3Var.G0();
        if (strG0 == null) {
            strG0 = "";
        }
        oh5Var7.f406577d = strG0;
        oh5Var7.f406578e = true;
        uc4Var.f411522r = oh5Var7;
        uc4Var.f411524s = d3Var.Q;
        oh5 oh5Var8 = new oh5();
        String strP0 = d3Var.P0();
        if (strP0 == null) {
            strP0 = "";
        }
        oh5Var8.f406577d = strP0;
        oh5Var8.f406578e = true;
        uc4Var.f411530v = oh5Var8;
        uc4Var.f411532w = d3Var.T;
        uc4Var.B = d3Var.U;
        String str = d3Var.V;
        if (str == null) {
            str = "";
        }
        uc4Var.A = str;
        uc4Var.f411540z = d3Var.v3();
        uc4Var.f411537y = d3Var.x3();
        String str2 = d3Var.f248422x0;
        uc4Var.H = str2 != null ? str2 : "";
        uc4Var.M = d3Var.p1();
        uc4Var.f411516o = 0;
        uc4Var.f411512i = new nh5();
        uc4Var.S = d3Var.w3();
        uc4Var.N1 = 145L;
        uc4Var.O1 = d3Var.g1();
        return uc4Var;
    }

    public static void l0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3VarN = d3Var;
        }
        d3VarN.setType(d3VarN.getType() | 64);
        d3VarN.Y1(d3Var.h2());
        if (com.tencent.mm.storage.d3.d4(d3Var.h1()) && o() != null) {
            r7 r7VarO = o();
            String strH1 = d3Var.h1();
            ((lo.h) r7VarO).getClass();
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new rx0.v(strH1, 1));
        }
        e0(d3VarN, true);
    }

    public static String m(String str, String[] strArr, boolean z16, String... strArr2) {
        StringBuilder sb6 = new StringBuilder(1024);
        if (z16) {
            sb6.append(" and ( ");
            sb6.append(str);
            sb6.append(" not in ( ");
        } else {
            sb6.append(" and ( ");
            sb6.append(str);
            sb6.append(" in ( ");
        }
        int length = strArr.length;
        int i16 = 0;
        for (String str2 : strArr) {
            if (i16 > 0 && i16 < length) {
                sb6.append(" , ");
            }
            if ("@all.android".equals(str2)) {
                sb6.append("1 = 1");
            } else if ("@micromsg.qq.com".equals(str2)) {
                sb6.append("0");
            } else if ("@chatroom".equals(str2)) {
                sb6.append(2L);
            } else if ("@talkroom".equals(str2)) {
                sb6.append(16L);
            } else if ("@t.qq.com".equals(str2)) {
                sb6.append(256L);
            } else if ("@qqim".equals(str2)) {
                sb6.append(1024L);
            } else if ("@app".equals(str2)) {
                sb6.append(32768L);
            } else if ("@openim".equals(str2)) {
                sb6.append(65536L);
            } else if ("@im.chatroom".equals(str2)) {
                sb6.append(4L);
            }
            i16++;
        }
        sb6.append(" ) ");
        sb6.append(p(strArr2));
        return sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m0(com.tencent.mm.storage.d3 r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.b2.m0(com.tencent.mm.storage.d3, boolean):void");
    }

    public static int n() {
        int iO = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().O(f314110p, w1.s(), "weixin", "helper_entry", "filehelper");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorageLogic", "getNormalContactCnt: count:%s", Integer.valueOf(iO));
        return iO;
    }

    public static void n0(com.tencent.mm.storage.d3 d3Var, String str) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        nh5.a.g(null, (d3VarN == null || str == null) ? false : true);
        d3VarN.y1(str);
        if (com.tencent.mm.storage.d3.d4(d3Var.h1()) && o() != null) {
            r7 r7VarO = o();
            String strH1 = d3Var.h1();
            ((lo.h) r7VarO).getClass();
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new rx0.t(strH1, str));
        }
        e0(d3VarN, true);
    }

    public static r7 o() {
        return (r7) bv4.n0.c(r7.class);
    }

    public static void o0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3VarN = d3Var;
        }
        d3VarN.setType(d3VarN.getType() | 256);
        d3VarN.Y1(d3Var.h2());
        g0(d3VarN);
    }

    public static String p(String... strArr) {
        StringBuilder sb6 = new StringBuilder(strArr != null ? (strArr.length + 1) << 4 : 8);
        if (!com.tencent.mm.sdk.platformtools.x8.N0(strArr)) {
            for (String str : strArr) {
                sb6.append(str);
            }
        }
        sb6.append(" ) ");
        return sb6.toString();
    }

    public static void p0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN != null && !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3Var = d3VarN;
        }
        d3Var.setType(d3Var.getType() | 1048576);
        f0(d3Var);
    }

    public static String q() {
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            return com.tencent.mm.sdk.platformtools.r4.H("wechat_reg_country").t("reg_country", "CN");
        }
        if (!rg0.j1.a()) {
            return "CN";
        }
        String str = (String) rg0.j1.u().d().l(274436, null);
        if (TextUtils.isEmpty(str)) {
            return "CN";
        }
        com.tencent.mm.sdk.platformtools.r4.H("wechat_reg_country").A("reg_country", str);
        return str;
    }

    public static void q0(String str, boolean z16, boolean z17) {
        nh5.a.g(null, !com.tencent.mm.sdk.platformtools.x8.K0(str));
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            return;
        }
        d3VarN.setType(d3VarN.getType() | 2048);
        if (com.tencent.mm.storage.d3.E4(d3VarN.h1())) {
            d3VarN.k3(false);
        } else {
            d3VarN.b2(d3VarN.g1() & (-129));
            d3VarN.k3(false);
        }
        if ((com.tencent.mm.storage.d3.d4(str) || com.tencent.mm.storage.d3.h4(str)) && o() != null) {
            ((lo.h) o()).getClass();
            if (com.tencent.mm.storage.d3.h4(str)) {
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new rx0.n(str, 1));
            } else {
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new rx0.x(str, 1));
            }
        }
        e0(d3VarN, z17);
        if (z16) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().U(str);
        }
    }

    public static String r(com.tencent.mm.storage.e2 e2Var, String str, boolean z16) {
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        String strI0 = (!z16 || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0())) ? e2Var != null ? e2Var.I0(d3VarN.h1()) : null : d3VarN.F0();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
            strI0 = d3VarN.k2();
        }
        return com.tencent.mm.sdk.platformtools.x8.K0(strI0) ? d3VarN.h1() : strI0;
    }

    public static void r0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN != null && !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3Var = d3VarN;
        }
        d3Var.setType(d3Var.getType() | 131072);
        f0(d3Var);
    }

    public static String s(String str, String str2, boolean z16) {
        String strI0;
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
        if (!z16 || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0())) {
            com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
            strI0 = e2VarG0 != null ? e2VarG0.I0(d3VarN.h1()) : null;
        } else {
            strI0 = d3VarN.F0();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
            strI0 = d3VarN.F0();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
            strI0 = d3VarN.k2();
        }
        return com.tencent.mm.sdk.platformtools.x8.K0(strI0) ? d3VarN.h1() : strI0;
    }

    public static void s0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN != null && !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3Var = d3VarN;
        }
        d3Var.setType(d3Var.getType() | 262144);
        f0(d3Var);
    }

    public static int[] t(List list) {
        int[] iArr;
        System.currentTimeMillis();
        int[] iArrY = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().Y(list);
        System.currentTimeMillis();
        if (iArrY.length <= 0) {
            return null;
        }
        System.currentTimeMillis();
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        o3VarFa.getClass();
        System.currentTimeMillis();
        Cursor cursorA = ((xu4.a0) o3VarFa.f183662d).a(("select count(*) from rcontact where " + o3VarFa.P(list)) + " group by showHead", null, 2);
        System.currentTimeMillis();
        System.currentTimeMillis();
        int count = cursorA.getCount();
        System.currentTimeMillis();
        int i16 = 0;
        if (count > 0) {
            iArr = new int[count];
            for (int i17 = 0; i17 < count; i17++) {
                cursorA.moveToPosition(i17);
                iArr[i17] = cursorA.getInt(0);
            }
        } else {
            iArr = null;
        }
        cursorA.close();
        System.currentTimeMillis();
        if (iArr == null) {
            return null;
        }
        nh5.a.g(null, iArrY.length == iArr.length);
        int[] iArr2 = new int[iArr.length];
        int i18 = 0;
        int i19 = 0;
        while (i16 < iArrY.length) {
            iArr2[i18] = i19;
            i19 += iArr[i16];
            i16++;
            i18++;
        }
        return iArr2;
    }

    public static void t0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN != null && !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3Var = d3VarN;
        }
        d3Var.setType(d3Var.getType() | 524288);
        e0(d3Var, true);
    }

    public static int[] u(String[] strArr, String str, String str2, List list, String str3) {
        int[] iArr;
        System.currentTimeMillis();
        int[] iArrZ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().Z(strArr, str, str2, str3, list);
        System.currentTimeMillis();
        if (iArrZ.length <= 0) {
            return null;
        }
        System.currentTimeMillis();
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        o3VarFa.getClass();
        System.currentTimeMillis();
        int i16 = 0;
        Cursor cursorA = ((xu4.a0) o3VarFa.f183662d).a(("select count(*) from rcontact " + o3VarFa.I(str, str2, list) + o3VarFa.c0(strArr) + o3VarFa.T(str3)) + " group by showHead", null, 0);
        System.currentTimeMillis();
        System.currentTimeMillis();
        int count = cursorA.getCount();
        System.currentTimeMillis();
        if (count > 0) {
            iArr = new int[count];
            for (int i17 = 0; i17 < count; i17++) {
                cursorA.moveToPosition(i17);
                iArr[i17] = cursorA.getInt(0);
            }
        } else {
            iArr = null;
        }
        cursorA.close();
        System.currentTimeMillis();
        if (iArr == null) {
            return null;
        }
        if (iArrZ.length != iArr.length) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactStorageLogic", "[%s:%s] filterType:%s filterSearchStr:%s blocklist:%s searchString:%s", Integer.valueOf(iArrZ.length), Integer.valueOf(iArr.length), str, str2, list, str3);
            return null;
        }
        int[] iArr2 = new int[iArr.length];
        int i18 = 0;
        int i19 = 0;
        while (i16 < iArrZ.length) {
            iArr2[i18] = i19;
            i19 += iArr[i16];
            i16++;
            i18++;
        }
        return iArr2;
    }

    public static void u0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3VarN = d3Var;
        }
        d3VarN.setType(d3VarN.getType() & (-65));
        d3VarN.Y1(d3Var.h2());
        if (com.tencent.mm.storage.d3.d4(d3Var.h1()) && o() != null) {
            r7 r7VarO = o();
            String strH1 = d3Var.h1();
            ((lo.h) r7VarO).getClass();
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new rx0.v(strH1, 2));
        }
        e0(d3VarN, true);
    }

    public static String[] v(List list) {
        int i16;
        System.currentTimeMillis();
        int[] iArrY = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().Y(list);
        System.currentTimeMillis();
        if (iArrY.length <= 0) {
            return null;
        }
        String[] strArr = new String[iArrY.length];
        int i17 = 0;
        for (int i18 : iArrY) {
            char c16 = (char) i18;
            if (c16 == '{') {
                i16 = i17 + 1;
                strArr[i17] = "#";
            } else if (c16 == ' ') {
                i16 = i17 + 1;
                strArr[i17] = "$";
            } else {
                strArr[i17] = "" + c16;
                i17++;
            }
            i17 = i16;
        }
        return strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void v0(com.tencent.mm.storage.d3 r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.b2.v0(com.tencent.mm.storage.d3, boolean):void");
    }

    public static String[] w(String[] strArr, String str, String str2, String str3, List list) {
        int i16;
        System.currentTimeMillis();
        int[] iArrZ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().Z(strArr, str, str2, str3, list);
        System.currentTimeMillis();
        if (iArrZ.length <= 0) {
            return null;
        }
        String[] strArr2 = new String[iArrZ.length];
        int i17 = 0;
        for (int i18 : iArrZ) {
            char c16 = (char) i18;
            if (c16 == '{') {
                i16 = i17 + 1;
                strArr2[i17] = "#";
            } else if (c16 == ' ') {
                i16 = i17 + 1;
                strArr2[i17] = "$";
            } else {
                strArr2[i17] = "" + c16;
                i17++;
            }
            i17 = i16;
        }
        return strArr2;
    }

    public static void w0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3VarN = d3Var;
        }
        d3VarN.setType(d3VarN.getType() & (-257));
        d3VarN.Y1(d3Var.h2());
        g0(d3VarN);
    }

    public static List x() {
        LinkedList linkedList = new LinkedList();
        Cursor cursorJ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().J(256, false);
        if (cursorJ.getCount() == 0) {
            cursorJ.close();
            return linkedList;
        }
        cursorJ.moveToFirst();
        do {
            com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
            d3Var.convertFrom(cursorJ);
            linkedList.add(d3Var.h1());
        } while (cursorJ.moveToNext());
        cursorJ.close();
        linkedList.size();
        return linkedList;
    }

    public static void x0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN != null && !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3Var = d3VarN;
        }
        d3Var.setType(d3Var.getType() & (-1048577));
        f0(d3Var);
    }

    public static String y(String str) {
        return V(str) ? str.replace("http://t.qq.com/", "").replace("t.qq.com/", "") : "";
    }

    public static void y0(String str, boolean z16, boolean z17) {
        nh5.a.g(null, !com.tencent.mm.sdk.platformtools.x8.K0(str));
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            return;
        }
        d3VarN.setType(d3VarN.getType() & (-2049));
        if ((com.tencent.mm.storage.d3.d4(str) || com.tencent.mm.storage.d3.h4(str)) && o() != null) {
            ((lo.h) o()).getClass();
            if (com.tencent.mm.storage.d3.h4(str)) {
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new rx0.n(str, 2));
            } else {
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new rx0.x(str, 2));
            }
        }
        e0(d3VarN, z17);
        if (z16) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().X(str);
        }
    }

    public static int z(String str) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        nh5.a.g(null, (str == null ? "" : str).length() > 0);
        String lowerCase = str.trim().toLowerCase();
        if (lowerCase.endsWith("@chatroom")) {
            return 3;
        }
        if (com.tencent.mm.storage.d3.w4(lowerCase)) {
            return 13;
        }
        if (com.tencent.mm.storage.d3.j4(lowerCase)) {
            return 39;
        }
        if (com.tencent.mm.storage.d3.E3(lowerCase)) {
            return 3;
        }
        lowerCase.contains("@");
        return 3;
    }

    public static void z0(com.tencent.mm.storage.d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN != null && !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            d3Var = d3VarN;
        }
        d3Var.setType(d3Var.getType() & (-131073));
        f0(d3Var);
    }
}
