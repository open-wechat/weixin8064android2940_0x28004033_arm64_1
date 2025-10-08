package com.tencent.mm.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.util.Log;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.core.Database;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.kc;

/* loaded from: classes7.dex */
public class q3 extends ht4.y0 implements o7 {

    /* renamed from: i */
    public static final String[] f183698i;

    /* renamed from: d */
    public final ht4.i0 f183699d;

    /* renamed from: e */
    public j7 f183700e;

    /* renamed from: f */
    public final t3 f183701f = new t3(null);

    /* renamed from: g */
    public final ht4.t0 f183702g;

    /* renamed from: h */
    public final ht4.t0 f183703h;

    static {
        ht4.e0 e0Var = no.a.K1;
        f183698i = new String[]{ht4.l0.getCreateSQLs(e0Var, "rconversation"), ht4.l0.getCreateSQLs(e0Var, "rbottleconversation"), "CREATE TABLE IF NOT EXISTS conversation ( unReadCount INTEGER, status INT, isSend INT, createTime LONG, username VARCHAR(40), content TEXT, reserved TEXT );", "CREATE TABLE IF NOT EXISTS bottleconversation ( unReadCount INTEGER, status INT, isSend INT, createTime LONG, username VARCHAR(40), content TEXT, reserved TEXT );", "CREATE INDEX IF NOT EXISTS rconversation_unreadcount_index ON rconversation ( unReadCount )", "DROP INDEX IF EXISTS multi_index ", "DROP INDEX IF EXISTS rconversation_multi_index", "CREATE INDEX IF NOT EXISTS rconversation_parentref_index ON  rconversation ( parentRef )", "CREATE INDEX IF NOT EXISTS rbottleconversation_unreadcount_index ON  rbottleconversation ( unReadCount )", "CREATE INDEX IF NOT EXISTS rconversation_flag_parentref_index ON  rconversation ( flag,parentRef )"};
    }

    public q3(ht4.i0 i0Var) {
        boolean z16;
        r3 r3Var = new r3(this);
        this.f183702g = r3Var;
        r3Var.a(new q3$$a(), null);
        s3 s3Var = new s3(this);
        this.f183703h = s3Var;
        s3Var.a(new q3$$b(), null);
        nh5.a.g(null, i0Var instanceof xu4.a0);
        Cursor cursorA = i0Var.a("PRAGMA table_info( rconversation)", null, 2);
        int columnIndex = cursorA.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        while (true) {
            if (!cursorA.moveToNext()) {
                z16 = false;
                break;
            } else if (columnIndex >= 0 && "flag".equalsIgnoreCase(cursorA.getString(columnIndex))) {
                z16 = true;
                break;
            }
        }
        cursorA.close();
        ht4.e0 e0Var = no.a.K1;
        List<String> updateSQLs = ht4.l0.getUpdateSQLs(e0Var, "rconversation", i0Var);
        updateSQLs.addAll(ht4.l0.getUpdateSQLs(e0Var, "rbottleconversation", i0Var));
        Iterator<String> it = updateSQLs.iterator();
        while (it.hasNext()) {
            i0Var.i("rconversation", it.next());
        }
        if (!z16) {
            i0Var.i("rconversation", "update rconversation set flag = conversationTime");
        }
        this.f183699d = i0Var;
    }

    public static String E(String... strArr) {
        StringBuilder sb6 = new StringBuilder();
        for (String str : strArr) {
            if (sb6.length() > 0) {
                sb6.append(" or ");
            }
            sb6.append("parentRef");
            sb6.append(" = '");
            com.tencent.mm.sdk.platformtools.x8.n(str);
            sb6.append(str);
            sb6.append("'");
        }
        return sb6.toString();
    }

    public static String g(String str, List list) {
        StringBuilder sb6 = new StringBuilder("");
        if (list != null && list.size() > 0) {
            sb6.append(str);
            sb6.append(" not in (");
            int i16 = 0;
            while (i16 < list.size()) {
                sb6.append("\"");
                String str2 = (String) list.get(i16);
                com.tencent.mm.sdk.platformtools.x8.n(str2);
                sb6.append(str2);
                sb6.append("\"");
                sb6.append(i16 == list.size() + (-1) ? "" : ",");
                i16++;
            }
            sb6.append(") ");
        }
        return sb6.toString();
    }

