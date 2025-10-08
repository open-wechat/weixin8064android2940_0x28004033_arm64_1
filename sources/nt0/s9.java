package nt0;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public abstract class s9 {

    /* renamed from: a */
    public static int f314453a;

    /* renamed from: b */
    public static final ConcurrentHashMap f314454b = new ConcurrentHashMap();

    /* renamed from: c */
    public static int f314455c = 1;

    /* renamed from: d */
    public static float f314456d = 0.4f;

    /* renamed from: e */
    public static float f314457e = 0.5f;

    /* renamed from: f */
    public static String f314458f;

    public static boolean A(com.tencent.mm.storage.i8 i8Var) {
        Map mapC;
        return (i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.G) || (mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.G, "msgsource", null)) == null || com.tencent.mm.sdk.platformtools.x8.D1((String) mapC.get(".msgsource.sec_msg_node.sfn"), 0) != 1) ? false : true;
    }

    public static boolean B(com.tencent.mm.storage.i8 i8Var) {
        return q(i8Var) == 1;
    }

    public static boolean C(com.tencent.mm.storage.i8 i8Var) {
        Map mapC;
        return (i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.G) || (mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.G, "msgsource", null)) == null || com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.sec_msg_node.url-click-type"), 0) == 0) ? false : true;
    }

    public static String D(int i16) {
        HashMap map = new HashMap();
        map.put(".msgsource.alnode.fr", String.valueOf(i16));
        return "<alnode><fr>" + com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".msgsource.alnode.fr"), 0) + "</fr></alnode>";
    }

    public static String E(Map map) {
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".msgsource.alnode.cf"), 0);
        String str = (String) map.get(".msgsource.alnode.inlenlist");
        StringBuilder sb6 = new StringBuilder("<alnode><cf>");
        sb6.append(iD1);
        sb6.append("</cf>");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            sb6.append("<inlenlist>");
            sb6.append(str);
            sb6.append("</inlenlist>");
        }
        sb6.append("</alnode>");
        return sb6.toString();
    }

    public static String F(String str, String str2, String str3) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            return null;
        }
        return "<" + str + "><" + str2 + ">" + str3 + "</" + str2 + "></" + str + ">";
    }

    public static String G(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        return "<sec_msg_node><uuid>" + str + "</uuid></sec_msg_node>";
    }

    public static String H(Map map) {
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".msgsource.sec_msg_node.sfn"), 0);
        String str = (String) map.get(".msgsource.sec_msg_node.show-h5");
        if (str == null) {
            str = "";
        }
        int iD12 = com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".msgsource.sec_msg_node.clip-len"), 0);
        String str2 = (String) map.get(".msgsource.sec_msg_node.share-tip-url");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get(".msgsource.sec_msg_node.sec-ctrl-flag");
        return "<sec_msg_node><sfn>" + iD1 + "</sfn><show-h5><![CDATA[" + str + "]]></show-h5><clip-len>" + iD12 + "</clip-len><share-tip-url><![CDATA[" + str2 + "]]></share-tip-url><sec-ctrl-flag><![CDATA[" + (str3 != null ? str3 : "") + "]]></sec-ctrl-flag><fold-reduce>" + com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".msgsource.sec_msg_node.fold-reduce"), 0) + "</fold-reduce><media-to-emoji>" + com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".msgsource.sec_msg_node.media-to-emoji"), 0) + "</media-to-emoji><block-range>" + com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".msgsource.sec_msg_node.block-range"), 0) + "</block-range><bubble-type>" + com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".msgsource.sec_msg_node.bubble-type"), 0) + "</bubble-type><preview-type>" + com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".msgsource.sec_msg_node.preview-type"), 0) + "</preview-type><url-click-type>" + com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".msgsource.sec_msg_node.url-click-type"), 0) + "</url-click-type></sec_msg_node>";
    }

    public static void I(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgSourceHelper", "parseMsgSource  has been Deprecated  by dk. at 20151218 [%s] %s ", str, "");
    }

    public static void J(String str, int i16, boolean z16) {
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgSourceHelper", "flag is 0.", null);
        } else if ("bizflag".equals(str)) {
            if (z16) {
                f314453a |= i16;
            } else {
                f314453a &= ~i16;
            }
        }
    }

    public static boolean K(com.tencent.mm.storage.i8 i8Var) {
        int iL = l(i8Var);
        return iL == 2 || iL == 4;
    }

    public static boolean L(com.tencent.mm.storage.i8 i8Var) {
        return l(i8Var) > 0;
    }

    public static void M(com.tencent.mm.storage.i8 i8Var, String str, boolean z16) {
        if (i8Var != null) {
            String str2 = i8Var.G;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || !str2.trim().startsWith("<msgsource>")) {
                str2 = "<msgsource></msgsource>";
            }
            i8Var.r3(str2.replaceAll("(?s)<alnode[^>]*>.*?</alnode>", "").replace("</msgsource>", str + "</msgsource>"));
            if (z16) {
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Db(i8Var.P0(), i8Var);
            }
        }
    }

    public static void N(com.tencent.mm.storage.i8 i8Var, String str, boolean z16) {
        if (i8Var != null) {
            String str2 = i8Var.G;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || !str2.trim().startsWith("<msgsource>")) {
                str2 = "<msgsource></msgsource>";
            }
            un4.b bVar = new un4.b();
            bVar.fromXml(str2);
            un4.q qVar = new un4.q();
            qVar.fromXml(str);
            un4.q qVar2 = new un4.q();
            if (bVar.u() != null) {
                qVar2 = bVar.u();
            }
            qVar2.Y(qVar.D());
            qVar2.R(qVar.y());
            qVar2.J(qVar.p());
            qVar2.U(qVar.A());
            qVar2.Q(qVar.x());
            qVar2.H(qVar.o());
            qVar2.S(qVar.z());
            qVar2.K(qVar.r());
            qVar2.E(qVar.k());
            qVar2.G(qVar.m());
            qVar2.L(qVar.s());
            qVar2.X(qVar.C());
            i8Var.r3(str2.replaceAll("(?s)<sec_msg_node[^>]*>.*?</sec_msg_node>", "").replace("</msgsource>", qVar2.toXml() + "</msgsource>"));
            if (z16) {
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Db(i8Var.P0(), i8Var);
            }
        }
    }

    public static void O(com.tencent.mm.storage.i8 i8Var, String str, boolean z16) {
        if (i8Var != null) {
            String str2 = i8Var.G;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || !str2.trim().startsWith("<msgsource>")) {
                str2 = "<msgsource></msgsource>";
            }
            try {
                String strU = u(str);
                String strSubstring = str2.indexOf("<sec_msg_node") >= 0 ? str2.substring(str2.indexOf("<sec_msg_node"), str2.indexOf("</sec_msg_node") + 12 + 3) : null;
                if (com.tencent.mm.sdk.platformtools.x8.K0(strSubstring)) {
                    String strU2 = u(str2);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strU) || !com.tencent.mm.sdk.platformtools.x8.K0(strU2)) {
                        return;
                    }
                    N(i8Var, G(strU), z16);
                    return;
                }
                i8Var.r3(str2.replace(strSubstring, strSubstring.replace(strSubstring.substring(strSubstring.indexOf("<uuid"), strSubstring.indexOf("</uuid") + 4 + 3), "<uuid>" + strU + "</uuid>")));
                if (z16) {
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Db(i8Var.P0(), i8Var);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgSourceHelper", e16, "updateSecMsgUUIDNode msg exception", new Object[0]);
            }
        }
    }

    public static String P(String str, long j16, long j17, long j18) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || !str.trim().startsWith("<msgsource>")) {
            str = "<msgsource></msgsource>";
        }
        StringBuilder sb6 = new StringBuilder("<share_msg><createtime>");
        sb6.append(j16 / 1000);
        sb6.append("</createtime><svrid>");
        sb6.append(j17);
        sb6.append("</svrid><newsvrid>");
        sb6.append(j18);
        sb6.append("</newsvrid></share_msg>");
        return str.replaceAll("(?s)<share_msg[^>]*>.*?</share_msg>", "").replace("</msgsource>", ((Object) sb6) + "</msgsource>");
    }

    public static String a(String str) {
        String string;
        Map mapC;
        Map mapC2;
        Map mapC3;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return n();
        }
        StringBuilder sb6 = new StringBuilder();
        String strP = p();
        if (strP == null) {
            strP = "";
        }
        sb6.append(strP);
        String str2 = null;
        if (sb6.length() > 0) {
            sb6.insert(0, "<msgsource>");
            sb6.append("</msgsource>");
            string = sb6.toString();
        } else {
            string = null;
        }
        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
        i8Var.r3(string);
        String strU = u(str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strU)) {
            c(i8Var, "sec_msg_node", "uuid", strU, false);
        }
        String str3 = (com.tencent.mm.sdk.platformtools.x8.K0(str) || (mapC = com.tencent.mm.sdk.platformtools.da.c(str, "msgsource", null)) == null) ? null : (String) mapC.get(".msgsource.alnode.fr");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            c(i8Var, "alnode", "fr", str3, false);
        }
        String str4 = (com.tencent.mm.sdk.platformtools.x8.K0(str) || (mapC3 = com.tencent.mm.sdk.platformtools.da.c(str, "msgsource", null)) == null) ? null : (String) mapC3.get(".msgsource.weappsourceUsername");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            try {
                String str5 = i8Var.G;
                StringBuffer stringBuffer = new StringBuffer();
                if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                    stringBuffer.append("<msgsource>");
                }
                stringBuffer.append("<weappsourceUsername>");
                stringBuffer.append(str4);
                stringBuffer.append("</weappsourceUsername>");
                if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                    stringBuffer.append("</msgsource>");
                    i8Var.r3(stringBuffer.toString());
                } else {
                    i8Var.r3(str5.replace("<msgsource>", "<msgsource>" + stringBuffer.toString()));
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgSourceHelper", e16, "assembleMsgSourceForWeAppSourceUsername msg exception", new Object[0]);
            }
        }
        un4.b bVar = new un4.b();
        un4.b bVar2 = new un4.b();
        String str6 = i8Var.G;
        if (str6 != null) {
            bVar.fromXml(str6);
        }
        bVar2.fromXml(str);
        if (bVar2.w() != null) {
            String strK = bVar2.w().k();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strK)) {
                if (bVar.w() == null) {
                    bVar.K(new un4.t());
                }
                bVar.w().m(strK);
            }
        }
        if (bVar2.t() != null) {
            String strK2 = bVar2.t().k();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strK2)) {
                if (bVar.t() == null) {
                    bVar.G(new un4.n());
                }
                bVar.t().m(strK2);
            }
            i8Var.r3(bVar.toXml());
        }
        Integer numO = bVar2.o();
        if (numO != null && numO.intValue() != 0) {
            bVar.B(numO);
        }
        Long lP = bVar2.p();
        if (lP != null && lP.longValue() != 0) {
            bVar.C(lP);
        }
        i8Var.r3(bVar.toXml());
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && (mapC2 = com.tencent.mm.sdk.platformtools.da.c(str, "msgsource", null)) != null) {
            str2 = (String) mapC2.get(".msgsource.atuserlist");
        }
        return !com.tencent.mm.sdk.platformtools.x8.K0(str2) ? str : i8Var.G;
    }

    public static String b(String str, String str2, String str3) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || !str.trim().startsWith("<msgsource>")) {
            str = "<msgsource></msgsource>";
        }
        return str.replaceAll("(?s)<" + str2 + "[^>]*>.*?</" + str2 + ">", "").replace("</msgsource>", str3 + "</msgsource>");
    }

    public static void c(com.tencent.mm.storage.i8 i8Var, String str, String str2, String str3, boolean z16) {
        String strSubstring;
        if (i8Var != null) {
            String str4 = i8Var.G;
            try {
                if (com.tencent.mm.sdk.platformtools.x8.K0(str4) || !str4.trim().startsWith("<msgsource>")) {
                    str4 = "<msgsource></msgsource>";
                }
                if (str4.indexOf("<" + str) >= 0) {
                    strSubstring = str4.substring(str4.indexOf("<" + str), str4.indexOf("</" + str) + str.length() + 3);
                } else {
                    strSubstring = null;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(strSubstring)) {
                    String strReplaceAll = str4.replaceAll("(?s)<" + str + "[^>]*>.*?</" + str + ">", "");
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(F(str, str2, str3));
                    sb6.append("</msgsource>");
                    i8Var.r3(strReplaceAll.replace("</msgsource>", sb6.toString()));
                    if (z16) {
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Db(i8Var.P0(), i8Var);
                        return;
                    }
                    return;
                }
                i8Var.r3(str4.replace(strSubstring, strSubstring.replace(strSubstring.substring(strSubstring.indexOf("<" + str2), strSubstring.indexOf("</" + str2) + str2.length() + 3), "<" + str2 + ">" + str3 + "</" + str2 + ">")));
                if (z16) {
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Db(i8Var.P0(), i8Var);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgSourceHelper", e16, "assembleMsgSourceNode msg exception", new Object[0]);
            }
        }
    }

    public static boolean d(com.tencent.mm.storage.i8 i8Var) {
        Map mapC;
        return i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.G) || (mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.G, "msgsource", null)) == null || com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.pua"), 0) == 0;
    }

    public static boolean e(com.tencent.mm.storage.i8 i8Var) {
        return q(i8Var) == 2;
    }

    public static String f(com.tencent.mm.storage.i8 i8Var) {
        String str = (String) rg0.j1.u().d().l(70, null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            rg0.j1.u().d().w(70, "");
        }
        StringBuilder sb6 = new StringBuilder("<msgsource>");
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        if (f314453a != 0) {
            sb6.append("<bizflag>");
            sb6.append(f314453a);
            sb6.append("</bizflag>");
        }
        if (i8Var != null) {
            String strU = u(i8Var.G);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strU)) {
                sb6.append(G(strU));
            }
            if (i8Var.getType() == 1) {
                sb6.append("<pua>1</pua>");
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(f314458f) && !sb6.toString().contains("<mppageidentity>")) {
            sb6.append(f314458f);
        }
        sb6.append(k());
        sb6.append("</msgsource>");
        String string = sb6.toString();
        return "<msgsource></msgsource>".equals(string) ? "" : string;
    }

    public static int g(com.tencent.mm.storage.i8 i8Var) {
        Map mapC;
        if (i8Var == null || (mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.G, "msgsource", null)) == null) {
            return 0;
        }
        String str = (String) mapC.get(".msgsource.bizflag");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return 0;
        }
        return com.tencent.mm.sdk.platformtools.x8.O(str, 0);
    }

    public static int h(com.tencent.mm.storage.i8 i8Var) {
        Map mapC;
        if (i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.G) || (mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.G, "msgsource", null)) == null) {
            return 0;
        }
        return com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.sec_msg_node.bubble-type"), 0);
    }

    public static int i(com.tencent.mm.storage.i8 i8Var) {
        Map mapC;
        if (i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.G) || (mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.G, "msgsource", null)) == null) {
            return 0;
        }
        return com.tencent.mm.sdk.platformtools.x8.D1((String) mapC.get(".msgsource.sec_msg_node.clip-len"), 0);
    }

    public static int j(com.tencent.mm.storage.i8 i8Var) {
        Map mapC;
        if (i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.G) || (mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.G, "msgsource", null)) == null) {
            return 0;
        }
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1((String) mapC.get(".msgsource.sec_msg_node.fold-reduce"), 0);
        if (iD1 <= 1 || com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.sec_msg_node.bubble-type"), 0) == 0) {
            return iD1;
        }
        return 1;
    }

    public static String k() {
        StringBuilder sb6 = new StringBuilder("");
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_KEFU_ENC_USERNAME_STRING_SYNC;
        String strV = r2VarD.v(y2Var, "");
        if (!strV.isEmpty()) {
            sb6.append("<enc_username>");
            sb6.append(strV);
            sb6.append("</enc_username>");
            rg0.j1.u().d().x(y2Var, null);
        }
        return sb6.toString();
    }

    public static int l(com.tencent.mm.storage.i8 i8Var) {
        return i8Var != null ? m(i8Var.G) : m("");
    }

    public static int m(String str) {
        Map mapC;
        if (f314455c == 0 || com.tencent.mm.sdk.platformtools.x8.K0(str) || (mapC = com.tencent.mm.sdk.platformtools.da.c(str, "msgsource", null)) == null) {
            return 0;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.sec_msg_node.media-to-emoji"), 0);
        if (iO <= 1) {
            return iO;
        }
        if (com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.sec_msg_node.bubble-type"), 0) == 0 && com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.sec_msg_node.preview-type"), 0) == 0) {
            return iO;
        }
        return 1;
    }

    public static String n() {
        StringBuilder sb6 = new StringBuilder();
        String strP = p();
        if (strP == null) {
            strP = "";
        }
        sb6.append(strP);
        sb6.append(k());
        if (sb6.length() <= 0) {
            return null;
        }
        sb6.insert(0, "<msgsource>");
        sb6.append("</msgsource>");
        return sb6.toString();
    }

    public static String o(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        return "<msgsource>" + G(str) + "</msgsource>";
    }

    public static String p() {
        StringBuilder sb6 = new StringBuilder();
        if (f314453a != 0) {
            sb6.append("<bizflag>");
            sb6.append(f314453a);
            sb6.append("</bizflag>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(f314458f) && !sb6.toString().contains("<mppageidentity>")) {
            sb6.append(f314458f);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgSourceHelper", "getMsgSourceSubTagsStr: " + ((Object) sb6), null);
        return sb6.toString();
    }

    public static int q(com.tencent.mm.storage.i8 i8Var) {
        Map mapC;
        if (i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.G) || (mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.G, "msgsource", null)) == null) {
            return 0;
        }
        return com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.sec_msg_node.preview-type"), 0);
    }

    public static long r(String str) {
        Map mapC;
        if (str == null || com.tencent.mm.sdk.platformtools.x8.K0(str) || (mapC = com.tencent.mm.sdk.platformtools.da.c(str, "msgsource", null)) == null) {
            return -1L;
        }
        return com.tencent.mm.sdk.platformtools.x8.E1((String) mapC.get(".msgsource.share_msg.svrid"));
    }

    public static String s(String str) {
        Map mapC;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (mapC = com.tencent.mm.sdk.platformtools.da.c(str, "msgsource", null)) == null) {
            return null;
        }
        return (String) mapC.get(".msgsource.strid");
    }

    public static String t(com.tencent.mm.storage.i8 i8Var) {
        Map mapC;
        if (i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.G) || (mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.G, "msgsource", null)) == null) {
            return "";
        }
        String str = (String) mapC.get(".msgsource.sec_msg_node.show-h5");
        return !com.tencent.mm.sdk.platformtools.x8.K0(str) ? str : "";
    }

    public static String u(String str) {
        Map mapC;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (mapC = com.tencent.mm.sdk.platformtools.da.c(str, "msgsource", null)) == null) {
            return null;
        }
        return (String) mapC.get(".msgsource.sec_msg_node.uuid");
    }

    public static boolean v(com.tencent.mm.storage.i8 i8Var) {
        Map mapC;
        return (i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.G) || (mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.G, "msgsource", null)) == null || com.tencent.mm.sdk.platformtools.x8.D1((String) mapC.get(".msgsource.sec_msg_node.block-range"), 0) == 0) ? false : true;
    }

    public static boolean w(com.tencent.mm.storage.i8 i8Var) {
        return h(i8Var) == 1;
    }

    public static boolean x(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return false;
        }
        int iJ = j(i8Var);
        if (!i8Var.a3() || iJ < 3) {
            return i8Var.L2() && iJ >= 2;
        }
        return true;
    }

    public static boolean y(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return false;
        }
        int iJ = j(i8Var);
        if (!i8Var.a3() || iJ <= 3) {
            return i8Var.L2() && iJ > 2;
        }
        return true;
    }

    public static boolean z(com.tencent.mm.storage.i8 i8Var) {
        if (h(i8Var) == 2) {
            return true;
        }
        if (i8Var == null || !i8Var.M2()) {
            return A(i8Var);
        }
        return true;
    }
}
