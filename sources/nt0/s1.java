package nt0;

import android.content.res.Resources;
import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ChatroomChangeOwnerEvent;
import com.tencent.mm.autogen.events.GetChatRoomInfoDetailEvent;
import com.tencent.mm.autogen.mmdata.rpt.GroupUpgradeGuideHandleStruct;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import wq4.b14;
import wq4.c14;
import wq4.oh5;
import wq4.rc4;
import wq4.s94;

/* loaded from: classes7.dex */
public abstract class s1 {

    /* renamed from: a */
    public static final Map f314448a = new HashMap();

    /* renamed from: b */
    public static final c14 f314449b = new c14();

    /* renamed from: c */
    public static final rj.j f314450c = new rj.l(100);

    public static boolean A(String str) {
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatroomMembersLogic", "isNeedUpdateChatroomInfo member is null", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "isNeedUpdateChatroomInfo old:%s new:%s", Integer.valueOf(e2VarG0.field_oldChatroomVersion), Integer.valueOf(e2VarG0.field_chatroomVersion));
        return e2VarG0.field_oldChatroomVersion < e2VarG0.field_chatroomVersion;
    }

    public static boolean B(String str) {
        return str.toLowerCase().endsWith("@chatroom") || str.toLowerCase().endsWith("@im.chatroom");
    }

