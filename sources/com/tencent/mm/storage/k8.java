package com.tencent.mm.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Looper;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.autogen.mmdata.rpt.CmdProcFailedStruct;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import com.tencent.wcdb.database.SQLiteStatement;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public class k8 extends ht4.q0 implements s53.e0 {

    /* renamed from: z */
    public static final String[] f183567z = {"CREATE TABLE IF NOT EXISTS message ( msgId INTEGER PRIMARY KEY, msgSvrId INTEGER , type INT, status INT, isSend INT, isShowTimer INTEGER, createTime INTEGER, talker TEXT, content TEXT, imgPath TEXT, reserved TEXT, lvbuffer BLOB, transContent TEXT,transBrandWording TEXT ,talkerId INTEGER, bizClientMsgId TEXT, bizChatId INTEGER DEFAULT -1, bizChatUserId TEXT, msgSeq INTEGER, flag INT, solitaireFoldInfo BLOB, historyId TEXT) "};

    /* renamed from: d */
    public final o7 f183568d;

    /* renamed from: e */
    public final h7 f183569e;

    /* renamed from: g */
    public final List f183571g;

    /* renamed from: h */
    public s53.c0 f183572h;

    /* renamed from: p */
    public final rj.j f183577p;

    /* renamed from: q */
    public final rj.j f183578q;

    /* renamed from: r */
    public final xu4.a0 f183579r;

    /* renamed from: s */
    public final a4 f183580s;

    /* renamed from: t */
    public int f183581t;

    /* renamed from: u */
    public final ht4.t0 f183582u;

    /* renamed from: v */
    public final Map f183583v;

    /* renamed from: w */
    public boolean f183584w;

    /* renamed from: x */
    public String f183585x;

    /* renamed from: y */
    public long f183586y;

    /* renamed from: f */
    public final List f183570f = new CopyOnWriteArrayList();

    /* renamed from: i */
    public final rj.j f183573i = new mn0.i(100);

    /* renamed from: m */
    public final rj.j f183574m = new mn0.i(100);

    /* renamed from: n */
    public final rj.j f183575n = new mn0.i(100);

    /* renamed from: o */
    public final rj.j f183576o = new mn0.i(100);

    public k8(xu4.a0 a0Var, h7 h7Var, o7 o7Var) {
        new mn0.i(100);
        this.f183577p = new mn0.i(100);
        this.f183578q = new mn0.i(500);
        this.f183580s = new a4();
        this.f183581t = 0;
        this.f183582u = new j8(this);
        this.f183583v = new HashMap();
        this.f183584w = false;
        this.f183585x = "";
        this.f183586y = 0L;
        this.f183579r = a0Var;
        this.f183569e = h7Var;
        this.f183568d = o7Var;
        rg0.j1.i();
        if (((Integer) rg0.j1.u().d().l(348169, 0)).intValue() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "deleted dirty msg ,count is %d", Integer.valueOf(a0Var.delete(StateEvent.Name.MESSAGE, "msgId> ? ", new String[]{"80000000"})));
            rg0.j1.i();
            rg0.j1.u().d().w(348169, 1);
        }
        lb(a0Var, StateEvent.Name.MESSAGE);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = a0Var.b(Thread.currentThread().getId());
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"CREATE INDEX IF NOT EXISTS messageIdIndex ON message ( msgId )", "CREATE INDEX IF NOT EXISTS messageSvrIdIndex ON message ( msgSvrId )", "CREATE INDEX IF NOT EXISTS messageSendCreateTimeIndex ON message ( status,isSend,createTime )", "CREATE INDEX IF NOT EXISTS messageCreateTimeIndex ON message ( createTime )", "CREATE INDEX IF NOT EXISTS messageTaklerIdTypeCreateTimeIndex ON message ( talkerId,type,createTime )", "CREATE INDEX IF NOT EXISTS messageTalkerIdStatusIndex ON message ( talkerId,status )", "CREATE INDEX IF NOT EXISTS messageTalkerIdCreateTimeIsSendIndex ON message ( talkerId,isSend,createTime )", "CREATE INDEX IF NOT EXISTS messageTalkerIdCreateTimeIndex ON message ( talkerId,createTime )", "CREATE INDEX IF NOT EXISTS messageTalkerIdSvrIdIndex ON message ( talkerId,msgSvrId )", "CREATE INDEX IF NOT EXISTS messageTalkerIdTypeIndex ON message ( talkerId,type )", "CREATE INDEX IF NOT EXISTS messageTalkerTypeIndex ON message ( talker,type )", "CREATE INDEX IF NOT EXISTS messagemessageTalkerMsgSeqIndex ON message ( talker,msgSeq )", "CREATE INDEX IF NOT EXISTS messagemessageTalkerFlagMsgSeqIndex ON message ( talker,flag,msgSeq )"};
        strArr[4] = "CREATE INDEX IF NOT EXISTS  messageCreateTaklerTypeTimeIndex ON message ( talker,type,createTime )";
        strArr[5] = "CREATE INDEX IF NOT EXISTS  messageTalkerStatusIndex ON message ( talker,status )";
        strArr[6] = "CREATE INDEX IF NOT EXISTS  messageTalkerCreateTimeIsSendIndex ON message ( talker,isSend,createTime )";
        strArr[7] = "CREATE INDEX IF NOT EXISTS  messageCreateTaklerTimeIndex ON message ( talker,createTime )";
        strArr[8] = "CREATE INDEX IF NOT EXISTS  messageTalkerSvrIdIndex ON message ( talker,msgSvrId )";
        arrayList.addAll(Arrays.asList(strArr));
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            a0Var.i(StateEvent.Name.MESSAGE, (String) arrayList.get(i16));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "build new index last %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
        a0Var.h(jB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "executeMsgInitSQL last %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        if (this.f183571g == null) {
            this.f183571g = new LinkedList();
        }
        ((LinkedList) this.f183571g).clear();
        s53.c0 c0Var = new s53.c0(1, StateEvent.Name.MESSAGE, s53.c0.a(1L, 1000000L, 10000000L, 90000000L, 500000001L, 1500000001L));
        synchronized (this.f183571g) {
            ((LinkedList) this.f183571g).add(c0Var);
        }
        Jb(c0Var);
    }

    public long A5(String str) {
        Cursor cursorA = this.f183579r.a("select createTime from message where" + e1(str) + Ba(str) + "order by createTime DESC LIMIT 1 ", null, 2);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "get last message create time failed " + str, null);
            return -1L;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return -1L;
        }
        long j16 = cursorA.getLong(0);
        cursorA.close();
        return j16;
    }

    public long A6(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return 0L;
        }
        String str2 = "select msgSeq from message where" + Ba(str) + "order by msgSeq DESC LIMIT 1 ";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "get last message msgseq: " + str2, null);
        Cursor cursorA = this.f183579r.a(str2, null, 2);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "get last message msgseq failed " + str, null);
            return 0L;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return 0L;
        }
        long j16 = cursorA.getLong(0);
        cursorA.close();
        return j16;
    }

    public String Ba(String str) {
        ya(str);
        StringBuilder sb6 = new StringBuilder(" talker= '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("' ");
        return sb6.toString();
    }

    public Cursor C3(String str, int i16) {
        return this.f183579r.l(ya(str), null, "isSend=? AND" + Ba(str) + "AND status!=?  order by msgId DESC limit " + i16, new String[]{"0", "4"}, null, null, null);
    }

    public long C5(String str) {
        Cursor cursorA = this.f183579r.a("select createTime from " + ya(str) + " where" + e1(str) + Ba(str) + "order by createTime DESC LIMIT 1 ", null, 2);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "get last message create time failed " + str, null);
            return -1L;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return -1L;
        }
        long j16 = cursorA.getLong(0);
        cursorA.close();
        return j16;
    }

    public Cursor C9(String str, int i16, int i17) {
        return this.f183579r.l(ya(str), null, "isSend=? AND" + Ba(str) + "AND status!=? AND type=? order by msgId DESC limit " + i17, new String[]{"0", "6", "" + i16}, null, null, null);
    }

    public long Ca(String str) {
        h7 h7Var = this.f183569e;
        long jU = ((o3) h7Var).u(str);
        boolean z16 = jU < 0;
        if (z16 && !nt0.b2.J(str) && !nt0.b2.M(str)) {
            d3 d3Var = new d3(str);
            d3Var.setType(2);
            ((o3) h7Var).h0(d3Var);
            jU = ((o3) h7Var).u(str);
        }
        if (!vs4.c.f385908d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "getTalkerIdByTalkerName:%s id:%s needinsert:%s [%s]", str, Long.valueOf(jU), Boolean.valueOf(z16), "");
        }
        return jU;
    }

    public i8 D2(String str, long j16) {
        i8 i8Var = new i8();
        Cursor cursorK = this.f183579r.k(ya(str), null, Ba(str) + " AND msgSeq=?", new String[]{"" + j16}, null, null, null, 2);
        if (cursorK.moveToFirst()) {
            i8Var.convertFrom(cursorK);
        }
        cursorK.close();
        return i8Var;
    }

    public void Db(long j16, i8 i8Var) {
        String strV0 = i8Var.V0();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strV0 == null) {
            strV0 = "";
        }
        nh5.a.g("no talker set when update by svrid", strV0.length() > 0);
        if (i8Var.Z2() && d3.Z3(T9(i8Var.G))) {
            i8Var.G1("notifymessage");
        }
        if (i8Var.getType() == 1075839025 || i8Var.getType() == 1081081905) {
            i8Var.G1("notifymessage");
        }
        if (j16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "invalid svr id %d", Long.valueOf(j16));
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f183570f).iterator();
        while (it.hasNext()) {
            ((f) it.next()).c(i8Var);
        }
        if (this.f183579r.e(ya(i8Var.V0()), i8Var.convertTo(), "msgSvrId=?", new String[]{"" + j16}) == 0) {
            ql3.f.INSTANCE.idkeyStat(111L, 243L, 1L, false);
        } else {
            doNotify();
            e0(new s53.d0(i8Var.V0(), "update", i8Var, 0));
        }
    }

    public long F3(String str, long j16, int i16) {
        if (i16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "error target inc count", null);
            return j16;
        }
        Cursor cursorA = this.f183579r.a("SELECT createTime FROM " + ya(str) + " WHERE" + Ba(str) + "AND createTime > " + j16 + " ORDER BY createTime ASC  LIMIT " + i16, null, 0);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "get down inc msg create time error, cursor is null", null);
            return j16;
        }
        if (cursorA.moveToLast()) {
            long j17 = cursorA.getLong(0);
            cursorA.close();
            return j17;
        }
        cursorA.close();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "get result fail", null);
        return j16;
    }

    public int F4(String str) {
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "getImgVideoMsgCount talker is null!", null);
            return 0;
        }
        StringBuilder sb6 = new StringBuilder("SELECT COUNT(*) FROM ");
        sb6.append(ya(str));
        sb6.append(" WHERE ");
        sb6.append(e1(str));
        sb6.append("talker= '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("' AND type IN (3,39,13,43,62,44,268435505,486539313)");
        Cursor cursorA = this.f183579r.a(sb6.toString(), null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public long F9(String str, long j16) {
        Cursor cursorL = this.f183579r.l(str, new String[]{"msgId"}, "msgSvrId=" + j16, null, null, null, null);
        cursorL.moveToFirst();
        long j17 = cursorL.getLong(0);
        cursorL.close();
        return j17;
    }

    public long Fa(String str, long j16, int i16) {
        if (i16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "error target inc count", null);
            return j16;
        }
        Cursor cursorA = this.f183579r.a("SELECT createTime FROM " + ya(str) + " WHERE" + e1(str) + Ba(str) + "AND createTime < " + j16 + " ORDER BY createTime DESC  LIMIT " + i16, null, 0);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "get inc msg create time error, cursor is null", null);
            return j16;
        }
        if (cursorA.moveToLast()) {
            long j17 = cursorA.getLong(0);
            cursorA.close();
            return j17;
        }
        cursorA.close();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "get result fail", null);
        return j16;
    }

    public void G0(String str) {
        t0(str, "", null);
        if (!this.f183579r.i(str, "delete from " + str)) {
            ql3.f.INSTANCE.idkeyStat(111L, 247L, 1L, false);
            return;
        }
        doNotify("delete_all " + str);
    }

    public List G1(String str, long j16, int i16) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f183579r.a("Select * From " + ya(str) + " Where " + Ba(str) + " AND createTime > ? and not ( type = 10000 and isSend != 2 )  Order By createTime Desc Limit " + i16 + ";", new String[]{"" + j16}, 2);
        while (cursorA.moveToNext()) {
            i8 i8Var = new i8();
            i8Var.convertFrom(cursorA);
            arrayList.add(i8Var);
        }
        cursorA.close();
        return arrayList;
    }

    public Cursor G4(String str, int i16, long j16) {
        String str2;
        StringBuilder sb6 = new StringBuilder("SELECT * FROM ( SELECT * FROM ");
        sb6.append(ya(str));
        sb6.append(" WHERE");
        sb6.append(Ba(str));
        if (j16 > 0) {
            str2 = " AND createTime > " + j16;
        } else {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(" ORDER BY createTime DESC LIMIT ");
        sb6.append(i16);
        sb6.append(") ORDER BY createTime ASC");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "getInitCursor1 talk:%s limitCount:%d", str, Integer.valueOf(i16));
        return this.f183579r.a(string, null, 0);
    }

    public List G6(String str, int i16) {
        ArrayList arrayList = new ArrayList();
        nh5.a.g(null, this.f183571g != null);
        Cursor cursorA = this.f183579r.a("SELECT * FROM " + ya(str) + " WHERE" + Ba(str) + "AND status = 3 AND type <> 10000 ORDER BY createTime DESC LIMIT " + i16, null, 2);
        while (cursorA.moveToNext()) {
            i8 i8Var = new i8();
            i8Var.convertFrom(cursorA);
            arrayList.add(i8Var);
        }
        cursorA.close();
        return arrayList;
    }

    public i8 H2(String str, long j16) {
        i8 i8Var = new i8();
        Cursor cursorK = this.f183579r.k(ya(str), null, "msgSvrId=?", new String[]{"" + j16}, null, null, null, 2);
        if (cursorK.moveToFirst()) {
            i8Var.convertFrom(cursorK);
        }
        cursorK.close();
        return i8Var;
    }

    public void Hb() {
        int i16 = 0;
        while (true) {
            List list = this.f183571g;
            if (i16 >= ((LinkedList) list).size()) {
                return;
            }
            Jb((s53.c0) ((LinkedList) list).get(i16));
            i16++;
        }
    }

    public long I3(String str) {
        Cursor cursorA = this.f183579r.a("select createTime from message where" + Ba(str) + "order by createTime LIMIT 1 OFFSET 0", null, 2);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "get first message create time failed: " + str, null);
            return -1L;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return -1L;
        }
        long j16 = cursorA.getLong(0);
        cursorA.close();
        return j16;
    }

    public h8 Ia(String str) {
        rj.j jVar = this.f183574m;
        h8 h8Var = (h8) ((on0.f) jVar).get(Integer.valueOf(str.hashCode()));
        if (h8Var != null) {
            return h8Var;
        }
        h8 h8VarF = h8.f(str);
        ((on0.f) jVar).j(Integer.valueOf(str.hashCode()), h8VarF);
        return h8VarF;
    }

    public List J1(String str, long j16, int i16) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f183579r.a("Select * From " + ya(str) + " Where " + Ba(str) + " AND createTime < ? and not ( type = 10000 and isSend != 2 )  Order By createTime Desc Limit " + i16, new String[]{"" + j16}, 2);
        while (cursorA.moveToNext()) {
            i8 i8Var = new i8();
            i8Var.convertFrom(cursorA);
            arrayList.add(i8Var);
        }
        cursorA.close();
        return arrayList;
    }

    public Cursor J2(String str) {
        return this.f183579r.l(ya(str), new String[]{"createTime", "msgId"}, e1(str) + Ba(str), null, "createTime", null, "createTime ASC");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Jb(s53.c0 r25) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.k8.Jb(s53.c0):void");
    }

    public Cursor K1(String str, String[] strArr, int[] iArr, long j16, long j17) {
        StringBuilder sb6 = new StringBuilder("(");
        for (int i16 : iArr) {
            sb6.append(i16);
            sb6.append(",");
        }
        sb6.deleteCharAt(sb6.length() - 1);
        sb6.append(") ");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "getAllMessageBetweenCreateTimeIgnoreTalker, sql = type in " + ((Object) sb6) + " AND createTime>" + j16 + " AND createTime<" + j17, null);
        return this.f183579r.l(str, strArr, "type in " + ((Object) sb6) + " AND createTime>" + j16 + " AND createTime<" + j17, null, null, null, null);
    }

    public long Ka(i8 i8Var) {
        long jMa = Ma(i8Var, false);
        if (jMa < 0) {
            CmdProcFailedStruct cmdProcFailedStruct = new CmdProcFailedStruct();
            cmdProcFailedStruct.f52972e = i8Var.P0();
            cmdProcFailedStruct.f52971d = i8Var.getType();
            cmdProcFailedStruct.f52974g = 1000 - this.f183581t;
            cmdProcFailedStruct.f52973f = cmdProcFailedStruct.b(AppMeasurement.CRASH_ORIGIN, "MsgInfo processAddMsg insert db error", true);
            cmdProcFailedStruct.k();
        }
        return jMa;
    }

    public int M1() {
        Cursor cursorA = this.f183579r.a("SELECT COUNT(msgId) FROM message", null, 2);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "get count error, cursor is null", null);
            return 0;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return 0;
        }
        int i16 = cursorA.getInt(0);
        cursorA.close();
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long Ma(com.tencent.mm.storage.i8 r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.k8.Ma(com.tencent.mm.storage.i8, boolean):long");
    }

    public int Mb(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 4);
        int iE = this.f183579r.e(ya(str), contentValues, Ba(str) + "AND isSend=? AND status!=? ", new String[]{"0", "4"});
        if (iE != 0) {
            doNotify();
            e0(new s53.d0(str, "update", null, 0));
        }
        return iE;
    }

    public long N2(String str) {
        Cursor cursorA = this.f183579r.a("SELECT COUNT(*) FROM " + ya(str) + " WHERE " + Ba(str) + " AND type NOT IN (10000,10002,570425393,64,855638065,889192497,922746929,268445456,1077936177,603979825)", null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public long Na(i8 i8Var) {
        if (i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.V0())) {
            Object[] objArr = new Object[2];
            objArr[0] = i8Var;
            objArr[1] = i8Var == null ? "-1" : i8Var.V0();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "Error insert message msg:%s talker:%s", objArr);
            return -1L;
        }
        if (this.f183572h == null) {
            this.f183572h = ga(StateEvent.Name.MESSAGE);
        }
        this.f183572h.b(i8Var);
        rj.j jVar = this.f183578q;
        Integer num = (Integer) ((on0.f) jVar).get(i8Var.V0());
        if (num == null) {
            int iCa = (int) Ca(i8Var.V0());
            ((on0.f) jVar).j(i8Var.V0(), Integer.valueOf(iCa));
            i8Var.H1(iCa);
        } else {
            i8Var.H1(num.intValue());
        }
        long jY = this.f183579r.y(this.f183572h.f351943d, "msgId", i8Var.convertTo(), false);
        if (jY < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "insertForBackupRecover error, id = " + i8Var.getMsgId() + ", result = " + jY, null);
        }
        return i8Var.getMsgId();
    }

    public int O0(String str, long j16) {
        i8 i8VarH2 = H2(str, j16);
        this.f183580s.a((int) (com.tencent.mm.sdk.platformtools.x8.i1() / 86400), i8VarH2.P0(), i8VarH2.getCreateTime() / 1000, true);
        int iDelete = this.f183579r.delete(ya(str), "msgSvrId=?", new String[]{"" + j16});
        if (iDelete != 0) {
            doNotify();
            e0(new s53.d0(str, "delete", null, 0, 1));
        } else {
            ql3.f.INSTANCE.idkeyStat(111L, 246L, 1L, false);
        }
        return iDelete;
    }

    public b8 P3(String str) {
        b8 b8VarI;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        rj.j jVar = this.f183575n;
        if (zK0 || jVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "input text null ???? %B", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(str)));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "[arthurdan.FriendContentCrash] Fatal error!!! cachesForFriend is null!", null);
            b8VarI = null;
        } else {
            b8VarI = (b8) ((on0.f) jVar).get(Integer.valueOf(str.hashCode()));
        }
        if (b8VarI == null) {
            b8VarI = b8.i(str);
            if (jVar != null) {
                if (str == null) {
                    str = "";
                }
                ((on0.f) jVar).j(Integer.valueOf(str.hashCode()), b8VarI);
            }
        }
        return b8VarI;
    }

    public long Pa(i8 i8Var) {
        if (i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.V0())) {
            Object[] objArr = new Object[2];
            objArr[0] = i8Var;
            objArr[1] = i8Var == null ? "-1" : i8Var.V0();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "Error insert message msg:%s talker:%s", objArr);
            return -1L;
        }
        rj.j jVar = this.f183578q;
        Integer num = (Integer) ((on0.f) jVar).get(i8Var.V0());
        if (num == null) {
            int iCa = (int) Ca(i8Var.V0());
            ((on0.f) jVar).j(i8Var.V0(), Integer.valueOf(iCa));
            i8Var.H1(iCa);
        } else {
            i8Var.H1(num.intValue());
        }
        long jY = this.f183579r.y(this.f183572h.f351943d, "msgId", i8Var.convertTo(), false);
        if (jY < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "insertForBackupRecover error, id = " + i8Var.getMsgId() + ", result = " + jY, null);
        }
        return i8Var.getMsgId();
    }

    public Cursor Q4(String str, String str2, int i16) {
        return this.f183579r.a(" SELECT * FROM " + ya(str) + " WHERE" + e1(str) + Ba(str) + "AND content LIKE '" + str2 + "%' ORDER BY createTime DESC LIMIT " + i16, null, 0);
    }

    public int R0(String str) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "deleteByTalker :%s  stack:%s", str, com.tencent.mm.sdk.platformtools.c4.b(true));
        t0(ya(str), Ba(str), null);
        int iDelete = this.f183579r.delete(ya(str), Ba(str), null);
        if (iDelete != 0) {
            doNotify("delete_talker " + str);
            s53.d0 d0Var = new s53.d0(str, "delete", null, 0, iDelete);
            d0Var.f351950g = -1L;
            e0(d0Var);
        }
        return iDelete;
    }

    public String R9(long j16) {
        Cursor cursorK = this.f183579r.k(sa(j16), new String[]{"msgId", "lvbuffer"}, "msgId=?", new String[]{"" + j16}, null, null, null, 2);
        i8 i8Var = new i8();
        if (cursorK.moveToFirst()) {
            i8Var.convertFrom(cursorK);
        }
        cursorK.close();
        if (i8Var.getMsgId() != j16) {
            return null;
        }
        return i8Var.G;
    }

    public boolean Ra(long j16) {
        a4 a4Var = this.f183580s;
        if (a4Var.b()) {
            a4Var.c();
        }
        z3 z3Var = a4Var.f183228a;
        return z3Var.f184819h.contains(Long.valueOf(j16)) || z3Var.f184820i.contains(Long.valueOf(j16)) || z3Var.f184821m.contains(Long.valueOf(j16));
    }

    public int S0(String str, long j16) {
        String str2 = Ba(str) + " and createTime <= " + j16;
        t0(ya(str), str2, null);
        int iDelete = this.f183579r.delete(ya(str), str2, null);
        if (iDelete != 0) {
            doNotify("delete_talker " + str);
            s53.d0 d0Var = new s53.d0(str, "delete", null, 0, iDelete);
            d0Var.f351950g = -1L;
            e0(d0Var);
        }
        return iDelete;
    }

    public e8 S7(String str) {
        rj.j jVar = this.f183576o;
        e8 e8Var = (e8) ((on0.f) jVar).get(Integer.valueOf(str.hashCode()));
        if (e8Var != null) {
            return e8Var;
        }
        e8 e8VarD = e8.d(str);
        ((on0.f) jVar).j(Integer.valueOf(str.hashCode()), e8VarD);
        return e8VarD;
    }

    public void Sa(String str) {
        Boolean boolValueOf = Boolean.valueOf(this.f183584w);
        Integer numValueOf = Integer.valueOf(super.lockCount());
        ht4.t0 t0Var = this.f183582u;
        Integer numValueOf2 = Integer.valueOf(t0Var.f264839a);
        Integer numValueOf3 = Integer.valueOf(((HashMap) this.f183583v).size());
        String str2 = this.f183585x;
        long j16 = this.f183586y;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "lockForSync tag:%s islock:%b lockCnt[%d,%d] notifyCnt:%d last:[%s,%d]", str, boolValueOf, numValueOf, numValueOf2, numValueOf3, str2, Long.valueOf(System.currentTimeMillis() - j16));
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            nh5.a.g("lockForSync, do not call me by null tag.", false);
        }
        if (this.f183584w) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "lockForSync, has been locked by :%s  time:%d", this.f183585x, Long.valueOf(System.currentTimeMillis() - this.f183586y));
        } else {
            this.f183585x = str;
            this.f183586y = System.currentTimeMillis();
            this.f183584w = true;
            super.lock();
            t0Var.f264839a++;
        }
    }

    public final String T9(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        try {
            Map mapC = com.tencent.mm.sdk.platformtools.da.c(str, "msgsource", null);
            if (mapC != null && !mapC.isEmpty()) {
                return (String) mapC.get(".msgsource.bizmsg.msgcluster");
            }
            return null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "Exception in getMsgcluster, %s", e16.getMessage());
            return null;
        }
    }

    public void Ta(String str, long j16) {
        s53.c0 c0VarMa = ma(str);
        long j17 = c0VarMa.f351940a;
        Random random = new Random();
        xu4.a0 a0Var = this.f183579r;
        a0Var.i(StateEvent.Name.MESSAGE, "BEGIN;");
        i8 i8Var = new i8(str);
        int i16 = 0;
        while (i16 < j16) {
            int i17 = i16;
            i8Var.h1(System.currentTimeMillis());
            i8Var.setType(1);
            i8Var.g1("\u7eb5\u89c2\u76ee\u524d\u56fd\u5185\u624b\u6e38\u5e02\u573a\uff0c\u5927\u91cf\u540c\u8d28\u7c7b\u624b\u6e38\u5145\u65a5\u73a9\u5bb6\u7684\u89c6\u91ce\uff0c\u800c\u5728\u4e3b\u673a\u548cPC\u5e73\u53f0\u4e0a\u7ecf\u4e45\u4e0d\u8870\u7684\u4f53\u80b2\u7c7b\u6e38\u620f\uff0c\u5374\u9c9c\u6709\u4f73\u4f5c\u3002\u5728\u83b7\u5f97\u4e86NBA\u5b98\u65b9\u8ba4\u53ef\u4ee5\u540e\u3002" + new Random().nextInt());
            i8Var.setMsgId(j17);
            i8Var.C1(random.nextInt(4));
            i8Var.p1(random.nextInt(1));
            j17++;
            c0VarMa.f351940a++;
            i8Var.v1(System.currentTimeMillis() + new Random().nextInt());
            a0Var.i(StateEvent.Name.MESSAGE, "INSERT INTO " + ya(i8Var.V0()) + " (msgid,msgSvrid,type,status,createTime,talker,content,talkerid)  VALUES(" + i8Var.getMsgId() + "," + i8Var.P0() + "," + i8Var.getType() + "," + i8Var.S0() + "," + i8Var.getCreateTime() + ",'" + i8Var.V0() + "','" + i8Var.j() + "'," + Ca(str) + ");");
            if (i17 % 10000 == 0) {
                a0Var.i(StateEvent.Name.MESSAGE, "COMMIT;");
                a0Var.i(StateEvent.Name.MESSAGE, "BEGIN;");
            }
            i16 = i17 + 1;
        }
        a0Var.i(StateEvent.Name.MESSAGE, "COMMIT;");
        q3 q3Var = (q3) this.f183568d;
        q3Var.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("msgCount", (Integer) 0);
        q3Var.f183699d.e("rconversation", contentValues, "username=?", new String[]{str});
        i8Var.setMsgId(j17 + 1);
        Ka(i8Var);
    }

    public int V8(String str) {
        int i16;
        if (StateEvent.Name.MESSAGE.equals(ya(str))) {
            q3 q3Var = (q3) this.f183568d;
            q3Var.getClass();
            if (str != null && str.length() > 0) {
                Cursor cursorA = q3Var.f183699d.a("select msgCount from rconversation where username=" + xu4.a0.q(str), null, 2);
                i = cursorA.moveToFirst() ? cursorA.getInt(0) : -1;
                cursorA.close();
            }
            if (i > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "getMsgCount conversationStorage.getMsgCountByUsername count:%d", Integer.valueOf(i));
                return i;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "getMsgCount contactMsgCount is 0 ,go normal %s", str);
        } else {
            boolean zEquals = "appbrandmessage".equals(ya(str));
            xu4.a0 a0Var = this.f183579r;
            if (zEquals || "appbrandnotifymessage".equals(ya(str))) {
                Cursor cursorA2 = a0Var.a("SELECT COUNT(*) FROM " + ya(str) + " WHERE" + Ba(str), null, 0);
                i16 = cursorA2.moveToLast() ? cursorA2.getInt(0) : 0;
                cursorA2.close();
                return i16;
            }
            if ("bottlemessage".equals(ya(str))) {
                Cursor cursorA3 = a0Var.a("SELECT COUNT(*) FROM " + ya(str) + " WHERE" + Ba(str), null, 2);
                i16 = cursorA3.moveToFirst() ? cursorA3.getInt(0) : 0;
                cursorA3.close();
                return i16;
            }
        }
        return d9(str);
    }

    public int W2(String str, long j16, long j17) {
        if (j17 < j16) {
            j16 = j17;
            j17 = j16;
        }
        Cursor cursorA = this.f183579r.a("SELECT COUNT(msgId) FROM " + ya(str) + " WHERE" + e1(str) + Ba(str) + "AND createTime >= " + j16 + " AND createTime <= " + j17, null, 2);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "get count error, cursor is null", null);
            return 0;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return 0;
        }
        int i16 = cursorA.getInt(0);
        cursorA.close();
        return i16;
    }

    public int W9(i8 i8Var) {
        if (i8Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(i8Var.V0())) {
            Cursor cursorA = this.f183579r.a("SELECT count(msgId) FROM " + ya(i8Var.V0()) + " WHERE" + Ba(i8Var.V0()) + "AND isSend = 0 AND msgId >= " + i8Var.getMsgId() + " ORDER BY createTime DESC", null, 2);
            i = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
            cursorA.close();
        }
        return i;
    }

    public Cursor X1(long j16, long j17, int[] iArr, CancellationSignal cancellationSignal) {
        long jMax = Math.max(((b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma()).e0(""), j16);
        StringBuilder sb6 = new StringBuilder();
        for (int i16 : iArr) {
            sb6.append(", count(CASE type WHEN ");
            sb6.append(i16);
            sb6.append(" THEN 1 ELSE NULL END)");
        }
        xu4.a0 a0Var = this.f183579r;
        if (jMax > 0 || j17 != Database.DictDefaultMatchValue) {
            return a0Var.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT talker, count(msgId), max(createTime)" + ((Object) sb6) + " FROM message INDEXED BY messageCreateTaklerTimeIndex LEFT JOIN DeletedConversationInfo ON message.talker = DeletedConversationInfo.userName WHERE message.createTime > ifnull(DeletedConversationInfo.reserved2, 0) AND message.createTime > ? AND message.createTime < ? GROUP BY talker", new Object[]{Long.valueOf(jMax), Long.valueOf(j17)}, StateEvent.Name.MESSAGE, cancellationSignal);
        }
        return a0Var.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT talker, count(msgId), max(createTime)" + ((Object) sb6) + " FROM message LEFT JOIN DeletedConversationInfo ON message.talker = DeletedConversationInfo.userName WHERE message.createTime > ifnull(DeletedConversationInfo.reserved2, 0) GROUP BY talker", null, StateEvent.Name.MESSAGE, cancellationSignal);
    }

    public Cursor X3(String str, long j16) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getImgMessage fail, argument is invalid", null);
            return null;
        }
        return this.f183579r.a("select * from " + ya(str) + " where" + Ba(str) + " AND type IN (3,39,13) AND createTime > " + j16 + " order by createTime DESC", null, 2);
    }

    public int X8(String str, int i16) {
        Cursor cursorA = this.f183579r.a("SELECT COUNT(*) FROM " + ya(str) + " WHERE" + Ba(str) + "AND type = " + i16, null, 2);
        int i17 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i17;
    }

    public f8 Y7(String str) {
        rj.j jVar = this.f183573i;
        f8 f8Var = (f8) ((on0.f) jVar).get(Integer.valueOf(str.hashCode()));
        if (f8Var == null) {
            f8Var = new f8();
            Map mapC = com.tencent.mm.sdk.platformtools.da.c(str, "msg", null);
            if (mapC != null) {
                try {
                    f8Var.f183391a = (String) mapC.get(".msg.pushmail.content.subject");
                    f8Var.f183392b = (String) mapC.get(".msg.pushmail.content.digest");
                    f8Var.f183393c = (String) mapC.get(".msg.pushmail.content.sender");
                    f8Var.f183394d = (String) mapC.get(".msg.pushmail.waplink");
                    String str2 = (String) mapC.get(".msg.pushmail.content.attach");
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    f8Var.f183395e = str2.equalsIgnoreCase("true");
                    f8Var.f183396f = (String) mapC.get(".msg.pushmail.mailid");
                } catch (Exception e16) {
                    boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfo", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                }
            }
            ((on0.f) jVar).j(Integer.valueOf(str.hashCode()), f8Var);
        }
        return f8Var;
    }

    public int Y8(String str) {
        Cursor cursorA = this.f183579r.a(" SELECT COUNT(*) FROM " + ya(str) + " WHERE" + e1(str) + Ba(str) + "AND isSend=1", null, 2);
        int i16 = 0;
        try {
            try {
                if (cursorA.moveToFirst()) {
                    i16 = cursorA.getInt(0);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgInfoStorage", e16, "", new Object[0]);
            }
            return i16;
        } finally {
            cursorA.close();
        }
    }

    public i8 a7(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        i8 i8Var = new i8();
        Cursor cursorA = this.f183579r.a("select * from " + ya(str) + " where" + Ba(str) + "and isSend = 0  order by createTime DESC limit 1", null, 2);
        if (cursorA.moveToFirst()) {
            i8Var.convertFrom(cursorA);
        }
        cursorA.close();
        return i8Var;
    }

    public Cursor aa(String str) {
        return this.f183579r.a("SELECT content FROM " + ya(str) + " WHERE" + Ba(str) + "AND type in (436207665,419430449,-2130706383)", null, 0);
    }

    public i8 b6(String str) {
        return u6(str, Database.DictDefaultMatchValue);
    }

    public ArrayList c2() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorK = this.f183579r.k(StateEvent.Name.MESSAGE, null, "createTime>=? AND status=? AND isSend=?", new String[]{String.valueOf(System.currentTimeMillis() - 172800000), String.valueOf(5), String.valueOf(1)}, null, null, "createTime ASC", 2);
        while (cursorK.moveToNext()) {
            i8 i8Var = new i8();
            i8Var.convertFrom(cursorK);
            if (((!((i8Var.F & 32) > 0)) & true) && !d3.w4(i8Var.V0()) && !d3.j4(i8Var.V0()) && !d3.E3(i8Var.V0())) {
                arrayList.add(i8Var);
            }
        }
        cursorK.close();
        return arrayList;
    }

    public List c7(String str, int i16) {
        ArrayList arrayList = new ArrayList();
        nh5.a.g(null, this.f183571g != null);
        Cursor cursorA = this.f183579r.a("SELECT * FROM " + ya(str) + " WHERE" + Ba(str) + "AND isSend = 0 ORDER BY createTime DESC LIMIT " + i16, null, 2);
        while (cursorA.moveToNext()) {
            i8 i8Var = new i8();
            i8Var.convertFrom(cursorA);
            if (i8Var.a3() || i8Var.J2() || i8Var.T2()) {
                arrayList.add(i8Var);
            }
        }
        cursorA.close();
        return arrayList;
    }

    public void cb(s53.z zVar) {
        this.f183582u.j(zVar);
    }

    public String d1(String str, long j16) {
        i8 i8VarCh = sn0.g0.ch(str, j16);
        if (i8VarCh == null || i8VarCh.getMsgId() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getCountEarlyThan fail, msg does not exist", null);
            return null;
        }
        String strYa = ya(str);
        Cursor cursorA = this.f183579r.a("EXPLAIN QUERY PLAN SELECT COUNT(*) FROM " + strYa + " " + y4(strYa) + " WHERE" + e1(str) + Ba(str) + "AND type IN (3,39,13,43,62,44,268435505,486539313) AND createTime < " + i8VarCh.getCreateTime(), null, 0);
        String str2 = "";
        if (cursorA.moveToFirst()) {
            for (int i16 = 0; i16 < cursorA.getColumnCount(); i16++) {
                str2 = str2 + cursorA.getString(i16) + " ";
            }
        }
        cursorA.close();
        return str2;
    }

    public i8 d6(String str, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getLastMsg failed : talker:%s", str);
            return null;
        }
        i8 i8Var = new i8();
        Cursor cursorA = this.f183579r.a("select * from " + ya(str) + " where" + Ba(str) + str2 + " order by createTime DESC limit 1", null, 2);
        if (cursorA.moveToFirst()) {
            i8Var.convertFrom(cursorA);
        }
        cursorA.close();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "getLastMsg talker:%s msgid:%d", str, Long.valueOf(i8Var.getMsgId()));
        return i8Var;
    }

    public int d9(String str) {
        Cursor cursorA = this.f183579r.a("SELECT COUNT(*) FROM " + ya(str) + " WHERE" + e1(str) + Ba(str), null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public long da(i8 i8Var) {
        if (this.f183572h == null) {
            this.f183572h = ga(StateEvent.Name.MESSAGE);
        }
        this.f183572h.b(i8Var);
        return i8Var.getMsgId();
    }

    public void e0(s53.d0 d0Var) {
        ht4.t0 t0Var = this.f183582u;
        if (t0Var.d(d0Var)) {
            t0Var.c();
        }
    }

    public final String e1(String str) {
        long jE0 = ((b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma()).e0(str);
        if (jE0 <= 0) {
            return "";
        }
        return " createTime > " + jE0 + " AND ";
    }

    public Cursor e4(String str, long j16, int i16) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getImgMessage fail, argument is invalid", null);
            return null;
        }
        return this.f183579r.a("select * from " + ya(str) + " where" + Ba(str) + " AND type IN (3,39,13) AND createTime < " + j16 + " order by createTime DESC limit " + i16, null, 2);
    }

    public List e6(String str, int i16) {
        ArrayList arrayList = new ArrayList();
        nh5.a.g(null, this.f183571g != null);
        Cursor cursorA = this.f183579r.a("SELECT * FROM " + ya(str) + " WHERE" + Ba(str) + " ORDER BY createTime DESC LIMIT " + i16, null, 2);
        while (cursorA.moveToNext()) {
            i8 i8Var = new i8();
            i8Var.convertFrom(cursorA);
            arrayList.add(i8Var);
        }
        cursorA.close();
        return arrayList;
    }

    public List e7(int i16) {
        LinkedList linkedList = new LinkedList();
        int i17 = 0;
        while (true) {
            List list = this.f183571g;
            if (i17 >= ((LinkedList) list).size()) {
                return j7(i16, linkedList);
            }
            String str = ((s53.c0) ((LinkedList) list).get(i17)).f351943d;
            if (!str.startsWith("findermessage") && !str.equalsIgnoreCase("gamelifemessage")) {
                linkedList.add((s53.c0) ((LinkedList) list).get(i17));
            }
            i17++;
        }
    }

    public Cursor e9(String str, long j16, long j17, int i16) {
        try {
            String str2 = "SELECT * FROM " + str + " LEFT JOIN DeletedConversationInfo ON " + str + ".talker = DeletedConversationInfo.userName WHERE msgId > ? AND createTime > ? AND (DeletedConversationInfo.reserved2 IS NULL OR createTime > DeletedConversationInfo.reserved2) ORDER BY msgId ASC";
            if (i16 >= 0) {
                str2 = str2 + " LIMIT ?";
            }
            return this.f183579r.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, str2, i16 >= 0 ? new Object[]{Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i16)} : new Object[]{Long.valueOf(j16), Long.valueOf(j17)}, str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgInfoStorage", e16, "Cannot get message cursor.", new Object[0]);
            return null;
        }
    }

    public Cursor fa(String str, long j16, long j17, boolean z16, int i16) {
        if (j17 < j16) {
            j16 = j17;
            j17 = j16;
        }
        return this.f183579r.a("SELECT * FROM " + ya(str) + " WHERE" + Ba(str) + "AND createTime >= " + j16 + " AND createTime <= " + j17 + " AND isSend=" + (z16 ? 1 : 0) + " LIMIT " + i16, null, 0);
    }

    public Cursor g1(String str, int i16, int i17) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getImgMessage fail, argument is invalid", null);
            return null;
        }
        return this.f183579r.a("select * from " + ya(str) + " where" + e1(str) + Ba(str) + " AND type & 65535 = 49  order by createTime DESC limit " + i17 + " OFFSET " + i16, null, 0);
    }

    public s53.c0 ga(String str) {
        nh5.a.g("tableName == null", str != null && str.length() > 0);
        int i16 = 0;
        while (true) {
            List list = this.f183571g;
            if (i16 >= ((LinkedList) list).size()) {
                nh5.a.g("no table match", false);
                return null;
            }
            if (str.equals(((s53.c0) ((LinkedList) list).get(i16)).f351943d)) {
                return (s53.c0) ((LinkedList) list).get(i16);
            }
            i16++;
        }
    }

    public Cursor h8(String str, int i16, long j16, long j17) {
        String str2;
        StringBuilder sb6 = new StringBuilder("SELECT * FROM ( SELECT * FROM ");
        sb6.append(ya(str));
        sb6.append(" WHERE");
        sb6.append(Ba(str));
        String str3 = "";
        if (j16 > 0) {
            str2 = " AND createTime > " + j16;
        } else {
            str2 = "";
        }
        sb6.append(str2);
        if (j17 > 0) {
            str3 = " AND createTime <= " + j17;
        }
        sb6.append(str3);
        sb6.append(" ORDER BY createTime DESC LIMIT ");
        sb6.append(i16);
        sb6.append(") ORDER BY createTime ASC");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "getMsgBeforeTimeCursor talk:%s limitCount:%d", str, Integer.valueOf(i16));
        return this.f183579r.a(string, null, 0);
    }

    public void hb(i8 i8Var) {
        if (i8Var == null || i8Var.S0() == 4) {
            return;
        }
        i8Var.C1(4);
        String strSa = sa(i8Var.getMsgId());
        if (strSa == null || strSa.length() <= 0) {
            return;
        }
        if (this.f183579r.e(strSa, i8Var.convertTo(), "msgId=?", new String[]{"" + i8Var.getMsgId()}) != 0) {
            doNotify();
            e0(new s53.d0(i8Var.V0(), "update", i8Var, -1));
        }
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0075: MOVE (r3 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:67:0x0075 */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List i2(java.lang.String r16, long r17, long r19) throws java.lang.Throwable {
        /*
            r15 = this;
            java.lang.String r0 = " AND createTime>? AND createTime<=? "
            r1 = 0
            r2 = 1
            r3 = 0
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            r4.<init>()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            r5 = r15
            xu4.a0 r6 = r5.f183579r     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            java.lang.String r7 = r15.ya(r16)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r8 = 0
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r9.<init>()     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            java.lang.String r10 = r15.Ba(r16)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r9.append(r10)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r9.append(r0)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r0 = 2
            java.lang.String[] r10 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            java.lang.String r0 = java.lang.String.valueOf(r17)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r10[r1] = r0     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            java.lang.String r0 = java.lang.String.valueOf(r19)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r10[r2] = r0     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r11 = 0
            r12 = 0
            java.lang.String r13 = "createTime DESC"
            r14 = 2
            android.database.Cursor r6 = r6.k(r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
        L3d:
            boolean r0 = r6.moveToNext()     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L74
            if (r0 == 0) goto L4f
            com.tencent.mm.storage.i8 r0 = new com.tencent.mm.storage.i8     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L74
            r0.<init>()     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L74
            r0.convertFrom(r6)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L74
            r4.add(r0)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L74
            goto L3d
        L4f:
            r6.close()
            return r4
        L53:
            r0 = move-exception
            goto L5f
        L55:
            r0 = move-exception
            goto L76
        L57:
            r0 = move-exception
            goto L5e
        L59:
            r0 = move-exception
            r5 = r15
            goto L76
        L5c:
            r0 = move-exception
            r5 = r15
        L5e:
            r6 = r3
        L5f:
            java.lang.String r4 = "MicroMsg.MsgInfoStorage"
            java.lang.String r7 = "getAppMsgList error: %s"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L74
            java.lang.String r8 = r0.getMessage()     // Catch: java.lang.Throwable -> L74
            r2[r1] = r8     // Catch: java.lang.Throwable -> L74
            com.tencent.mm.sdk.platformtools.m2.n(r4, r0, r7, r2)     // Catch: java.lang.Throwable -> L74
            if (r6 == 0) goto L73
            r6.close()
        L73:
            return r3
        L74:
            r0 = move-exception
            r3 = r6
        L76:
            if (r3 == 0) goto L7b
            r3.close()
        L7b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.k8.i2(java.lang.String, long, long):java.util.List");
    }

    public long i3(String str, long j16) {
        Cursor cursorA = this.f183579r.a("select createTime from " + ya(str) + " where msgId = " + j16, null, 2);
        long j17 = cursorA.moveToFirst() ? cursorA.getLong(0) : 0L;
        cursorA.close();
        return j17;
    }

    public final List j7(int i16, List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i17 = 0; i17 < list.size(); i17++) {
            Cursor cursorK = this.f183579r.k(((s53.c0) list.get(i17)).f351943d, null, "status=1 and isSend=1 and type IN (1,11,21,31,36,42,66,67,48,55,57)", null, null, null, "createTime", 100);
            while (cursorK.moveToNext()) {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorK);
                if (nt0.g9.p() - i8Var.getCreateTime() > 86400000) {
                    arrayList2.add(i8Var);
                } else {
                    arrayList.add(i8Var);
                }
            }
            cursorK.close();
        }
        List listSubList = arrayList.size() > i16 ? arrayList.subList(0, i16) : arrayList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "getLastSendingMsgList limit:%s listMsg:%s lstTimeoutMsg:%s limitListMsg:%s", Integer.valueOf(i16), Integer.valueOf(arrayList.size()), Integer.valueOf(arrayList2.size()), Integer.valueOf(listSubList.size()));
        if (arrayList2.size() > 0) {
            xu4.a0 a0Var = this.f183579r;
            long jN = a0Var.n();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                i8 i8Var2 = (i8) it.next();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "Set msg timtout : id:%d time:%d time:%s talker:%s content:%s", Long.valueOf(i8Var2.getMsgId()), Long.valueOf(i8Var2.getCreateTime()), Integer.valueOf(i8Var2.getType()), i8Var2.V0(), com.tencent.mm.sdk.platformtools.x8.G1(i8Var2.j()));
                i8Var2.C1(5);
                vb(i8Var2.getMsgId(), i8Var2, true);
            }
            a0Var.h(jN);
        }
        return listSubList;
    }

    public Cursor k3(String str, long j16, long j17) {
        if (j17 < j16) {
            j16 = j17;
            j17 = j16;
        }
        return this.f183579r.a("SELECT * FROM " + ya(str) + " WHERE" + Ba(str) + "AND createTime >= " + j16 + " AND createTime <= " + j17 + " ORDER BY createTime ASC ", null, 0);
    }

    public List k7(List list) {
        LinkedList linkedList = new LinkedList();
        int i16 = 0;
        while (true) {
            List list2 = this.f183571g;
            if (i16 >= ((LinkedList) list2).size()) {
                return j7(Integer.MAX_VALUE, linkedList);
            }
            if (list.contains(((s53.c0) ((LinkedList) list2).get(i16)).f351943d)) {
                linkedList.add((s53.c0) ((LinkedList) list2).get(i16));
            }
            i16++;
        }
    }

    public void lb(xu4.a0 a0Var, String str) {
        long j16;
        Cursor cursorA = a0Var.a("PRAGMA table_info( " + str + " )", null, 2);
        int columnIndex = cursorA.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        boolean z26 = false;
        boolean z27 = false;
        boolean z28 = false;
        boolean z29 = false;
        boolean z36 = false;
        boolean z37 = false;
        boolean z38 = false;
        while (cursorA.moveToNext()) {
            if (columnIndex >= 0) {
                String string = cursorA.getString(columnIndex);
                int i16 = columnIndex;
                if ("lvbuffer".equalsIgnoreCase(string)) {
                    z16 = true;
                } else if ("transContent".equalsIgnoreCase(string)) {
                    z17 = true;
                } else if ("transBrandWording".equalsIgnoreCase(string)) {
                    z18 = true;
                } else if ("talkerId".equalsIgnoreCase(string)) {
                    z19 = true;
                } else if ("bizClientMsgId".equalsIgnoreCase(string)) {
                    z26 = true;
                } else if ("bizChatId".equalsIgnoreCase(string)) {
                    z27 = true;
                } else if ("bizChatUserId".equalsIgnoreCase(string)) {
                    z28 = true;
                } else if ("msgSeq".equalsIgnoreCase(string)) {
                    z29 = true;
                } else if ("flag".equalsIgnoreCase(string)) {
                    z36 = true;
                } else if ("solitaireFoldInfo".equalsIgnoreCase(string)) {
                    z37 = true;
                } else if ("historyId".equalsIgnoreCase(string)) {
                    z38 = true;
                }
                columnIndex = i16;
            }
        }
        cursorA.close();
        long jB = a0Var.b(Thread.currentThread().getId());
        if (z16) {
            j16 = jB;
        } else {
            StringBuilder sb6 = new StringBuilder("Alter table ");
            sb6.append(str);
            j16 = jB;
            sb6.append(" add lvbuffer BLOB ");
            a0Var.i(str, sb6.toString());
        }
        if (!z17) {
            a0Var.i(str, "Alter table " + str + " add transContent TEXT ");
        }
        if (!z18) {
            a0Var.i(str, "Alter table " + str + " add transBrandWording TEXT ");
        }
        if (!z19) {
            a0Var.i(str, "Alter table " + str + " add talkerId INTEGER ");
        }
        if (!z26) {
            a0Var.i(str, "Alter table " + str + " add bizClientMsgId TEXT ");
        }
        if (!z27) {
            a0Var.i(str, "Alter table " + str + " add bizChatId INTEGER DEFAULT -1");
        }
        if (!z28) {
            a0Var.i(str, "Alter table " + str + " add bizChatUserId TEXT ");
        }
        if (!z29) {
            a0Var.i(str, "Alter table " + str + " add msgSeq INTEGER ");
        }
        if (!z36) {
            a0Var.i(str, "Alter table " + str + " add flag INT DEFAULT 0 ");
        }
        if (!z37) {
            a0Var.i(str, "Alter table " + str + " add solitaireFoldInfo BLOB ");
        }
        if (!z38) {
            a0Var.i(str, "Alter table " + str + " add historyId TEXT ");
        }
        a0Var.h(j16);
    }

    @Override // ht4.q0
    public void lock() {
        nh5.a.g("lock deprecated, use lockForSync instead.", false);
    }

    public Cursor m1(String str) {
        System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getImgMessage fail, argument is invalid", null);
            return null;
        }
        String strYa = ya(str);
        Cursor cursorA = this.f183579r.a("select * from " + strYa + " " + y4(strYa) + " where" + Ba(str) + "AND type IN (3,39,13,43,62,44,49,268435505)  order by createTime", null, 0);
        System.currentTimeMillis();
        return cursorA;
    }

    public Cursor m3(String str, int i16, long j16) {
        return this.f183579r.a("SELECT * FROM " + ya(str) + " WHERE" + Ba(str) + " AND createTime <= " + j16 + " order by createTime ASC limit " + i16, null, 0);
    }

    public s53.c0 ma(String str) {
        String strF;
        nh5.a.g("username == null", str != null && str.length() > 0);
        nh5.a.g(null, str != null && str.length() > 0);
        Iterator it = ((CopyOnWriteArrayList) this.f183570f).iterator();
        while (true) {
            if (!it.hasNext()) {
                strF = StateEvent.Name.MESSAGE;
                break;
            }
            strF = ((f) it.next()).f(str);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strF)) {
                break;
            }
        }
        return ga(strF);
    }

    public Cursor n8(String str, String[] strArr, int i16) {
        return this.f183579r.l(str, strArr, "type=" + i16, null, null, null, null);
    }

    public LinkedList o2(String str, String str2) {
        Cursor cursorK = this.f183579r.k(ya(str), null, "talker=? AND bizClientMsgId=?", new String[]{str, str2}, null, null, null, 2);
        try {
            if (cursorK != null) {
                try {
                    if (cursorK.moveToFirst()) {
                        LinkedList linkedList = new LinkedList();
                        do {
                            i8 i8Var = new i8();
                            i8Var.convertFrom(cursorK);
                            linkedList.add(i8Var);
                        } while (cursorK.moveToNext());
                        cursorK.close();
                        cursorK.close();
                        return linkedList;
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgInfoStorage", e16, "getLastDayC2CMsgByTalker error: %s", e16.getMessage());
                    LinkedList linkedList2 = new LinkedList();
                    if (cursorK != null) {
                        cursorK.close();
                    }
                    return linkedList2;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getByBizClientMsgId fail", null);
            if (cursorK != null) {
                cursorK.close();
            }
            return null;
        } catch (Throwable th6) {
            if (cursorK != null) {
                cursorK.close();
            }
            throw th6;
        }
    }

    public void ob(String str) {
        Boolean boolValueOf = Boolean.valueOf(this.f183584w);
        Integer numValueOf = Integer.valueOf(super.lockCount());
        Integer numValueOf2 = Integer.valueOf(this.f183582u.f264839a);
        Integer numValueOf3 = Integer.valueOf(((HashMap) this.f183583v).size());
        String str2 = this.f183585x;
        long j16 = this.f183586y;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "unlockForSync tag:%s islock:%b lockCnt[%d,%d] notifyCnt:%d last:[%s,%d]", str, boolValueOf, numValueOf, numValueOf2, numValueOf3, str2, Long.valueOf(System.currentTimeMillis() - j16));
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            nh5.a.g("lockForSync, do not call me by null tag.", false);
        }
        if (!this.f183584w) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "unlockForSync, No one Locking Now , why this tag:%s call it ! [%s]", str, new com.tencent.mm.sdk.platformtools.c4());
            return;
        }
        if (!str.equals(this.f183585x)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "unlockForSync locking[%s] diff:%d, but unlock[%s] , Ignore this call.", this.f183585x, Long.valueOf(System.currentTimeMillis() - this.f183586y), str);
            return;
        }
        this.f183584w = false;
        this.f183586y = 0L;
        this.f183585x = "";
        synchronized (this.f183583v) {
            Iterator it = ((HashMap) this.f183583v).keySet().iterator();
            while (it.hasNext()) {
                e0((s53.d0) ((HashMap) this.f183583v).get((String) it.next()));
            }
            ((HashMap) this.f183583v).clear();
        }
        super.unlock();
        ht4.t0 t0Var = this.f183582u;
        int i16 = t0Var.f264839a - 1;
        t0Var.f264839a = i16;
        if (i16 <= 0) {
            t0Var.f264839a = 0;
            t0Var.e();
        }
        doNotify();
    }

    public Cursor p3(String str) {
        return this.f183579r.l(ya(str), null, "isSend=? AND" + Ba(str) + "AND status!=?", new String[]{"0", "4"}, null, null, null);
    }

    public void q0(f fVar) {
        List list = this.f183570f;
        if (((CopyOnWriteArrayList) list).contains(fVar)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorage", "addMessageStorageImpl %s", fVar);
        ((CopyOnWriteArrayList) list).add(fVar);
    }

    public List q6(String str, boolean z16, int i16) {
        ArrayList arrayList = new ArrayList();
        nh5.a.g(null, this.f183571g != null);
        Cursor cursorA = this.f183579r.a("SELECT * FROM " + ya(str) + " WHERE" + Ba(str) + "AND isSend = " + (z16 ? 1 : 0) + " ORDER BY createTime DESC LIMIT " + i16, null, 2);
        while (cursorA.moveToNext()) {
            i8 i8Var = new i8();
            i8Var.convertFrom(cursorA);
            if (i8Var.a3() || i8Var.J2() || i8Var.T2()) {
                arrayList.add(i8Var);
            }
        }
        cursorA.close();
        return arrayList;
    }

    public Cursor r1(String str, int i16, int i17) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getImgMessage fail, argument is invalid", null);
            return null;
        }
        return this.f183579r.a("select * from ( select * from " + ya(str) + " where" + e1(str) + Ba(str) + " AND type IN (3,39,13,43,62,44,268435505,486539313)  order by createTime DESC limit " + i17 + " OFFSET " + i16 + ") order by createTime ASC ", null, 2);
    }

    public i8 r7(String str) {
        i8 i8Var = new i8();
        Cursor cursorK = this.f183579r.k(ya(str), null, Ba(str), null, null, null, "msgSvrId  DESC limit 1 ", 2);
        if (cursorK.moveToFirst()) {
            i8Var.convertFrom(cursorK);
        }
        cursorK.close();
        return i8Var;
    }

    public void s0(s53.z zVar, Looper looper) {
        this.f183582u.a(zVar, looper);
    }

    public int s4(String str) {
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "getImgVideoMsgCount talker is null!", null);
            return 0;
        }
        String strYa = ya(str);
        Cursor cursorA = this.f183579r.a("SELECT COUNT(*) FROM " + strYa + " " + y4(strYa) + " WHERE " + e1(str) + Ba(str) + "AND type IN (3,39,13,43,62,44,268435505,486539313)", null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public Cursor s5(String str, int i16) {
        return this.f183579r.a(" SELECT * FROM " + ya(str) + " WHERE" + e1(str) + Ba(str) + "AND isSend=1 ORDER BY createTime DESC LIMIT " + i16, null, 0);
    }

    public String sa(long j16) {
        if (j16 != 0 && j16 != -1) {
            i8.M1(j16);
            int i16 = 0;
            while (true) {
                List list = this.f183571g;
                if (i16 >= ((LinkedList) list).size()) {
                    nh5.a.g(String.format("getTableNameByLocalId failed:%d", Long.valueOf(j16)), false);
                    break;
                }
                if (((s53.c0) ((LinkedList) list).get(i16)).c(j16)) {
                    return ((s53.c0) ((LinkedList) list).get(i16)).f351943d;
                }
                i16++;
            }
        }
        return null;
    }

    public int sb(long j16, i8 i8Var) {
        return vb(j16, i8Var, true);
    }

    public void t0(String str, String str2, String[] strArr) {
        int i16;
        String str3 = "SELECT msgSvrId,createTime FROM " + str + " WHERE createTime > " + ((com.tencent.mm.sdk.platformtools.x8.i1() - 172800) * 1000);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            str3 = str3 + " AND " + str2;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Cursor cursorA = this.f183579r.a(str3, strArr, 2);
        if (cursorA.moveToFirst()) {
            do {
                int i17 = cursorA.getInt(0);
                long j16 = cursorA.getLong(1) / 1000;
                arrayList.add(Integer.valueOf(i17));
                arrayList2.add(Long.valueOf(j16));
            } while (cursorA.moveToNext());
            a4 a4Var = this.f183580s;
            a4Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DelSvrIdMgr", "add size:%d", Integer.valueOf(arrayList.size()));
            a4Var.b();
            int iI1 = (int) (com.tencent.mm.sdk.platformtools.x8.i1() / 86400);
            for (i16 = 0; i16 < arrayList.size(); i16++) {
                a4Var.a(iI1, ((Integer) arrayList.get(i16)).intValue(), ((Long) arrayList2.get(i16)).longValue(), false);
            }
            a4Var.c();
        }
        cursorA.close();
    }

    public int t4(String str, long j16) {
        i8 i8VarCh = sn0.g0.ch(str, j16);
        if (i8VarCh == null || i8VarCh.getMsgId() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getCountEarlyThan fail, msg does not exist", null);
            return 0;
        }
        String strYa = ya(str);
        Cursor cursorA = this.f183579r.a("SELECT COUNT(*) FROM " + strYa + " " + y4(strYa) + " WHERE " + e1(str) + Ba(str) + "AND type IN (3,39,13,43,62,44,268435505,486539313) AND createTime < " + i8VarCh.getCreateTime(), null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public i8 u6(String str, long j16) {
        String str2;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        if (j16 == Database.DictDefaultMatchValue) {
            str2 = "";
        } else {
            str2 = " createTime < " + j16 + " AND ";
        }
        i8 i8Var = new i8();
        Cursor cursorA = this.f183579r.a("select * from " + ya(str) + " where" + e1(str) + str2 + Ba(str) + "order by createTime DESC limit 1", null, 2);
        if (cursorA.moveToFirst()) {
            i8Var.convertFrom(cursorA);
        }
        cursorA.close();
        return i8Var;
    }

    @Override // ht4.q0
    public void unlock() {
        nh5.a.g("unlock deprecated, use lockForSync instead.", false);
    }

    public List v1(String str) {
        ArrayList arrayList = null;
        Cursor cursorA = this.f183579r.a("select * from " + str, null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            ArrayList arrayList2 = new ArrayList();
            do {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorA);
                arrayList2.add(i8Var);
            } while (cursorA.moveToNext());
            arrayList = arrayList2;
        }
        cursorA.close();
        return arrayList;
    }

    public i8 v2(String str, long j16) {
        i8 i8Var = new i8();
        Cursor cursorK = this.f183579r.k(ya(str), null, "createTime=? AND" + Ba(str), new String[]{"" + j16}, null, null, null, 2);
        if (cursorK.moveToFirst()) {
            i8Var.convertFrom(cursorK);
        }
        cursorK.close();
        return i8Var;
    }

    public Cursor v5(String str) {
        try {
            return this.f183579r.k(ya(str), null, Ba(str) + " AND createTime>=? AND type IN (436207665,419430449)", new String[]{String.valueOf(System.currentTimeMillis() - 86400000)}, null, null, "createTime ASC", 2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgInfoStorage", e16, "getLastDayC2CMsgByTalker error: %s", e16.getMessage());
            return null;
        }
    }

    public int vb(long j16, i8 i8Var, boolean z16) {
        if (i8Var.Z2() && d3.Z3(T9(i8Var.G))) {
            i8Var.G1("notifymessage");
        }
        if (i8Var.getType() == 1075839025 || i8Var.getType() == 1081081905) {
            i8Var.G1("notifymessage");
        }
        int iE = this.f183579r.e(sa(j16), i8Var.convertTo(), "msgId=?", new String[]{"" + j16});
        if (iE == 0 || !z16) {
            ql3.f.INSTANCE.idkeyStat(111L, 244L, 1L, false);
        } else {
            doNotify();
            e0(new s53.d0(i8Var.V0(), "update", i8Var, 0));
        }
        return iE;
    }

    public Cursor w7(String str, int i16) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getImgMessage fail, argument is invalid", null);
            return null;
        }
        return this.f183579r.a("select * from " + ya(str) + " where" + Ba(str) + "AND type IN (3,39,13) order by createTime DESC limit " + i16, null, 2);
    }

    public int x0(String str, long j16) {
        t0(str, "", null);
        try {
            SQLiteStatement sQLiteStatementCompileStatement = this.f183579r.r().compileStatement("DELETE FROM " + str + " WHERE createTime < ?");
            try {
                sQLiteStatementCompileStatement.bindLong(1, j16);
                int iExecuteUpdateDelete = sQLiteStatementCompileStatement.executeUpdateDelete();
                if (iExecuteUpdateDelete > 0) {
                    doNotify("delete_all " + str);
                }
                sQLiteStatementCompileStatement.close();
                return iExecuteUpdateDelete;
            } finally {
            }
        } catch (RuntimeException unused) {
            ql3.f.INSTANCE.idkeyStat(111L, 247L, 1L, false);
            return -1;
        }
    }

    public String y4(String str) {
        return (str == null || !str.equals(StateEvent.Name.MESSAGE)) ? "" : "INDEXED BY messageCreateTaklerTypeTimeIndex";
    }

    public String ya(String str) {
        nh5.a.g("username == null", str != null && str.length() > 0);
        return ma(str).f351943d;
    }

    public List z4(String str, long j16, int i16, boolean z16) {
        String str2;
        if (str == null || str.length() == 0 || i16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getImgMessage fail, argument is invalid, limit = " + i16, null);
            return null;
        }
        long jI3 = i3(str, j16);
        if (jI3 == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getImgMessage fail, msg is null", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z16) {
            str2 = "select * from " + ya(str) + " where" + e1(str) + Ba(str) + "AND type IN (3,39,13,43,62,44,268435505,486539313) AND createTime > " + jI3 + " order by createTime ASC limit " + i16;
        } else {
            str2 = "select * from " + ya(str) + " where" + e1(str) + Ba(str) + "AND type IN (3,39,13,43,62,44,268435505,486539313) AND createTime < " + jI3 + " order by createTime DESC limit " + i16;
        }
        Cursor cursorA = this.f183579r.a(str2, null, 2);
        while (cursorA.moveToNext()) {
            i8 i8Var = new i8();
            i8Var.convertFrom(cursorA);
            arrayList.add(i8Var);
        }
        if (!z16) {
            Collections.reverse(arrayList);
        }
        cursorA.close();
        return arrayList;
    }

    public i8[] z6(String str, int i16) {
        if (str == null || str.length() == 0 || i16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getLastMsgList, invalid argument, talker = " + str + ", limit = " + i16, null);
            return null;
        }
        Cursor cursorA = this.f183579r.a("select * from " + ya(str) + " where" + Ba(str) + "order by createTime DESC limit " + i16, null, 2);
        if (!cursorA.moveToFirst()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "getLastMsgList, cursor is empty", null);
            cursorA.close();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        do {
            i8 i8Var = new i8();
            i8Var.convertFrom(cursorA);
            arrayList.add(i8Var);
        } while (cursorA.moveToNext());
        cursorA.close();
        arrayList.size();
        Collections.reverse(arrayList);
        return (i8[]) arrayList.toArray(new i8[arrayList.size()]);
    }
}
