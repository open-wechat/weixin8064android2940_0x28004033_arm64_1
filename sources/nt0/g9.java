package nt0;

import android.database.Cursor;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.DeleteMsgEvent;
import com.tencent.mm.autogen.events.MsgInsertWithNewContactEvent;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import com.tencent.wcdb.database.SQLiteStatement;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.OperationCanceledException;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes7.dex */
public abstract class g9 {

    /* renamed from: a */
    public static volatile long f314230a;

    /* renamed from: b */
    public static final Map f314231b = new HashMap();

    /* renamed from: c */
    public static volatile boolean f314232c = false;

    public static String A(String str, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return str;
        }
        return str2 + ": " + str;
    }

    public static void B() {
        Cursor cursorA = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().f183579r.a("select * from message wherecontent like '%aaaabbbbbfdf%'", null, 2);
        cursorA.getCount();
        SystemClock.sleep(5000L);
        cursorA.close();
    }

    public static void C(com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(i8Var.V0(), true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3(i8Var.V0());
            d3Var.setType(2);
            MsgInsertWithNewContactEvent msgInsertWithNewContactEvent = new MsgInsertWithNewContactEvent();
            msgInsertWithNewContactEvent.f51845g.f214470a = d3Var;
            msgInsertWithNewContactEvent.e();
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().h0(d3Var);
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8Var.getMsgId(), i8Var, true);
    }

    public static int a() {
        if (f314232c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "checkUnfinishedDeleteMsgTask already started.", null);
            return -1;
        }
        com.tencent.mm.storage.b4 b4Var = (com.tencent.mm.storage.b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma();
        b4Var.getClass();
        HashMap map = new HashMap();
        try {
            long jS0 = b4Var.s0("SELECT reserved2 FROM DeletedConversationInfo WHERE userName=''", null);
            com.tencent.wcdb.Cursor cursorRawQueryWithFactory = b4Var.f183252e.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT userName, reserved2 FROM DeletedConversationInfo WHERE reserved2 > 0", null, "DeletedConversationInfo");
            while (cursorRawQueryWithFactory.moveToNext()) {
                try {
                    String string = cursorRawQueryWithFactory.getString(0);
                    long j16 = cursorRawQueryWithFactory.getLong(1);
                    if (j16 == Database.DictDefaultMatchValue) {
                        j16 = 0;
                    }
                    ((on0.f) b4Var.f183251d).j(string, Long.valueOf(Math.max(jS0, j16)));
                    map.put(string, Long.valueOf(j16));
                } finally {
                }
            }
            cursorRawQueryWithFactory.close();
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DeletedConversationInfoStorage", e16, "getAllUnfinishDeleteTalker failed", new Object[0]);
        }
        if (map.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "summerdel checkUnfinishedDeleteMsgTask all finished!", null);
            return 0;
        }
        ot4.d.b(new h9(map), "checkUnfinishedDeleteMsgTask");
        return map.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static void b(long j16, int i16) throws Throwable {
        Throwable th6;
        com.tencent.wcdb.Cursor cursorRawQueryWithFactory;
        Throwable th7;
        int i17;
        int i18;
        int i19;
        int i26;
        int i27;
        String str;
        String str2;
        int i28;
        int i29;
        ?? r26 = i16;
        String str3 = "MicroMsg.MsgInfoStorageLogic";
        System.currentTimeMillis();
        if (r26 == 1) {
            q9.b();
        }
        try {
            try {
                q9 q9Var = new q9();
                try {
                    try {
                        cursorRawQueryWithFactory = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().f183579r.r().rawQueryWithFactory(null, "SELECT * FROM message WHERE createTime < " + j16, null, StateEvent.Name.MESSAGE);
                        try {
                            q9Var.f314432g = System.currentTimeMillis();
                            i17 = 0;
                            i18 = 0;
                            i19 = 0;
                            i26 = 0;
                            i27 = 0;
                            int i36 = 0;
                            while (cursorRawQueryWithFactory.moveToNext()) {
                                try {
                                    com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
                                    i8Var.convertFrom(cursorRawQueryWithFactory);
                                    int type = i8Var.getType();
                                    switch (type) {
                                        case -1879048191:
                                        case -1879048190:
                                        case -1879048189:
                                            str2 = str3;
                                            i28 = 3;
                                            i29 = 49;
                                            break;
                                        default:
                                            i29 = type;
                                            str2 = str3;
                                            i28 = 3;
                                            break;
                                    }
                                    if (i29 == i28 || i29 == 23) {
                                        i17++;
                                    } else if (i29 == 34) {
                                        i18++;
                                    } else if (i29 == 49) {
                                        i19++;
                                    } else if (i29 == 62 || i29 == 486539313 || i29 == 43 || i29 == 44) {
                                        i26++;
                                    }
                                    i27++;
                                    try {
                                        e(i8Var, true);
                                        i36++;
                                        if (i36 >= 100) {
                                            q9Var.a();
                                            q9Var.f314432g = System.currentTimeMillis();
                                            i36 = 0;
                                        }
                                        str3 = str2;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        th7 = th;
                                        r26 = str2;
                                        if (cursorRawQueryWithFactory == null) {
                                            throw th7;
                                        }
                                        try {
                                            cursorRawQueryWithFactory.close();
                                            throw th7;
                                        } catch (Throwable th9) {
                                            th7.addSuppressed(th9);
                                            throw th7;
                                        }
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    str2 = str3;
                                }
                            }
                            str = str3;
                        } catch (Throwable th11) {
                            r26 = str3;
                            th7 = th11;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        r26 = "MicroMsg.MsgInfoStorageLogic";
                    }
                } catch (Throwable th13) {
                    th = th13;
                    th6 = th;
                    r26 = r26;
                    try {
                        q9Var.close();
                        throw th6;
                    } catch (Throwable th14) {
                        th6.addSuppressed(th14);
                        throw th6;
                    }
                }
                try {
                    cursorRawQueryWithFactory.close();
                    q9Var.a();
                    q9Var.f314432g = System.currentTimeMillis();
                    int iX0 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().x0(StateEvent.Name.MESSAGE, j16);
                    q9Var.a();
                    ql3.f fVar = ql3.f.INSTANCE;
                    fVar.m(com.tencent.mm.plugin.appbrand.jsapi.liteapp.q.CTRL_INDEX, 10, 3, iX0, true);
                    long j17 = q9Var.f314431f;
                    fVar.idkeyStat(1333L, 8L, j17 / 1000, true);
                    if (r26 == 1) {
                        try {
                            fVar.idkeyStat(1333L, 1L, 1L, true);
                        } catch (Throwable th15) {
                            th6 = th15;
                            r26 = str;
                            q9Var.close();
                            throw th6;
                        }
                    }
                    fVar.idkeyStat(1333L, iX0 >= 10000000 ? 26 : iX0 >= 1000000 ? 25 : iX0 >= 100000 ? 24 : iX0 >= 10000 ? 23 : iX0 >= 1000 ? 22 : 21, 1L, true);
                    fVar.idkeyStat(1333L, j17 >= 1800000 ? 36 : j17 >= 600000 ? 35 : j17 >= 180000 ? 34 : j17 >= 60000 ? 33 : j17 >= 10000 ? 32 : 31, 1L, true);
                    if (iX0 > 0) {
                        fVar.idkeyStat(1333L, 12L, j17 / iX0, true);
                    }
                    fVar.c(18923, Long.valueOf(j17), Integer.valueOf(i16), 0, Integer.valueOf(i27), Integer.valueOf(i19), Integer.valueOf(i17), Integer.valueOf(i26), Integer.valueOf(i18));
                    com.tencent.mm.sdk.platformtools.m2.j(str, "Clear all messages, time: %d, total: %d, app: %d, image: %d, video: %d, voice: %d", Long.valueOf(j17), Integer.valueOf(i27), Integer.valueOf(i19), Integer.valueOf(i17), Integer.valueOf(i26), Integer.valueOf(i18));
                    q9Var.close();
                } catch (Throwable th16) {
                    th = th16;
                    r26 = str;
                    th6 = th;
                    r26 = r26;
                    q9Var.close();
                    throw th6;
                }
            } catch (IOException e16) {
                e = e16;
                com.tencent.mm.sdk.platformtools.m2.n(r26, e, "", new Object[0]);
                q9.b();
            }
        } catch (IOException e17) {
            e = e17;
            r26 = "MicroMsg.MsgInfoStorageLogic";
            com.tencent.mm.sdk.platformtools.m2.n(r26, e, "", new Object[0]);
            q9.b();
        }
        q9.b();
    }

    public static void c() {
        List listV1 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().v1("qmessage");
        if (listV1 != null) {
            for (int i16 = 0; i16 < listV1.size(); i16++) {
                e((com.tencent.mm.storage.i8) listV1.get(i16), true);
            }
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().G0("qmessage");
    }

    public static void d() {
        List listV1 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().v1("tmessage");
        if (listV1 != null) {
            for (int i16 = 0; i16 < listV1.size(); i16++) {
                e((com.tencent.mm.storage.i8) listV1.get(i16), true);
            }
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().G0("tmessage");
    }

    public static void e(com.tencent.mm.storage.i8 i8Var, boolean z16) {
        if (i8Var == null) {
            return;
        }
        j7 j7Var = (j7) bv4.n0.c(j7.class);
        int type = i8Var.getType();
        ((com.tencent.mm.pluginsdk.model.app.h0) j7Var).getClass();
        com.tencent.mm.modelbase.t0 t0VarA = com.tencent.mm.modelbase.s0.a(Integer.valueOf(com.tencent.mm.pluginsdk.model.app.t0.c(type)));
        if (t0VarA != null) {
            t0VarA.S6(new com.tencent.mm.modelbase.r0(i8Var));
        }
        if (z16) {
            DeleteMsgEvent deleteMsgEvent = new DeleteMsgEvent();
            long msgId = i8Var.getMsgId();
            dl.z3 z3Var = deleteMsgEvent.f51433g;
            z3Var.f214698a = msgId;
            z3Var.f214699b = i8Var.P0();
            z3Var.f214700c = i8Var.V0();
            z3Var.f214701d = i8Var.getType();
            deleteMsgEvent.e();
        }
    }

    public static int f(long j16, String str) {
        com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(str, j16);
        if (i8VarCh == null || i8VarCh.getMsgId() != j16) {
            return 0;
        }
        e(i8VarCh, true);
        return sn0.g0.g7(i8VarCh.V0(), j16);
    }

    public static int g(String str, long j16) {
        com.tencent.mm.storage.i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(str, j16);
        if (i8VarH2.P0() != j16) {
            return 0;
        }
        e(i8VarH2, true);
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().O0(str, j16);
    }

    public static void h(String str, n9 n9Var) {
        i(Collections.singletonList(str), n9Var, Database.DictDefaultMatchValue);
    }

    public static void i(List list, n9 n9Var, long j16) {
        String string = Objects.toString(list);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "summerdel deleteMsgByTalker[%s] stack[%s]", string, new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.r4.E("LATEST_STORAGE_DATA", rg0.j1.b().h(), 1).putLong("latest_clean_chat_log_time", System.currentTimeMillis());
        i9 i9Var = new i9(n9Var);
        if (list != null && !list.isEmpty()) {
            ot4.d.b(new k9(list, j16, i9Var), "AsyncDeleteMessageStage1");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorageLogic", "summerdel deleteMsgByTalker is null or empty", null);
            com.tencent.mm.sdk.platformtools.x3.h(i9Var);
        }
    }

    public static int j(List list, p9 p9Var, long j16, final long j17, CancellationSignal cancellationSignal) {
        p9 p9Var2 = p9Var;
        String str = " AND (type = ";
        if (cancellationSignal != null && cancellationSignal.isCanceled()) {
            if (p9Var2 != null) {
                p9Var2.d(true, 0);
            }
            return 0;
        }
        final t7 t7Var = (t7) bv4.n0.c(t7.class);
        SQLiteDatabase sQLiteDatabaseR = rg0.j1.u().f345459f.r();
        if (p9Var2 != null) {
            p9Var2.b(0, list.size());
        }
        Object[] objArr = new Object[2];
        int i16 = 0;
        int i17 = 0;
        while (i16 < list.size()) {
            int i18 = i16 + 4;
            int iMin = Math.min(i18, list.size());
            final List listSubList = list.subList(i16, iMin);
            String str2 = "(" + TextUtils.join(",", new j65.l(listSubList, new g9$$b())) + ")";
            long jNanoTime = System.nanoTime();
            int i19 = i17;
            String str3 = str;
            ((rd5.t0) rd5.t0.f344539d).b(new Runnable() { // from class: nt0.g9$$c
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = listSubList.iterator();
                    while (it.hasNext()) {
                        ((com.tencent.mm.plugin.fts.logic.h3) t7Var).da((String) it.next(), j17);
                    }
                }
            }, "SyncDeleteFTSTalker");
            sQLiteDatabaseR.beginTransaction();
            try {
                try {
                    objArr[0] = Long.valueOf(j16);
                    objArr[1] = Long.valueOf(j17);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "deleteMsgByTalkerSync ", null);
                    sQLiteDatabaseR.execSQL("DELETE FROM ImgInfo2 WHERE id IN (SELECT ImgInfo2.reserved1 FROM message JOIN ImgInfo2 ON message.msgId = ImgInfo2.msglocalid OR message.msgSvrId = ImgInfo2.msgSvrId WHERE talker IN " + str2 + " AND type = 3 AND message.createTime >= ? AND message.createTime < ?)", objArr, cancellationSignal);
                    sQLiteDatabaseR.execSQL("DELETE FROM ImgInfo2 WHERE msglocalid IN (SELECT msgId FROM message WHERE talker IN " + str2 + " AND type = 3 AND createTime >= ? AND createTime < ?)", objArr, cancellationSignal);
                    sQLiteDatabaseR.execSQL("DELETE FROM ImgInfo2 WHERE msgSvrId IN (SELECT msgSvrId FROM message WHERE talker IN " + str2 + " AND type = 3 AND createTime >= ? AND createTime < ?)", objArr, cancellationSignal);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("(");
                    sb6.append(TextUtils.join(",", Arrays.asList(43, 62, 44, 486539313)));
                    sb6.append(")");
                    String string = sb6.toString();
                    sQLiteDatabaseR.execSQL("DELETE FROM videoinfo2 WHERE filename IN (SELECT videoinfo2.origin_file_name FROM message JOIN videoinfo2 ON message.imgPath = videoInfo2.filename WHERE talker IN " + str2 + " AND type IN " + string + " AND message.createTime >= ? AND message.createTime < ?)", objArr, cancellationSignal);
                    sQLiteDatabaseR.execSQL("DELETE FROM videoinfo2 WHERE filename IN (SELECT imgPath FROM message WHERE talker IN " + str2 + " AND type IN " + string + " AND createTime >= ? AND createTime < ?)", objArr, cancellationSignal);
                    sn0.f0 f0Var = sn0.g0.U0;
                    if (f0Var.i()) {
                        sQLiteDatabaseR.execSQL("DELETE FROM videoinfo2 WHERE msglocalid IN (SELECT msgId FROM message WHERE talker IN " + str2 + " AND type IN " + string + " AND createTime >= ? AND createTime < ?)", objArr, cancellationSignal);
                    }
                    sQLiteDatabaseR.execSQL("DELETE FROM voiceinfo WHERE FileName IN (SELECT imgPath FROM message WHERE talker IN " + str2 + " AND type = 34 AND createTime >= ? AND createTime < ?)", objArr, cancellationSignal);
                    if (f0Var.j()) {
                        sQLiteDatabaseR.execSQL("DELETE FROM voiceinfo WHERE MsgLocalId IN (SELECT msgId FROM message WHERE talker IN " + str2 + " AND type = 34 AND createTime >= ? AND createTime < ?)", objArr, cancellationSignal);
                    }
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("DELETE FROM appattach WHERE msgInfoId IN (SELECT msgId FROM message WHERE talker IN ");
                    sb7.append(str2);
                    str = str3;
                    sb7.append(str);
                    sb7.append(49);
                    sb7.append(" OR type = ");
                    sb7.append(1090519089);
                    sb7.append(") AND createTime >= ? AND createTime < ?)");
                    sQLiteDatabaseR.execSQL(sb7.toString(), objArr, cancellationSignal);
                    sQLiteDatabaseR.execSQL("DELETE FROM AppMessage WHERE msgId IN (SELECT msgId FROM message WHERE talker IN " + str2 + str + "49 OR type >= 65585) AND createTime >= ? AND createTime < ?)", objArr, cancellationSignal);
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append("DELETE FROM message WHERE talker IN ");
                    sb8.append(str2);
                    sb8.append(" AND createTime >= ? AND createTime < ?");
                    SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabaseR.compileStatement(sb8.toString());
                    sQLiteStatementCompileStatement.bindAllArgs(objArr);
                    int iExecuteUpdateDelete = sQLiteStatementCompileStatement.executeUpdateDelete(cancellationSignal);
                    sQLiteDatabaseR.setTransactionSuccessful();
                    try {
                        sQLiteDatabaseR.endTransaction();
                    } catch (RuntimeException unused) {
                    }
                    int i26 = i19 + iExecuteUpdateDelete;
                    if (p9Var != null) {
                        p9Var.b(iMin, list.size());
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "(time: %d, messages: %d) deleteMsgByTalkerSync: %s", Long.valueOf((System.nanoTime() - jNanoTime) / 1000000), Integer.valueOf(iExecuteUpdateDelete), str2);
                    i17 = i26;
                    p9Var2 = p9Var;
                    i16 = i18;
                } catch (OperationCanceledException e16) {
                    if (p9Var == null) {
                        throw e16;
                    }
                    p9Var.d(true, i19);
                    return i19;
                }
            } finally {
                try {
                    sQLiteDatabaseR.endTransaction();
                } catch (RuntimeException unused2) {
                }
            }
        }
        p9 p9Var3 = p9Var2;
        int i27 = i17;
        if (p9Var3 != null) {
            p9Var3.d(false, i27);
        }
        return i27;
    }

    public static int k(String str) {
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().R0(str);
    }

    public static String l(boolean z16, String str, int i16) {
        return (z16 && str != null && i16 == 0) ? u(str) : str;
    }

    public static long m(String str, long j16) {
        if (str != null) {
            com.tencent.mm.storage.i8 i8VarB6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().b6(str);
            jW1 = i8VarB6 != null ? i8VarB6.W1() + 1 : 0L;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "[oneliang] fix recv msg db create time, last:%s", Long.valueOf(jW1));
        }
        long j17 = j16 * 1000;
        if (jW1 <= j17) {
            jW1 = j17;
        }
        Map map = f314231b;
        if (((HashMap) map).containsKey(str)) {
            long jR1 = com.tencent.mm.sdk.platformtools.x8.r1((Long) ((HashMap) map).get(str));
            if (jW1 == jR1) {
                jW1 = jR1 + 1;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "[oneliang] fix recv msg create time, check lastRecvMsgCreateTime %s, fixedTime is :%s", Long.valueOf(jR1), Long.valueOf(jW1));
            }
        }
        ((HashMap) map).put(str, Long.valueOf(jW1));
        return jW1;
    }

    public static void n(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelbase.p0 p0Var) {
        wq4.b4 b4Var;
        int i16;
        if (i8Var == null || p0Var == null || (b4Var = p0Var.f66635a) == null) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorageLogic", "summerbadcr fixRecvMsgWithAddMsgInfo error input is null, stack[%s]", new com.tencent.mm.sdk.platformtools.c4());
            return;
        }
        if (i8Var.P0() != b4Var.f395294r) {
            return;
        }
        int iJ0 = i8Var.J0();
        boolean z17 = p0Var.f66639e;
        long j16 = p0Var.f66640f;
        if (iJ0 != 0 && b4Var.f395295s == 0) {
            if (i8Var.getMsgId() == 0 && z17) {
                if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "fixRecvMsgWithAddMsgInfo fixtime case 1, fixTime:%s content:%s", Long.valueOf(j16), i8Var.j());
                }
                i8Var.h1(j16);
                return;
            }
            return;
        }
        if (i8Var.L0() == 0 && (i16 = b4Var.f395295s) != 0) {
            i8Var.u1(i16);
        }
        int iF0 = i8Var.F0();
        boolean z18 = p0Var.f66636b;
        int i17 = z18 ? iF0 | 2 : iF0 & (-3);
        int i18 = p0Var.f66637c ? i17 | 1 : i17 & (-2);
        i8Var.i1(p0Var.f66638d ? i18 | 4 : i18 & (-5));
        if (i8Var.getMsgId() == 0) {
            if (z18 || z17) {
                if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "fixRecvMsgWithAddMsgInfo fixtime case 2 fixTime:%s content:%s", Long.valueOf(j16), i8Var.j());
                }
                i8Var.h1(j16);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long o(java.lang.String r12) {
        /*
            long r0 = p()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "MicroMsg.MsgInfoStorageLogic"
            java.lang.String r4 = "[oneliang] fix send msg create time, after fix, now is :%s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            r4 = 1
            if (r12 == 0) goto L57
            java.lang.Class<r53.i3> r2 = r53.i3.class
            wg0.a r2 = rg0.j1.s(r2)
            r53.i3 r2 = (r53.i3) r2
            com.tencent.mm.plugin.messenger.foundation.u1 r2 = (com.tencent.mm.plugin.messenger.foundation.u1) r2
            com.tencent.mm.storage.k8 r2 = r2.Ka()
            com.tencent.mm.storage.i8 r12 = r2.b6(r12)
            if (r12 == 0) goto L57
            long r6 = r12.getMsgId()
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
            long r7 = r12.getCreateTime()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r6, r7}
            java.lang.String r6 = "[oneliang] fix send msg create time, before return, msg id:%s, now is :%s createTime:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r6, r2)
            long r6 = r12.getCreateTime()
            long r6 = r6 + r4
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 <= 0) goto L57
            long r6 = r12.getCreateTime()
            long r6 = r6 + r4
            goto L58
        L57:
            r6 = r0
        L58:
            long r8 = nt0.g9.f314230a
            int r12 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r12 > 0) goto L7d
            long r8 = nt0.g9.f314230a
            r10 = 100
            long r8 = r8 - r10
            int r12 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r12 <= 0) goto L7d
            long r6 = nt0.g9.f314230a
            long r6 = r6 + r4
            long r4 = nt0.g9.f314230a
            java.lang.Long r12 = java.lang.Long.valueOf(r4)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r0}
            java.lang.String r0 = "[oneliang] fix send msg create time, check lastSendMsgCreateTime %s, now is :%s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r12)
        L7d:
            nt0.g9.f314230a = r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.g9.o(java.lang.String):long");
    }

    public static long p() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jC = kc.c();
        if (Math.abs(jCurrentTimeMillis - jC) > 300000) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorageLogic", "[getFixTime] nowServer:" + jC + " now:" + jCurrentTimeMillis, null);
        }
        return jC;
    }

    public static int q(com.tencent.mm.modelbase.p0 p0Var) {
        int i16 = p0Var.f66636b ? 2 : 0;
        if (p0Var.f66637c) {
            i16 |= 1;
        }
        return p0Var.f66638d ? i16 | 4 : i16;
    }

    public static String r(String str) {
        int iT = t(str);
        return iT != -1 ? str.substring(iT + 1).trim() : str;
    }

    public static String s(String str) {
        int iT = t(str);
        if (iT == -1) {
            return null;
        }
        return str.substring(0, iT);
    }

    public static int t(String str) {
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorageLogic", "dz[getGroupChatMsgTalkerPos text is null]", null);
            return -1;
        }
        if (str.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorageLogic", "dz[getGroupChatMsgTalkerPos length < 0]", null);
            return -1;
        }
        if (str.startsWith("~SEMI_XML~")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorageLogic", "dz[getGroupChatMsgTalkerPos startsWith(SemiXml.MAGIC_HEAD)]", null);
            return -1;
        }
        int iIndexOf = str.indexOf(58);
        if (iIndexOf == -1 || !str.substring(0, iIndexOf).contains("<")) {
            return iIndexOf;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorageLogic", "dz[reject illegal character]", null);
        return -1;
    }

    public static String u(String str) {
        int i16;
        int iT = t(str);
        return (iT != -1 && (i16 = iT + 2) < str.length()) ? str.substring(i16) : str;
    }

    public static int v(String str) {
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().d9(str);
    }

    public static o9 w(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        try {
            Map mapC = com.tencent.mm.sdk.platformtools.da.c(str, "msgsource", null);
            if (mapC != null && !mapC.isEmpty()) {
                o9 o9Var = new o9();
                o9Var.f314364a = (String) mapC.get(".msgsource.bizmsg.msgcluster");
                o9Var.f314369f = (String) mapC.get(".msgsource.kf.kf_worker");
                o9Var.f314370g = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.kf.kf_type_new"), 0);
                String str2 = (String) mapC.get(".msgsource.bizmsg.bizclientmsgid");
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                o9Var.f314368e = str2;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    String str4 = (String) mapC.get(".msgsource.enterprise_info.climsgid");
                    if (str4 == null) {
                        str4 = "";
                    }
                    o9Var.f314368e = str4;
                }
                String str5 = (String) mapC.get(".msgsource.enterprise_info.qy_msg_type");
                if (str5 == null) {
                    str5 = "";
                }
                o9Var.f314374k = str5;
                String str6 = (String) mapC.get(".msgsource.enterprise_info.chat_type");
                if (str6 == null) {
                    str6 = "";
                }
                o9Var.f314375l = str6;
                String str7 = (String) mapC.get(".msgsource.enterprise_info.bizchat_id");
                if (str7 == null) {
                    str7 = "";
                }
                o9Var.f314376m = str7;
                String str8 = (String) mapC.get(".msgsource.enterprise_info.bizchat_ver");
                if (str8 == null) {
                    str8 = "";
                }
                o9Var.f314377n = str8;
                String str9 = (String) mapC.get(".msgsource.enterprise_info.user_id");
                if (str9 == null) {
                    str9 = "";
                }
                o9Var.f314378o = str9;
                String str10 = (String) mapC.get(".msgsource.enterprise_info.user_nickname");
                if (str10 == null) {
                    str10 = "";
                }
                o9Var.f314379p = str10;
                String str11 = (String) mapC.get(".msgsource.enterprise_info.sync_from_qy_im");
                if (str11 == null) {
                    str11 = "";
                }
                o9Var.f314380q = str11;
                o9Var.f314372i = (String) mapC.get(".msgsource.strangerantispamticket.$ticket");
                o9Var.f314373j = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.strangerantispamticket.$scene"), 0);
                o9Var.f314381r = (String) mapC.get(".msgsource.NotAutoDownloadRange");
                o9Var.f314382s = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.DownloadLimitKbps"), 0);
                com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.videopreloadlen"), 0);
                o9Var.f314383t = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.PreDownload"), 0);
                o9Var.f314384u = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.PreDownloadNetType"), 0);
                o9Var.f314385v = (String) mapC.get(".msgsource.NoPreDownloadRange");
                o9Var.f314365b = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.msg_cluster_type"), -1);
                o9Var.f314366c = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.service_type"), -1);
                o9Var.f314367d = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.scene"), -1);
                com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.bizmsg.msg_predict"), 0);
                o9Var.f314371h = com.tencent.mm.sdk.platformtools.x8.U((String) mapC.get(".msgsource.bizflag"), 0L);
                String str12 = (String) mapC.get(".msgsource.byp_sessionId");
                if (str12 == null) {
                    str12 = "";
                }
                o9Var.f314386w = str12;
                o9Var.f314387x = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msgsource.msg_wording.is_show"), 0) == 1;
                String str13 = (String) mapC.get(".msgsource.msg_wording.wording");
                if (str13 != null) {
                    str3 = str13;
                }
                o9Var.f314388y = str3;
                return o9Var;
            }
            return null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorageLogic", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorageLogic", "Exception in getMsgSourceValue, %s", e16.getMessage());
            return null;
        }
    }

    public static long x(com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(i8Var.V0(), true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3(i8Var.V0());
            d3Var.setType(2);
            MsgInsertWithNewContactEvent msgInsertWithNewContactEvent = new MsgInsertWithNewContactEvent();
            msgInsertWithNewContactEvent.f51845g.f214470a = d3Var;
            msgInsertWithNewContactEvent.e();
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().h0(d3Var);
        }
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
    }

    public static boolean y(int i16) {
        switch (i16) {
            case 22:
            case 23:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
                return true;
            case 25:
            default:
                return false;
        }
    }

    public static int z(String str) {
        return t(str);
    }
}