    public static boolean C(String str, String str2) {
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 != null) {
            return e2VarG0.R0(str2) || e2VarG0.O0(str2);
        }
        return false;
    }

    public static boolean D(String str) {
        return com.tencent.mm.storage.d3.E4(str) && !x(str, true);
    }

    public static void E(String str) {
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        com.tencent.mm.storage.e2 e2VarG0 = f2VarA.G0(str);
        if (e2VarG0 == null || e2VarG0.field_chatroomNoticeNew == 0) {
            return;
        }
        e2VarG0.field_chatroomNoticeNew = 0;
        f2VarA.replace(e2VarG0);
    }

    public static void F(String str, String str2) {
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        com.tencent.mm.storage.e2 e2VarG0 = f2VarA.G0(str);
        if (e2VarG0 == null || e2VarG0.field_chatroomNoticeNew == 0 || com.tencent.mm.sdk.platformtools.x8.K0(e2VarG0.field_xmlChatroomnotice) || !e2VarG0.field_xmlChatroomnotice.contains(str2)) {
            return;
        }
        e2VarG0.field_chatroomNoticeNew = 0;
        f2VarA.replace(e2VarG0);
    }

    public static com.tencent.mm.storage.d3 G(com.tencent.mm.storage.d3 d3Var, s94 s94Var) {
        d3Var.c2(yy0.j1.g(s94Var.f409716d));
        d3Var.U1(yy0.j1.g(s94Var.f409716d));
        d3Var.W1(yy0.j1.g(s94Var.f409716d));
        d3Var.X1(yy0.j1.g(s94Var.f409720h));
        d3Var.g3(s94Var.f409721i);
        d3Var.y1(yy0.j1.g(s94Var.f409722m));
        d3Var.C1(yy0.j1.g(s94Var.f409723n));
        d3Var.A1(yy0.j1.g(s94Var.f409720h));
        d3Var.P2(s94Var.f409725p);
        d3Var.a3(s94Var.f409729t);
        d3Var.d3(com.tencent.mm.storage.e9.q(s94Var.f409732w, s94Var.f409726q, s94Var.f409727r));
        d3Var.h3(s94Var.f409728s);
        return d3Var;
    }

    public static boolean H(String str) {
        String strS = w1.s();
        Iterator it = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(str).L0().f305921d.iterator();
        while (it.hasNext()) {
            mn.b bVar = (mn.b) it.next();
            if (strS.equals(bVar.f305929d)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "ChatroomMuteRefine announcement roomFlag: 0x%s, userName:%s", Integer.toHexString(bVar.f305931f), bVar.f305929d);
                return (bVar.f305931f & 4194304) == 0;
            }
        }
        return true;
    }

    public static boolean I(String str) {
        String strS = w1.s();
        Iterator it = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(str).L0().f305921d.iterator();
        while (it.hasNext()) {
            mn.b bVar = (mn.b) it.next();
            if (strS.equals(bVar.f305929d)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "ChatroomMuteRefine at all roomFlag: 0x%s, userName:%s", Integer.toHexString(bVar.f305931f), bVar.f305929d);
                return (bVar.f305931f & 2097152) == 0;
            }
        }
        return true;
    }

    public static boolean J(String str) {
        String strS = w1.s();
        Iterator it = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(str).L0().f305921d.iterator();
        while (it.hasNext()) {
            mn.b bVar = (mn.b) it.next();
            if (strS.equals(bVar.f305929d)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "ChatroomMuteRefine at me roomFlag: 0x%s, userName:%s", Integer.toHexString(bVar.f305931f), bVar.f305929d);
                return (bVar.f305931f & 1048576) == 0;
            }
        }
        return true;
    }

    public static void K(String str, com.tencent.mm.storage.e2 e2Var, int i16, com.tencent.mm.storage.d3 d3Var, boolean z16, boolean z17) {
        if (z17) {
            rc4 rc4Var = new rc4();
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = str;
            oh5Var.f406578e = true;
            rc4Var.f408955d = oh5Var;
            rc4Var.f408956e = i16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "refreshConvBoxOpLog() send ModChatRoomMsgBox ChatRoomName:%s Switch:%s", oh5Var, Integer.valueOf(i16));
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(74, rc4Var));
        }
        if (d3Var != null && !TextUtils.isEmpty(d3Var.h1())) {
            b2.e0(d3Var, z16);
        }
        if (d3Var == null || !com.tencent.mm.storage.d3.d4(d3Var.h1())) {
            return;
        }
        r7 r7Var = (r7) bv4.n0.c(r7.class);
        String strH1 = d3Var.h1();
        boolean z18 = i16 == 1;
        ((lo.h) r7Var).getClass();
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new rx0.p(strH1, z18 ? 1 : 2));
        Object[] objArr = new Object[2];
        objArr[0] = d3Var.h1();
        objArr[1] = Boolean.valueOf(i16 == 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "refreshConvBoxOpLog() send OpenIMModContactMsgFoldOplog name:%s isSet:%s", objArr);
    }

    public static boolean L(com.tencent.mm.storage.e2 e2Var) {
        if (e2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "updateChatroomMember error! member is null", null);
            return false;
        }
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(e2Var.field_chatroomname);
        if (e2VarG0 != null && !Objects.equals(e2VarG0.field_roomowner, e2Var.field_roomowner)) {
            ChatroomChangeOwnerEvent chatroomChangeOwnerEvent = new ChatroomChangeOwnerEvent();
            dl.e2 e2Var2 = chatroomChangeOwnerEvent.f51386g;
            e2Var2.getClass();
            e2Var2.getClass();
            e2Var2.getClass();
            chatroomChangeOwnerEvent.e();
        }
        if (e2VarG0 != null && e2VarG0.K0() > e2Var.K0() && e2VarG0.J0().size() != e2Var.J0().size()) {
            Integer numValueOf = Integer.valueOf(e2Var.K0());
            Integer numValueOf2 = Integer.valueOf(e2Var.J0().size());
            Integer numValueOf3 = Integer.valueOf(e2VarG0.K0());
            Integer numValueOf4 = Integer.valueOf(e2VarG0.J0().size());
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "current member version[%d,%d] must be > oldMember version[%d,%d], stack: %s", numValueOf, numValueOf2, numValueOf3, numValueOf4, com.tencent.mm.sdk.platformtools.c4.b(true));
            return false;
        }
        boolean zReplace = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().replace(e2Var);
        if (zReplace) {
            String str = e2Var.field_chatroomname;
            String str2 = e2Var.field_roomowner;
            com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
            com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(str, true);
            if (((int) d3VarN.f61774x2) != 0 && !com.tencent.mm.sdk.platformtools.x8.K0(str2) && !com.tencent.mm.sdk.platformtools.x8.K0(w1.s())) {
                if (str2.equals(w1.s())) {
                    d3VarN.K2(1, 1);
                } else {
                    d3VarN.K2(1, 0);
                }
                o3VarFa.o0(str, d3VarN);
            }
        }
        return zReplace;
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean M(java.lang.String r19, java.lang.String r20, wq4.ew r21, int r22, int r23, int r24, java.lang.String r25, mn.a r26, boolean r27, boolean r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 961
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.s1.M(java.lang.String, java.lang.String, wq4.ew, int, int, int, java.lang.String, mn.a, boolean, boolean):boolean");
    }

    public static boolean N(String str) {
        com.tencent.mm.storage.f2 f2VarA;
        com.tencent.mm.storage.e2 e2VarG0;
        if (!com.tencent.mm.storage.d3.E4(str) || (e2VarG0 = (f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a()).G0(str)) == null) {
            return false;
        }
        e2VarG0.field_roomflag = 1;
        return f2VarA.replace(e2VarG0);
    }

    public static boolean a(String str, Map map) {
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 == null) {
            return false;
        }
        for (String str2 : e2VarG0.J0()) {
            map.put(str2, e2VarG0.I0(str2));
        }
        return true;
    }

    public static void b(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "checkGetChatroomMemberDetail " + z16, null);
        if (z16 && f314449b.f396075d.isEmpty()) {
            return;
        }
        if (z16 || com.tencent.mm.sdk.platformtools.x8.q1((Integer) rg0.j1.u().d().l(15, null)) != 0) {
            ((rd5.t0) rd5.t0.f344539d).h(new r1(), "MicroMsg.ChatroomMembersLogic");
        }
    }

    public static void c(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "checkUpdateChatRoomInfoDetail username is null", null);
            return;
        }
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 != null) {
            if (e2VarG0.field_oldChatroomVersion < e2VarG0.field_chatroomVersion) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "checkUpdateChatRoomInfoDetail() %s update, stack:%s", str, com.tencent.mm.sdk.platformtools.c4.b(true));
                GetChatRoomInfoDetailEvent getChatRoomInfoDetailEvent = new GetChatRoomInfoDetailEvent();
                getChatRoomInfoDetailEvent.f51728g.f213277a = str;
                getChatRoomInfoDetailEvent.e();
            }
        }
    }

    public static String d(String str) {
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 == null) {
            return null;
        }
        return e2VarG0.field_chatroomnotice;
    }

    public static String e(String str) {
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 == null) {
            return null;
        }
        return e2VarG0.field_chatroomnoticeEditor;
    }

    public static long f(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 == null) {
            return -1L;
        }
        long j16 = e2VarG0.field_chatroomnoticePublishTime;
        return j16 == 0 ? jCurrentTimeMillis : j16;
    }

    public static String g(String str) {
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 == null) {
            return null;
        }
        return e2VarG0.field_xmlChatroomnotice;
    }

    public static void h(String str, int i16) {
        if (com.tencent.mm.sdk.platformtools.x8.q1((Integer) rg0.j1.u().d().l(15, null)) != 0) {
            Map map = f314448a;
            if (com.tencent.mm.sdk.platformtools.x8.N(((HashMap) map).get(str), -1) != i16) {
                ((HashMap) map).put(str, Integer.valueOf(i16));
                ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(str).f(str, i16).b();
                return;
            }
            return;
        }
        b14 b14Var = new b14();
        b14Var.f395247d = str;
        b14Var.f395248e = i16;
        c14 c14Var = f314449b;
        c14Var.f396075d.addFirst(b14Var);
        try {
            com.tencent.mm.sdk.platformtools.r4.H("getChatroomMemberDetail_" + rg0.m.i()).D("detail", c14Var.toByteArray());
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "getChatroomMemberDetail " + e16.getMessage(), null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "getChatroomMemberDetail " + b14Var.f395247d + " " + b14Var.f395248e, null);
    }

    public static String i(List list, int i16, String str) {
        String str2 = "";
        if (list != null && list.size() != 0) {
            if (i16 > 4 || i16 < 0) {
                i16 = 4;
            }
            int i17 = i16 - 1;
            int i18 = 0;
            while (true) {
                if (i18 >= list.size()) {
                    break;
                }
                String str3 = (String) list.get(i18);
                if (str3.length() >= 1) {
                    str2 = str2 + ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str3, false).l2();
                    if (i18 == i17 && i18 < list.size()) {
                        str2 = str2 + "...";
                        break;
                    }
                    if (i18 < list.size() - 1) {
                        str2 = str2 + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.b08);
                    }
                }
                i18++;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2) && !com.tencent.mm.sdk.platformtools.x8.K0(str) && u(str)) {
                return k();
            }
        }
        return str2;
    }

    public static String j(List list, String str) {
        String strI = i(list, -1, "");
        return (com.tencent.mm.sdk.platformtools.x8.K0(strI) && u(str)) ? k() : strI;
    }

    public static String k() {
        return com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dw);
    }

    public static String l(String str, String str2) {
        String str3;
        final i1 i1Var = i1.f314258g;
        Object obj = null;
        if (i1Var.f314261f) {
            String str4 = str2 + "::" + str;
            str3 = (String) i1Var.f314260e.a(str4);
            com.tencent.mm.sdk.platformtools.m2.j("ChatroomDisplayNameCache", "query value key=%s, value=%s", str4, str3);
            if (str3 != null && Math.random() < 0.2d) {
                ((rd5.t0) rd5.t0.f344539d).p(new j1(i1Var, str2, str, str3));
            }
        } else {
            str3 = null;
        }
        if (str3 != null) {
            return str3;
        }
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        if (f2VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "[getDisplayNameInRoom] null == mStg", null);
            return null;
        }
        com.tencent.mm.storage.e2 e2VarG0 = f2VarA.G0(str2);
        if (e2VarG0 == null) {
            return null;
        }
        String strI0 = e2VarG0.I0(str);
        if (i1Var.f314261f) {
            String str5 = str2 + "::" + str;
            rj.t tVar = i1Var.f314260e;
            synchronized (tVar) {
                rj.s sVar = (rj.s) tVar.f346449c.get(str5);
                if (sVar != null) {
                    obj = sVar.f346444e;
                }
            }
            String str6 = (String) obj;
            if (str6 == null || !str6.equals(strI0)) {
                com.tencent.mm.sdk.platformtools.m2.j("ChatroomDisplayNameCache", "update cache set %s=%s", str5, strI0);
                i1Var.f314260e.b(str5, strI0);
                ((rd5.t0) rd5.t0.f344539d).A("ChatroomDisplayNameCache_SYNC");
                rd5.u0 u0Var = rd5.t0.f344539d;
                Runnable runnable = new Runnable() { // from class: nt0.i1$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        i1Var.a();
                    }
                };
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.t(runnable, 2000L, "ChatroomDisplayNameCache_SYNC");
            }
        }
        return strI0;
    }

    public static List m(String str) {
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "chatroomName is null", null);
            return null;
        }
        if (B(str)) {
            return ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().d1(str);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "getMembersByChatRoomName: this is not room:[" + str + "]", null);
        return null;
    }

    public static List n(String str) {
        if (str.toLowerCase().endsWith("@chatroom")) {
            return ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().d1(str);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "getMembersByChatRoomName: room:[" + str + "]", null);
        return null;
    }

    public static int o(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
            if (f2VarA != null) {
                return f2VarA.S0(str);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "[getMembersCountByChatRoomName] cost:%s ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return 0;
        } finally {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "[getMembersCountByChatRoomName] cost:%s ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    public static String p(String str) {
        String str2 = "";
        if (str != null && B(str)) {
            List listM = m(str);
            int i16 = 0;
            while (listM != null) {
                LinkedList linkedList = (LinkedList) listM;
                if (i16 >= linkedList.size()) {
                    break;
                }
                String str3 = (String) linkedList.get(i16);
                if (str3.length() >= 1) {
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str3, true);
                    if (d3VarN == null) {
                        str2 = str2 + str3;
                    } else {
                        str2 = str2 + d3VarN.k2();
                    }
                    if (i16 < linkedList.size() - 1) {
                        str2 = str2 + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.b08);
                    }
                }
                i16++;
            }
        }
        return str2;
    }

    public static int q() {
        return ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("AssociateChatRoomLocalCheckMaxMemberCount", 200);
    }

    public static void r(String str, String str2, int i16, int i17) throws Resources.NotFoundException {
        if (w() && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            if (com.tencent.mm.sdk.platformtools.r4.H("room_upgrade_to_wework").getBoolean(str, false)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "handleAssociateOpenImChatroom %s member isHandle", str);
            } else {
                s(str, str2, i16, i17, null);
            }
        }
    }

    public static void s(String str, String str2, int i16, int i17, jc3.l lVar) throws Resources.NotFoundException {
        if (com.tencent.mm.storage.d3.A4(str)) {
            long j16 = i17;
            if ((j16 & 131072) == 131072 || (j16 & 65536) != 65536) {
                return;
            }
            com.tencent.mm.sdk.platformtools.r4.H("room_upgrade_to_wework").putBoolean(str, true);
            boolean zA = vx0.i.a();
            int iQ = q();
            Object[] objArr = new Object[5];
            objArr[0] = str;
            objArr[1] = str2 == null ? "null" : str2;
            objArr[2] = Integer.valueOf(i17);
            objArr[3] = Boolean.valueOf(zA);
            objArr[4] = Integer.valueOf(iQ);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "handleAssociateOpenImChatroom chatRoomName:%s chatroomOwner:%s chatroomStatus:%s isInstallWeWork:%s maxNum:%s", objArr);
            if (!zA || i16 >= iQ || !com.tencent.mm.sdk.platformtools.x8.D0(str2, w1.s())) {
                int i18 = !zA ? 1 : 0;
                if (!com.tencent.mm.sdk.platformtools.x8.D0(str2, w1.s())) {
                    i18 |= 2;
                }
                if (i16 >= iQ) {
                    i18 |= 4;
                }
                GroupUpgradeGuideHandleStruct groupUpgradeGuideHandleStruct = new GroupUpgradeGuideHandleStruct();
                groupUpgradeGuideHandleStruct.f55564d = groupUpgradeGuideHandleStruct.b("Roomid", str, true);
                groupUpgradeGuideHandleStruct.f55565e = i18;
                groupUpgradeGuideHandleStruct.k();
                return;
            }
            jc3.i.ga().j("30001001_1", lVar);
            com.tencent.mm.sdk.platformtools.r4.H("room_upgrade_to_wework").putBoolean("enter_show", true);
            String string = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.b0d);
            String string2 = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.b0f);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(string);
            stringBuffer.append(" <_wc_custom_link_ href=\"weixin://weixingroupupdate?roomname=");
            stringBuffer.append(str);
            stringBuffer.append("\">");
            stringBuffer.append(string2);
            stringBuffer.append("</_wc_custom_link_>");
            com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
            i8Var.p1(0);
            i8Var.G1(str);
            i8Var.C1(3);
            i8Var.g1(stringBuffer.toString());
            i8Var.h1(g9.m(str, System.currentTimeMillis() / 1000));
            i8Var.setType(10000);
            i8Var.i1(i8Var.F0() | 8);
            g9.x(i8Var);
            GroupUpgradeGuideHandleStruct groupUpgradeGuideHandleStruct2 = new GroupUpgradeGuideHandleStruct();
            groupUpgradeGuideHandleStruct2.f55564d = groupUpgradeGuideHandleStruct2.b("Roomid", str, true);
            groupUpgradeGuideHandleStruct2.f55565e = 0;
            groupUpgradeGuideHandleStruct2.k();
        }
    }

    public static boolean t(String str, ArrayList arrayList, String str2) {
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        com.tencent.mm.storage.e2 e2VarG1 = f2VarA.g1(str);
        List listM = (str.endsWith("@chatroom") || str.endsWith("@im.chatroom")) ? m(str) : new LinkedList();
        LinkedList linkedList = new LinkedList();
        int i16 = 0;
        if (listM == null) {
            while (i16 < arrayList.size()) {
                linkedList.add((String) arrayList.get(i16));
                i16++;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                e2VarG1.field_roomowner = str2;
            }
            e2VarG1.Z0(linkedList);
            e2VarG1.field_displayname = j(linkedList, str);
            e2VarG1.field_memberCount = linkedList.size();
            e2VarG1.field_roomowner = str2;
            return f2VarA.replace(e2VarG1);
        }
        for (int i17 = 0; i17 < listM.size(); i17++) {
            linkedList.add((String) listM.get(i17));
        }
        while (i16 < arrayList.size()) {
            if (!listM.contains(arrayList.get(i16))) {
                linkedList.add((String) arrayList.get(i16));
            }
            i16++;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            e2VarG1.field_roomowner = str2;
        }
        e2VarG1.Z0(linkedList);
        e2VarG1.field_displayname = j(linkedList, str);
        e2VarG1.field_memberCount = linkedList.size();
        return f2VarA.replace(e2VarG1);
    }

    public static synchronized boolean u(String str) {
        boolean z16 = com.tencent.mm.storage.d3.E4(str) && ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).c(str);
        boolean z17 = com.tencent.mm.storage.d3.E4(str) && !x(str, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "isChatroomDismiss = " + z16 + ", inChatRoom = " + z17, null);
        return z16 || z17;
    }

    public static boolean v() {
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_CHATROOM_MUTE_DETAIL_CLIENT_GRAY_BOOLEAN_SYNC, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "ChatroomMuteRefine enable:%s", Boolean.valueOf(zO));
        return zO;
    }

    public static boolean w() {
        return ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMForwardUpgradeChatRoomSwitch", 0) == 1;
    }

    public static boolean x(String str, boolean z16) {
        String str2 = (String) rg0.j1.u().d().l(2, null);
        List listM = m(str);
        if (listM == null) {
            if (!z16) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatroomMembersLogic", "isInChatRoom temp change", null);
            return true;
        }
        LinkedList linkedList = (LinkedList) listM;
        if (linkedList.size() != 0 && linkedList.contains(str2)) {
            return true;
        }
        linkedList.size();
        return false;
    }

    public static boolean y(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "username is null ", null);
            return false;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        return d3VarN != null && d3VarN.y2();
    }

    public static boolean z(String str) {
        List listD1;
        if (!com.tencent.mm.storage.d3.E4(str)) {
            return false;
        }
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        f2VarA.getClass();
        StringBuilder sb6 = new StringBuilder("select * from chatroom where chatroomname='");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("'");
        com.tencent.mm.storage.e2 e2Var = null;
        Cursor cursorA = f2VarA.f183386d.a(sb6.toString(), null, 2);
        if (cursorA.moveToFirst()) {
            e2Var = new com.tencent.mm.storage.e2();
            e2Var.convertFrom(cursorA);
        }
        cursorA.close();
        return !(e2Var != null && (e2Var.field_roomflag & 1) == 0) || (listD1 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().d1(str)) == null || ((LinkedList) listD1).size() == 0;
    }
}