    public Cursor A(int i16, List list, String str, boolean z16) {
        StringBuilder sb6 = new StringBuilder("select unReadCount, status, isSend, conversationTime, username, content, msgType, flag, digest, digestUser, attrflag, editingMsg, atCount, unReadMuteCount, UnReadInvite, hasTodo, hbMarkRed, remitMarkRed, hasSpecialFollow from rconversation where ");
        ht4.e0 e0Var = no.a.K1;
        if (str == null) {
            sb6.append(Q());
        } else if ("*".equals(str)) {
            sb6.append(" 1 = 1 ");
        } else {
            sb6.append("parentRef = '");
            com.tencent.mm.sdk.platformtools.x8.n(str);
            sb6.append(str);
            sb6.append("' ");
        }
        String strA = nt0.b2.a(false, i16);
        if (strA == null) {
            strA = "";
        }
        sb6.append(strA);
        if (list != null && list.size() > 0) {
            Iterator it = new ArrayList(list).iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                sb6.append(" and rconversation.username != '");
                sb6.append(str2);
                sb6.append("'");
            }
        }
        sb6.append(" order by flag desc");
        return this.f183699d.a(sb6.toString(), null, z16 ? 4 : 0);
    }

    public Cursor B(ArrayList arrayList, int i16, List list, String str) {
        StringBuilder sb6 = new StringBuilder(1024);
        sb6.append("select unReadCount, status, isSend, conversationTime, username, content, msgType,flag, digest, digestUser, attrflag, editingMsg, atCount, unReadMuteCount, UnReadInvite, editingQuoteMsgId, hasTodo, hbMarkRed, remitMarkRed, hasSpecialFollow, parentRef from rconversation where username in (");
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            if (i17 > 0) {
                sb6.append(',');
            }
            sb6.append('\'');
            sb6.append((String) arrayList.get(i17));
            sb6.append('\'');
        }
        sb6.append(") and ");
        ht4.e0 e0Var = no.a.K1;
        if (str == null) {
            sb6.append(Q());
        } else if ("*".equals(str)) {
            sb6.append(" 1 = 1 ");
        } else {
            sb6.append("parentRef = '");
            com.tencent.mm.sdk.platformtools.x8.n(str);
            sb6.append(str);
            sb6.append("' ");
        }
        String strA = nt0.b2.a(false, i16);
        if (strA == null) {
            strA = "";
        }
        sb6.append(strA);
        if (list != null && list.size() > 0) {
            Iterator it = new ArrayList(list).iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                sb6.append(" and rconversation.username != '");
                sb6.append(str2);
                sb6.append("'");
            }
        }
        return this.f183699d.j(sb6.toString(), null);
    }

    public Cursor C(int i16, List list, String str, boolean z16) {
        StringBuilder sb6 = new StringBuilder(1024);
        sb6.append("select unReadCount, status, isSend, conversationTime, username, content, msgType, flag, digest, digestUser, attrflag, editingMsg, atCount, unReadMuteCount, UnReadInvite, hasTodo, hbMarkRed, remitMarkRed, parentRef");
        sb6.append(" from rconversation where ");
        ht4.e0 e0Var = no.a.K1;
        if (str == null) {
            sb6.append(Q());
        } else if ("*".equals(str)) {
            sb6.append(" 1 = 1 ");
        } else {
            sb6.append("parentRef");
            sb6.append(" = '");
            com.tencent.mm.sdk.platformtools.x8.n(str);
            sb6.append(str);
            sb6.append("' ");
        }
        String strA = nt0.b2.a(false, i16);
        if (strA == null) {
            strA = "";
        }
        sb6.append(strA);
        if (list != null && list.size() > 0) {
            Iterator it = new ArrayList(list).iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                sb6.append(" and rconversation.username != '");
                sb6.append(str2);
                sb6.append("'");
            }
        }
        sb6.append(" order by flag desc");
        return this.f183699d.a(sb6.toString(), null, z16 ? 4 : 0);
    }

    public Cursor D(int i16, List list, String str, boolean z16, String str2) {
        String str3;
        String str4 = (str2 == null || str2.length() <= 0) ? " " : " and rconversation.username = rcontact.username ";
        StringBuilder sb6 = new StringBuilder("select unReadCount, status, isSend, conversationTime, rconversation.username, content, rconversation.msgType, rconversation.flag, rconversation.digest, rconversation.digestUser, rconversation.hasTrunc, rcontact.nickname from rconversation,rcontact  where rconversation.username = rcontact.username");
        sb6.append(str4);
        String strA = nt0.b2.a(false, i16);
        if (strA == null) {
            strA = "";
        }
        sb6.append(strA);
        String str5 = sb6.toString() + g(" and rconversation.username", list);
        if (z16) {
            str5 = str5 + " and ( verifyFlag & 8 ) = 0";
        }
        ht4.e0 e0Var = no.a.K1;
        if (str == null) {
            str5 = str5 + " and ( parentRef is null or parentRef = '' or " + E("message_fold") + " ) ";
        }
        if (str2 != null && str2.length() > 0) {
            str5 = str5 + z(str2);
        }
        if (str2 == null || str2.equals("")) {
            str3 = str5 + " order by flag desc, conversationTime desc";
        } else {
            str3 = str5 + " order by rconversation.username like \"%@chatroom\" asc";
        }
        return this.f183699d.j(str3, null);
    }

    public final String F(String str) {
        return d3.E3(str) ? "rbottleconversation" : "rconversation";
    }

    public int G(String str) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        Cursor cursorA = this.f183699d.a("select sum(unReadCount) from rconversation,rcontact where rconversation.username = rcontact.username".concat(str), null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public Cursor H() {
        return this.f183699d.j("SELECT rconversation.username, rconversation.unReadCount FROM rconversation WHERE unReadCount > 0 AND " + Q(), null);
    }

    public long I(p3 p3Var) {
        String strL1 = p3Var.l1();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strL1 == null) {
            strL1 = "";
        }
        if (strL1.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "insert conversation failed, username empty", null);
            return -1L;
        }
        p3Var.H1(v(p3Var));
        h(p3Var, true);
        long jC = this.f183699d.c(F(strL1), null, p3Var.convertTo());
        if (jC != -1) {
            b(2, this, p3Var.l1());
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "insert failed return -1, table:%s", F(strL1));
        }
        return jC;
    }

    public boolean J(p3 p3Var) {
        if (L(p3Var)) {
            return com.tencent.mm.sdk.platformtools.r4.H("message_fold_config2").n("fold_button_status_int_sync", 65536) != 65536;
        }
        return false;
    }

    public boolean K(String str) {
        if (M(str)) {
            return com.tencent.mm.sdk.platformtools.r4.H("message_fold_config2").n("fold_button_status_int_sync", 65536) != 65536;
        }
        return false;
    }

    public boolean L(p3 p3Var) {
        if (p3Var != null) {
            return s53.a.b(p3Var, 4, 0L) != 0;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "isPlacedTop failed, conversation null", null);
        return false;
    }

    public boolean M(String str) {
        if (str != null && str.length() > 0) {
            return L(p(str));
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "isPlacedTop failed", null);
        return false;
    }

    public String N(int i16, String str) {
        Map mapC;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || i16 != 49 || (mapC = com.tencent.mm.sdk.platformtools.da.c(str, "msg", null)) == null) {
            return null;
        }
        return (String) mapC.get(".msg.appmsg.title");
    }

    public void O(String str) {
        StringBuilder sb6 = new StringBuilder("Update rconversation set parentRef = '', unReadCount = 0");
        StringBuilder sb7 = new StringBuilder(" where username = \"");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb7.append(str);
        sb7.append("\"");
        sb6.append(sb7.toString());
        if (this.f183699d.i("rconversation", sb6.toString())) {
            b(3, this, str);
        }
    }

    public void P() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("msgCount", (Integer) 0);
        this.f183699d.e("rconversation", contentValues, null, null);
    }

    public final String Q() {
        StringBuilder sb6 = new StringBuilder();
        int iN = com.tencent.mm.sdk.platformtools.r4.M("message_fold_config2").n("fold_button_status_int_sync", 65536);
        if (iN == 262144 || iN == 65536) {
            sb6.append("((parentRef is null) or (parentRef in ('', 'message_fold')))");
            com.tencent.mm.sdk.platformtools.x8.n("message_fold");
        } else {
            sb6.append("((parentRef is null) or (parentRef=''))");
        }
        return sb6.toString();
    }

    public void R(String[] strArr, String str) {
        S(strArr, str, true, false);
    }

    public void S(String[] strArr, String str, boolean z16, boolean z17) {
        StringBuilder sb6 = new StringBuilder("Update rconversation set parentRef = '");
        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(str == null ? "" : str);
        sb6.append("' where 1 != 1 ");
        for (String str2 : strArr) {
            sb6.append(" or username = '");
            sb6.append(str2);
            sb6.append("'");
        }
        if (this.f183699d.i("rconversation", sb6.toString())) {
            if (z16) {
                for (String str3 : strArr) {
                    b(3, this, str3);
                }
            }
            if (z17) {
                b(3, this, str);
            }
        }
    }

    public boolean T(p3 p3Var) {
        if (p3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "setMoveUp conv == null", null);
            return false;
        }
        System.currentTimeMillis();
        ht4.i0 i0Var = this.f183699d;
        Cursor cursorA = i0Var.a("select max(conversationTime) as conversationTime from rconversation", null, 2);
        long j16 = 0;
        while (cursorA.moveToNext()) {
            j16 = cursorA.getLong(0);
        }
        cursorA.close();
        System.currentTimeMillis();
        long jA = kc.a();
        if (j16 > jA) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationStorage", "conversationTime=%s serverTime=%s diff=%s", Long.valueOf(j16), Long.valueOf(jA), Long.valueOf(jA - j16));
            j16 = jA;
        }
        long jB = s53.a.b(p3Var, 1, j16 + 1);
        StringBuilder sb6 = new StringBuilder("update ");
        sb6.append(F(p3Var.l1()));
        sb6.append(" set flag = ");
        sb6.append(jB);
        sb6.append(" where username = \"");
        String strL1 = p3Var.l1();
        com.tencent.mm.sdk.platformtools.x8.n(strL1);
        sb6.append(strL1);
        sb6.append("\"");
        boolean zI = i0Var.i("rconversation", sb6.toString());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "[setMoveUp] flag=%s result=%s", Long.valueOf(jB), Boolean.valueOf(zI));
        if (zI) {
            b(3, this, p3Var.l1());
        }
        return zI;
    }

    public boolean U(String str) {
        if (str == null || str.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "setPlacedTop conversation failed", null);
            return false;
        }
        if (p(str) == null) {
            p3 p3Var = new p3(str);
            p3Var.u1(System.currentTimeMillis());
            I(p3Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "setPlacedTop username = ".concat(str), null);
        }
        p3 p3VarP = p(str);
        i(p3VarP, true);
        if (p3VarP == null) {
            return false;
        }
        long jB = s53.a.b(p3VarP, 2, 0L);
        StringBuilder sb6 = new StringBuilder();
        sb6.append("update " + F(p3VarP.l1()) + " set flag = " + jB);
        if ("message_fold".equals(p3VarP.Z0())) {
            sb6.append(" , parentRef = '");
            String strZ0 = p3VarP.Z0();
            com.tencent.mm.sdk.platformtools.x8.n(strZ0);
            sb6.append(strZ0);
            sb6.append("' ");
        }
        sb6.append(" where username = \"");
        String strL1 = p3VarP.l1();
        com.tencent.mm.sdk.platformtools.x8.n(strL1);
        sb6.append(strL1);
        sb6.append("\"");
        boolean zI = this.f183699d.i("rconversation", sb6.toString());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "[setPlacedTop] flag=%s result=%s", Long.valueOf(jB), Boolean.valueOf(zI));
        if (zI) {
            b(3, this, p3VarP.l1());
        }
        return zI;
    }

    public boolean V(String str) {
        if (str == null || str.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "update conversation failed", null);
            return false;
        }
        p3 p3VarP = p(str);
        if (p3VarP == null || (p3VarP.g1() > 0 && str.equals(p3VarP.l1()))) {
            return true;
        }
        p3VarP.p1(p3VarP.D0() | 1048576);
        i(p3VarP, false);
        ContentValues contentValues = new ContentValues();
        contentValues.put("unReadCount", (Integer) 1);
        contentValues.put("atCount", (Integer) 0);
        contentValues.put("attrflag", Integer.valueOf(p3VarP.D0()));
        contentValues.put("parentRef", p3VarP.Z0());
        String strF = F(str);
        com.tencent.mm.sdk.platformtools.x8.n(str);
        int iE = this.f183699d.e(strF, contentValues, "username= ?", new String[]{str});
        if (iE > 0) {
            b(3, this, str);
        }
        return iE > 0;
    }

    public boolean W(p3 p3Var) {
        if (p3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "unSetPlacedTop conversation null", null);
            return false;
        }
        long jB = s53.a.b(p3Var, 3, p3Var.F0());
        StringBuilder sb6 = new StringBuilder();
        sb6.append("update " + F(p3Var.l1()) + " set flag = " + jB);
        if ("message_fold".equals(p3Var.Z0())) {
            sb6.append(" , parentRef = '' ");
        }
        sb6.append(" where username = \"");
        String strL1 = p3Var.l1();
        com.tencent.mm.sdk.platformtools.x8.n(strL1);
        sb6.append(strL1);
        sb6.append("\"");
        boolean zI = this.f183699d.i("rconversation", sb6.toString());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "[setPlacedTop] flag=%s result=%s", Long.valueOf(jB), Boolean.valueOf(zI));
        if (zI) {
            b(3, this, p3Var.l1());
        }
        return zI;
    }

    public boolean X(String str) {
        if (str != null && str.length() > 0) {
            return W(p(str));
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "unSetPlacedTop conversation failed", null);
        return false;
    }

    public int Y(p3 p3Var, String str) {
        return a0(p3Var, str, true, true);
    }

    public int Z(p3 p3Var, String str, boolean z16) {
        return a0(p3Var, str, z16, true);
    }

    public int a0(p3 p3Var, String str, boolean z16, boolean z17) {
        if (str == null || str.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "update conversation failed", null);
            return 0;
        }
        if (z16) {
            p3Var.H1(v(p3Var));
        }
        h(p3Var, z17);
        i(p3Var, false);
        int iE = this.f183699d.e(F(str), p3Var.convertTo(), "username=?", new String[]{str});
        if (iE != 0) {
            b(3, this, str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "update failed return 0,  table:%s", F(str));
        }
        return iE;
    }

    public boolean b0(String str, int i16, boolean z16, int i17) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        if (p(str) == null) {
            return true;
        }
        int i18 = z16 ? i17 | i16 : (~i16) & i17;
        if (i18 == i17) {
            return false;
        }
        if (i17 >= 0 && i17 < 536870912 && ((i18 >= 536870912 || i18 < 0) && str.contains("@"))) {
            com.tencent.mm.sdk.platformtools.m2.j("Conversition", "wrong add attr flag: %s, %s, %s, %s, %s", str, Integer.valueOf(i17), Integer.valueOf(i16), Boolean.valueOf(z16), new com.tencent.mm.sdk.platformtools.c4());
            ql3.f.INSTANCE.c(20435, 3, Integer.valueOf(i17), Integer.valueOf(i16), str);
        }
        StringBuilder sb6 = new StringBuilder("update ");
        sb6.append(F(str));
        sb6.append(" set attrflag = ");
        sb6.append(i18);
        sb6.append(" where username = \"");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("\"");
        boolean zI = this.f183699d.i("rconversation", sb6.toString());
        if (zI) {
            b(3, this, str);
        }
        return zI;
    }

    @Override // ht4.y0
    public boolean c() {
        return true;
    }

    public void c0(i8 i8Var) {
        boolean z16;
        String strV0 = i8Var.V0();
        p3 p3VarP = p(strV0);
        if (p3VarP != null && p3VarP.F0() > i8Var.getCreateTime() && p3VarP.F0() != Database.DictDefaultMatchValue) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "updateConvFromLastMsg ignore(maybe the system time is bigger than normal)", null);
            return;
        }
        if (p3VarP == null) {
            p3VarP = new p3(strV0);
            z16 = true;
        } else {
            z16 = false;
        }
        p3VarP.P1(i8Var.J0());
        p3VarP.b2(p3VarP.g1());
        p3VarP.n2(i8Var);
        p3VarP.V1(Integer.toString(i8Var.getType()));
        p3VarP.H1((p3VarP.O0() & 4611686018427387904L) | (i8Var.getCreateTime() & 72057594037927935L));
        if (z16) {
            I(p3VarP);
        } else {
            Y(p3VarP, strV0);
        }
    }

    @Override // ht4.y0
    public void d(ht4.w0 w0Var) {
        Iterator it = ((zq.c) zq.g.f(l7.class)).all().iterator();
        while (it.hasNext()) {
            ((l7) ((zq.q) it.next()).get()).g(w0Var.f264847a, w0Var.f264850d, w0Var.f264848b);
        }
    }

    public boolean d0(String str) {
        p3 p3VarP;
        if (str == null || str.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "update conversation failed", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "updateUnreadByTalker %s", str);
        p3 p3VarP2 = p(str);
        if (p3VarP2 != null) {
            i(p3VarP2, false);
            int iG1 = p3VarP2.g1();
            ht4.i0 i0Var = this.f183699d;
            if (iG1 == 0 && p3VarP2.i1() == 0 && str.equals(p3VarP2.l1())) {
                b0(str, 1048576, false, p3VarP2.D0());
                ContentValues contentValues = new ContentValues();
                contentValues.put("UnReadInvite", (Integer) 0);
                contentValues.put("atCount", (Integer) 0);
                contentValues.put("parentRef", p3VarP2.Z0());
                String strF = F(str);
                com.tencent.mm.sdk.platformtools.x8.n(str);
                if (i0Var.e(strF, contentValues, "username= ?", new String[]{str}) > 0) {
                    b(3, this, str);
                }
            } else {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("unReadCount", (Integer) 0);
                contentValues2.put("unReadMuteCount", (Integer) 0);
                contentValues2.put("UnReadInvite", (Integer) 0);
                contentValues2.put("atCount", (Integer) 0);
                contentValues2.put("attrflag", Integer.valueOf(p3VarP2.D0() & (-1048577)));
                contentValues2.put("parentRef", p3VarP2.Z0());
                String strF2 = F(str);
                com.tencent.mm.sdk.platformtools.x8.n(str);
                int iE = i0Var.e(strF2, contentValues2, "username= ?", new String[]{str});
                if (iE > 0) {
                    b(3, this, str);
                }
                if (d3.g4(str) && d3.f4(p3VarP2.Z0()) && (p3VarP = p(p3VarP2.Z0())) != null) {
                    String strL1 = p3VarP.l1();
                    ContentValues contentValues3 = new ContentValues();
                    int iG12 = p3VarP.g1() - p3VarP2.g1();
                    contentValues3.put("unReadCount", Integer.valueOf(iG12 > 0 ? iG12 : 0));
                    int iI1 = p3VarP.i1() - p3VarP2.i1();
                    contentValues3.put("unReadMuteCount", Integer.valueOf(iI1 > 0 ? iI1 : 0));
                    if (iG12 <= 0 && iI1 <= 0) {
                        contentValues3.put("attrflag", Integer.valueOf(p3VarP2.D0() & (-1048577)));
                    }
                    String strF3 = F(strL1);
                    com.tencent.mm.sdk.platformtools.x8.n(strL1);
                    int iE2 = i0Var.e(strF3, contentValues3, "username= ?", new String[]{strL1});
                    if (iE2 > 0) {
                        b(3, this, strL1);
                    }
                    iE = iE2;
                }
                if (iE <= 0) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // ht4.y0
    public boolean f() {
        ht4.i0 i0Var = this.f183699d;
        if (i0Var != null && !i0Var.m()) {
            return true;
        }
        Object[] objArr = new Object[1];
        objArr[0] = i0Var == null ? "null" : Boolean.valueOf(i0Var.m());
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationStorage", "shouldProcessEvent db is close :%s", objArr);
        return false;
    }

    public final void h(p3 p3Var, boolean z16) {
        if (p3Var == null) {
            return;
        }
        if (z16 && p3Var.g1() > 0 && (p3Var.D0() & 1048576) != 0) {
            p3Var.p1(p3Var.D0() & (-1048577));
        }
        if (!"message_fold".equals(p3Var.l1()) || L(p3Var)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "insert or update message_fold error!, stack: %s", Log.getStackTraceString(new Throwable()));
    }

    public final void i(p3 p3Var, boolean z16) {
        if (p3Var == null) {
            return;
        }
        if (d3.Q3(p3Var.l1())) {
            p3Var.W1(null);
            return;
        }
        if (z16) {
            if (p3Var.Z0() == null || p3Var.Z0().isEmpty() || p3Var.Z0().equals("message_fold")) {
                if (!L(p3Var) && p3Var.g1() == 0 && p3Var.i1() == 0 && !p3Var.g2(1048576) && !p3Var.g2(536870912)) {
                    if (com.tencent.mm.sdk.platformtools.r4.M("message_fold_config2").n("fold_button_status_int_sync", 65536) == 131072) {
                        p3Var.W1("message_fold");
                        return;
                    }
                }
                p3Var.W1(null);
                return;
            }
            return;
        }
        if (p3Var.Z0() == null || p3Var.Z0().isEmpty() || p3Var.Z0().equals("message_fold")) {
            if (p3Var.g1() == 0 && p3Var.i1() == 0 && !p3Var.g2(1048576) && !p3Var.g2(536870912) && L(p3Var)) {
                p3Var.W1("message_fold");
            } else if ("message_fold".equals(p3Var.Z0())) {
                p3Var.W1(null);
            }
        }
    }

    public void j(p3 p3Var, int i16, int i17) {
        String strL1 = p3Var.l1();
        Map map = nt0.g9.f314231b;
        if (StateEvent.Name.MESSAGE.equals(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().ya(strL1))) {
            String strL12 = p3Var.l1();
            if (strL12 == null) {
                strL12 = "";
            }
            if (strL12.length() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "countMsg conversation failed, username empty", null);
                return;
            }
            if (p3Var.W0() == 0) {
                p3Var.U1(nt0.g9.v(p3Var.l1()));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "getMsgCount from message table", null);
            } else if (i16 > 0) {
                p3Var.U1(p3Var.W0() - i16);
                if (p3Var.W0() < 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "msg < 0 ,some path must be ignore!", null);
                    p3Var.U1(0);
                }
            } else if (i17 > 0) {
                p3Var.U1(p3Var.W0() + i17);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "countMsg %d talker :%s deleteCount:%d insertCount:%d", Integer.valueOf(p3Var.W0()), p3Var.l1(), Integer.valueOf(i16), Integer.valueOf(i17));
        }
    }

    public void k(String str) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationStorage", "delChatContact username:%s  stack:%s", str, com.tencent.mm.sdk.platformtools.c4.b(true));
        if (this.f183699d.delete(F(str), "username=?", new String[]{str}) != 0) {
            b(5, this, str);
        }
    }

    public boolean l() {
        ht4.i0 i0Var = this.f183699d;
        boolean z16 = i0Var.i("rconversation", "delete from rconversation") || i0Var.i("rconversation", "delete from rbottleconversation");
        if (z16) {
            b(5, this, "");
        }
        return z16;
    }

    public void m(LinkedList linkedList) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationStorage", "deleteConversations   stack:%s", com.tencent.mm.sdk.platformtools.c4.b(true));
        if (linkedList == null || linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationStorage", "deleteConversation:namelist is null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("delete from rconversation where username='");
        sb6.append((String) linkedList.poll());
        sb6.append('\'');
        while (!linkedList.isEmpty()) {
            String str = (String) linkedList.poll();
            sb6.append(" or username='");
            sb6.append(str);
            sb6.append('\'');
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "deleteConversations:sql is %s", sb6.toString());
        this.f183699d.i("rconversation", sb6.toString());
    }

    public boolean n(String str) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationStorage", "deleteMessageEndByName nameTag:%s  stack:%s", str, com.tencent.mm.sdk.platformtools.c4.b(true));
        boolean zI = this.f183699d.i("rconversation", "delete from " + F(str) + " where username like '%" + str + "'");
        if (zI) {
            b(5, this, str);
        }
        return zI;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.storage.i8 o(s53.e0 r6, java.lang.String r7, int r8) {
        /*
            r5 = this;
            if (r8 != 0) goto La
            r0 = r6
            com.tencent.mm.storage.k8 r0 = (com.tencent.mm.storage.k8) r0
            com.tencent.mm.storage.i8 r0 = r0.b6(r7)
            goto L64
        La:
            r0 = r6
            com.tencent.mm.storage.k8 r0 = (com.tencent.mm.storage.k8) r0
            r0.getClass()
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            r2 = 0
            if (r1 == 0) goto L19
            r0 = r2
            goto L64
        L19:
            com.tencent.mm.storage.i8 r1 = new com.tencent.mm.storage.i8
            r1.<init>()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "select * from "
            r3.<init>(r4)
            java.lang.String r4 = r0.ya(r7)
            r3.append(r4)
            java.lang.String r4 = " where"
            r3.append(r4)
            java.lang.String r4 = r0.e1(r7)
            r3.append(r4)
            java.lang.String r4 = r0.Ba(r7)
            r3.append(r4)
            java.lang.String r4 = "order by createTime DESC limit "
            r3.append(r4)
            r3.append(r8)
            java.lang.String r4 = ",1"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            xu4.a0 r0 = r0.f183579r
            r4 = 2
            android.database.Cursor r0 = r0.a(r3, r2, r4)
            boolean r2 = r0.moveToFirst()
            if (r2 == 0) goto L60
            r1.convertFrom(r0)
        L60:
            r0.close()
            r0 = r1
        L64:
            if (r0 == 0) goto L85
            boolean r1 = r0.b3()
            r2 = 1
            if (r1 != 0) goto L7c
            int r1 = r0.F0()
            r3 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r3
            r3 = 0
            if (r1 == 0) goto L79
            r1 = r2
            goto L7a
        L79:
            r1 = r3
        L7a:
            if (r1 == 0) goto L7d
        L7c:
            r3 = r2
        L7d:
            if (r3 == 0) goto L85
            int r8 = r8 + r2
            com.tencent.mm.storage.i8 r6 = r5.o(r6, r7, r8)
            return r6
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.q3.o(s53.e0, java.lang.String, int):com.tencent.mm.storage.i8");
    }

    public p3 p(String str) {
        Cursor cursorK = this.f183699d.k(F(str), null, "username=?", new String[]{str}, null, null, null, 100);
        if (cursorK.moveToFirst()) {
            p3 p3Var = new p3();
            p3Var.convertFrom(cursorK);
            cursorK.close();
            return p3Var;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationStorage", "get null with username:" + str, null);
        cursorK.close();
        return null;
    }

    public List q(List list) {
        if (list == null) {
            list = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        String str = ("select username from rconversation" + g(" where username", list)) + " order by flag desc, conversationTime desc";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "getAllConvUserName sql %s", str);
        Cursor cursorJ = this.f183699d.j(str, null);
        int columnIndex = cursorJ.getColumnIndex(gl.d4.COL_USERNAME);
        while (cursorJ.moveToNext()) {
            arrayList.add(cursorJ.getString(columnIndex));
        }
        cursorJ.close();
        return arrayList;
    }

    public Cursor r(List list, int i16, int i17) {
        if (list == null) {
            list = new ArrayList();
        }
        String string = "select username from rconversation";
        int i18 = 0;
        while (i18 < list.size()) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append(i18 > 0 ? " and " : " where ");
            sb6.append("username != \"");
            String str = (String) list.get(i18);
            com.tencent.mm.sdk.platformtools.x8.n(str);
            sb6.append(str);
            sb6.append("\"");
            string = sb6.toString();
            i18++;
        }
        return this.f183699d.j(string + " order by flag desc, conversationTime desc limit " + i17 + " offset " + i16, null);
    }

    public Cursor s(int i16, List list, String str, int i17) {
        StringBuilder sb6 = new StringBuilder("select * from rconversation where ");
        ht4.e0 e0Var = no.a.K1;
        if (str == null) {
            sb6.append(Q());
        } else if ("*".equals(str)) {
            sb6.append(" 1 = 1 ");
        } else {
            sb6.append("parentRef = '");
            com.tencent.mm.sdk.platformtools.x8.n(str);
            sb6.append(str);
            sb6.append("' ");
        }
        String strA = nt0.b2.a(false, i16);
        if (strA == null) {
            strA = "";
        }
        sb6.append(strA);
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                sb6.append(" and rconversation.username != '");
                sb6.append(str2);
                sb6.append("'");
            }
        }
        sb6.append(" order by flag desc, conversationTime desc");
        if (i17 > 0) {
            sb6.append(" limit ");
            sb6.append(i17);
        }
        return this.f183699d.j(sb6.toString(), null);
    }

    public Cursor t(List list, int i16, List list2, String str, boolean z16, String str2) {
        StringBuilder sb6 = new StringBuilder("select unReadCount, status, isSend, conversationTime, rconversation.username, content, rconversation.msgType, rconversation.flag, rconversation.digest, rconversation.digestUser, rconversation.hasTrunc, rcontact.nickname from rconversation,rcontact  where rconversation.username = rcontact.username" + ((str2 == null || str2.length() <= 0) ? " " : " and rconversation.username = rcontact.username ") + "and (");
        for (int i17 = 0; i17 < list.size(); i17++) {
            if (i17 != list.size() - 1) {
                sb6.append("rconversation.username = '");
                sb6.append((String) list.get(i17));
                sb6.append("' OR ");
            } else {
                sb6.append("rconversation.username = '");
                sb6.append((String) list.get(i17));
                sb6.append("')");
            }
        }
        String strA = nt0.b2.a(false, i16);
        if (strA == null) {
            strA = "";
        }
        sb6.append(strA);
        sb6.append(g(" and rconversation.username", list2));
        if (z16) {
            sb6.append(" and ( verifyFlag & 8 ) = 0");
        }
        ht4.e0 e0Var = no.a.K1;
        if (str == null) {
            sb6.append(" and ( parentRef is null or parentRef = '' or " + E("message_fold", "conversationboxservice") + " ) ");
        }
        if (str2 != null && str2.length() > 0) {
            sb6.append(z(str2));
        }
        sb6.append("order by case rconversation.username ");
        for (int i18 = 0; i18 < list.size(); i18++) {
            sb6.append(" when '");
            sb6.append((String) list.get(i18));
            sb6.append("' then ");
            sb6.append(i18);
        }
        sb6.append(" end");
        return this.f183699d.j(sb6.toString().toString(), null);
    }

    public int u(String str) {
        String str2 = "SELECT COUNT(*) FROM rconversation WHERE parentRef = '" + str + "'";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "get enterprise conversation count, sql is %s", str2);
        Cursor cursorA = this.f183699d.a(str2, null, 2);
        if (cursorA != null) {
            i = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
            cursorA.close();
        }
        return i;
    }

    public final long v(p3 p3Var) {
        if (p3Var != null) {
            return s53.a.c(p3Var.O0(), p3Var.F0());
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return System.currentTimeMillis() & 72057594037927935L;
    }

    public j7 w() {
        if (this.f183700e == null) {
            ((ur.p0) ((k7) bv4.n0.c(k7.class))).getClass();
            com.tencent.mm.app.n7 n7Var = com.tencent.mm.app.n7.f50963f;
            if (n7Var.f50971d == null) {
                n7Var.f50971d = new com.tencent.mm.app.l7(n7Var);
            }
            this.f183700e = n7Var.f50971d;
        }
        return this.f183700e;
    }

    public p3 x(String str) {
        p3 p3Var = null;
        Cursor cursorS = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().s(1, null, str, -1);
        if (cursorS != null) {
            if (cursorS.getCount() > 0 && cursorS.moveToFirst()) {
                p3 p3Var2 = new p3();
                p3Var2.convertFrom(cursorS);
                p3Var = p3Var2;
            }
            cursorS.close();
        }
        return p3Var;
    }

    public String y(String str) {
        String str2 = "SELECT rconversation.username FROM rconversation WHERE parentRef = '" + str + "' ORDER BY conversationTime DESC, conversationTime DESC  LIMIT 1 ";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "get last enterprise conversation user, sql is %s", str2);
        Cursor cursorA = this.f183699d.a(str2, null, 2);
        if (cursorA != null) {
            if (cursorA.moveToFirst()) {
                String string = cursorA.getString(0);
                cursorA.close();
                return string;
            }
            cursorA.close();
        }
        return null;
    }

    public final String z(String str) {
        return " and ( rconversation.username like '%" + str + "%' or content like '%" + str + "%' or rcontact.nickname like '%" + str + "%' or rcontact.alias like '%" + str + "%' or rcontact.pyInitial like '%" + str + "%' or rcontact.quanPin like '%" + str + "%' or rcontact.conRemark like '%" + str + "%'  ) ";
    }
}
