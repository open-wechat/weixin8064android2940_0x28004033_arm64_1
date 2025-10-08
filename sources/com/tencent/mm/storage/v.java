package com.tencent.mm.storage;

import android.database.Cursor;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class v extends f {

    /* renamed from: c */
    public static final String[] f183826c = {"CREATE TABLE IF NOT EXISTS bizchatmessage ( msgId INTEGER PRIMARY KEY, msgSvrId INTEGER , type INT, status INT, isSend INT, isShowTimer INTEGER, createTime INTEGER, talker TEXT, content TEXT, imgPath TEXT, reserved TEXT, lvbuffer BLOB, transContent TEXT, transBrandWording TEXT, bizChatId INTEGER DEFAULT -1, bizChatUserId TEXT, talkerId INTEGER, bizClientMsgId TEXT ) ", "CREATE INDEX IF NOT EXISTS  bizmessageChatIdIndex ON bizchatmessage ( bizChatId )", "CREATE INDEX IF NOT EXISTS  bizmessageSvrIdIndex ON bizchatmessage ( msgSvrId )", "CREATE INDEX IF NOT EXISTS  bizmessageTalkerIndex ON bizchatmessage ( talker )", "CREATE INDEX IF NOT EXISTS  bizmessageTalerStatusIndex ON bizchatmessage ( talker,status )", "CREATE INDEX IF NOT EXISTS  bizmessageCreateTimeIndex ON bizchatmessage ( createTime )", "CREATE INDEX IF NOT EXISTS  bizmessageCreateTaklerTimeIndex ON bizchatmessage ( talker,createTime )", "CREATE INDEX IF NOT EXISTS  bizmessageBizChatIdTypeCreateTimeIndex ON bizchatmessage ( bizChatId,type,createTime )", "CREATE INDEX IF NOT EXISTS  bizmessageSendCreateTimeIndex ON bizchatmessage ( status,isSend,createTime )", "CREATE INDEX IF NOT EXISTS  bizchatmessageTalkerTypeIndex ON bizchatmessage ( talker,type )", "CREATE INDEX IF NOT EXISTS  bizchatmessageTalkerClientMsgIdIndex ON bizchatmessage ( talker,bizClientMsgId )"};

    public v(s53.e0 e0Var) {
        super(e0Var);
        g(d(), "bizchatmessage");
        a(new s53.c0(16, "bizchatmessage", s53.c0.a(2500001L, 3000000L, 99000001L, 102000000L, -1L, -1L)));
    }

    @Override // com.tencent.mm.storage.f
    public boolean b(i8 i8Var, nt0.o9 o9Var) {
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizChatMessageStorage", "dealMsgSourceValue:message == null", null);
            return false;
        }
        i8Var.d1(-1L);
        if (o9Var != null) {
            if (bu0.z.f(i8Var.V0())) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(o9Var.f314376m)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizChatMessageStorage", "EnterpriseChat msgSourceValue error: %s", i8Var.G);
                    return false;
                }
                cu0.h hVar = new cu0.h();
                hVar.field_bizChatServId = o9Var.f314376m;
                hVar.field_brandUserName = i8Var.V0();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(o9Var.f314377n)) {
                    hVar.field_chatVersion = com.tencent.mm.sdk.platformtools.x8.O(o9Var.f314377n, -1);
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(o9Var.f314375l)) {
                    hVar.field_chatType = com.tencent.mm.sdk.platformtools.x8.O(o9Var.f314375l, com.tencent.mm.sdk.platformtools.x8.O(o9Var.f314374k, -1));
                } else if (!com.tencent.mm.sdk.platformtools.x8.K0(o9Var.f314374k)) {
                    hVar.field_chatType = com.tencent.mm.sdk.platformtools.x8.O(o9Var.f314374k, -1);
                }
                cu0.h hVarM = cu0.r.m(hVar);
                if (hVarM == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizChatMessageStorage", "dealMsgSourceValue:bizChatInfo == null!", null);
                    return false;
                }
                i8Var.d1(hVarM.field_bizChatLocalId);
                String str = o9Var.f314378o;
                if (str == null) {
                    str = "";
                }
                i8Var.e1(str);
                if (o9Var.f314380q.equals("1")) {
                    i8Var.p1(1);
                }
                i8Var.f1(o9Var.f314368e);
                if (i8Var.J0() != 1 && o9Var.f314378o != null) {
                    if (o9Var.f314378o.equals(bu0.x2.Ba().G0(i8Var.V0()))) {
                        i8Var.p1(1);
                    }
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(o9Var.f314378o)) {
                    cu0.a0 a0Var = new cu0.a0();
                    a0Var.field_userId = o9Var.f314378o;
                    a0Var.field_userName = o9Var.f314379p;
                    a0Var.field_brandUserName = i8Var.V0();
                    cu0.d0 d0VarBa = bu0.x2.Ba();
                    d0VarBa.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizChatUserInfoStorage", "updateUserName", null);
                    cu0.a0 a0VarX0 = d0VarBa.x0(a0Var.field_userId);
                    if (a0VarX0 == null) {
                        d0VarBa.insert(a0Var);
                    } else if (!com.tencent.mm.sdk.platformtools.x8.K0(a0Var.field_userName) && !a0Var.field_userName.equals(a0VarX0.field_userName)) {
                        a0VarX0.field_userName = a0Var.field_userName;
                        d0VarBa.R0(a0VarX0);
                    }
                }
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(o9Var.f314376m)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizChatMessageStorage", "is EnterpriseChat but contact not ready", null);
                return false;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.storage.f
    public void c(i8 i8Var) {
        nt0.o9 o9VarW;
        if (i8Var == null) {
            return;
        }
        String strV0 = i8Var.V0();
        if (TextUtils.isEmpty(strV0)) {
            return;
        }
        String str = i8Var.G;
        if (!TextUtils.isEmpty(str) && bu0.z.f(strV0) && (o9VarW = nt0.g9.w(str)) != null && TextUtils.equals(o9VarW.f314380q, "1")) {
            i8Var.p1(1);
        }
    }

    @Override // com.tencent.mm.storage.f
    public String f(String str) {
        nh5.a.g(null, str != null && str.length() > 0);
        if (bu0.z.f(str)) {
            return "bizchatmessage";
        }
        return null;
    }

    public int h(String str, long j16) {
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizChatMessageStorage", "getBizMsgCountFromMsgTable talker:%s,bizChatId:%s", str, Long.valueOf(j16));
            return -1;
        }
        int i16 = bu0.x2.Fa().R0(j16).field_msgCount;
        if (i16 != 0) {
            return i16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizChatMessageStorage", "geBiztMsgCount contactMsgCount is 0 ,go normal %s", str);
        return o(str, j16);
    }

    public final String i(String str) {
        long jE0 = ((b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma()).e0(str);
        if (jE0 <= 0) {
            return "";
        }
        return " createTime > " + jE0 + " AND ";
    }

    public Cursor j(String str, long j16) {
        System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizChatMessageStorage", "getImgMessage fail, argument is invalid", null);
            return null;
        }
        String strE = e(str);
        this.f183377a.getClass();
        Cursor cursorA = d().a("select * from " + strE + "  INDEXED BY bizmessageBizChatIdTypeCreateTimeIndex  where" + n(str, j16) + "AND type IN (3,39,13,43,62,44,49,268435505)  order by createTime", null, 0);
        System.currentTimeMillis();
        return cursorA;
    }

    public int k(String str, long j16) {
        StringBuilder sb6 = new StringBuilder("SELECT COUNT(*) FROM ");
        s53.e0 e0Var = this.f183377a;
        sb6.append(((k8) e0Var).ya(str));
        sb6.append(" WHERE ");
        sb6.append(i(str));
        sb6.append(n(str, j16));
        sb6.append("AND type IN (3,39,13,43,62,44,268435505,486539313)");
        e0Var.getClass();
        Cursor cursorA = d().a(sb6.toString(), null, 0);
        int i16 = cursorA.moveToLast() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public int l(String str, long j16, long j17) {
        i8 i8VarCh = sn0.g0.ch(str, j17);
        if (i8VarCh == null || i8VarCh.getMsgId() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizChatMessageStorage", "getCountEarlyThan fail, msg does not exist", null);
            return 0;
        }
        String strE = e(str);
        StringBuilder sb6 = new StringBuilder("SELECT COUNT(*) FROM ");
        sb6.append(strE);
        sb6.append(" INDEXED BY bizmessageBizChatIdTypeCreateTimeIndex  WHERE ");
        sb6.append(i(str));
        sb6.append(n(str, j16));
        sb6.append("AND type IN (3,39,13,43,62,44,268435505,486539313) AND createTime < ");
        this.f183377a.getClass();
        sb6.append(i8VarCh.getCreateTime());
        Cursor cursorA = d().a(sb6.toString(), null, 0);
        int i16 = cursorA.moveToLast() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public List m(String str, long j16, long j17, int i16, boolean z16) {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0 || i16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizChatMessageStorage", "getImgMessage fail, argument is invalid, limit = " + i16, null);
            return null;
        }
        s53.e0 e0Var = this.f183377a;
        long jI3 = ((k8) e0Var).i3(str, j17);
        if (jI3 == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizChatMessageStorage", "getImgMessage fail, msg is null", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z16) {
            StringBuilder sb6 = new StringBuilder("select * from ");
            sb6.append(e(str));
            sb6.append(" INDEXED BY bizmessageBizChatIdTypeCreateTimeIndex  where");
            sb6.append(n(str, j16));
            sb6.append("AND type IN (3,39,13,43,62,44,268435505,486539313) AND createTime > ");
            e0Var.getClass();
            sb6.append(jI3);
            sb6.append("  order by createTime ASC limit ");
            sb6.append(i16);
            string = sb6.toString();
        } else {
            StringBuilder sb7 = new StringBuilder("select * from ");
            sb7.append(e(str));
            sb7.append(" INDEXED BY bizmessageBizChatIdTypeCreateTimeIndex  where");
            sb7.append(n(str, j16));
            sb7.append("AND type IN (3,39,13,43,62,44,268435505,486539313) AND createTime < ");
            e0Var.getClass();
            sb7.append(jI3);
            sb7.append("  order by createTime DESC limit ");
            sb7.append(i16);
            string = sb7.toString();
        }
        Cursor cursorA = d().a(string, null, 0);
        if (cursorA.moveToFirst()) {
            while (!cursorA.isAfterLast()) {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorA);
                cursorA.moveToNext();
                if (z16) {
                    arrayList.add(i8Var);
                } else {
                    arrayList.add(0, i8Var);
                }
            }
        }
        cursorA.close();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizChatMessageStorage", "getBizChatImgVideoMessage spent : %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return arrayList;
    }

    public String n(String str, long j16) {
        return " bizChatId= " + j16 + " AND talker= '" + str + "'";
    }

    public int o(String str, long j16) {
        Cursor cursorA = d().a("SELECT COUNT(*) FROM " + e(str) + " WHERE " + n(str, j16), null, 0);
        int i16 = cursorA.moveToLast() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public i8 p(String str, long j16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        i8 i8Var = new i8();
        Cursor cursorA = d().a("select * from " + e(str) + " where" + n(str, j16) + "order by createTime DESC limit 1", null, 0);
        if (cursorA.getCount() != 0) {
            cursorA.moveToFirst();
            i8Var.convertFrom(cursorA);
        }
        cursorA.close();
        return i8Var;
    }
}
