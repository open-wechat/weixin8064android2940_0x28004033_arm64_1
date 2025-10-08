package com.tencent.mm.plugin.finder.storage;

import android.database.Cursor;
import android.os.SystemClock;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class rc0 extends ht4.l0 implements pp2.v9 {

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f120338g = {ht4.l0.getCreateSQLs(t32.x1.K, "FinderSessionInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f120339d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f120340e;

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f120341f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc0(ht4.i0 db6) {
        super(db6, t32.x1.K, "FinderSessionInfo", gl.v4.f253101u);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = t32.x1.K;
        this.f120339d = db6;
        this.f120340e = new ConcurrentHashMap();
        this.f120341f = new ConcurrentHashMap();
    }

    public String G0(String str, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        t32.x1 x1Var;
        if (str == null || str.length() == 0) {
            x1Var = new t32.x1();
        } else {
            String strA = i16 != 1 ? i16 != 2 ? i16 != 3 ? "" : k12.b.f285577e.A() : nt0.w1.l() : nt0.w1.s();
            ConcurrentHashMap concurrentHashMap = this.f120340e;
            t32.x1 x1Var2 = (t32.x1) concurrentHashMap.get(str + '_' + strA);
            if (x1Var2 == null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                String sql = "select * , rowid from FinderSessionInfo  where talker = '" + str + "' and senderUserName = '" + strA + '\'';
                Cursor cursorJ = this.f120339d.j(sql, null);
                try {
                    String name = Thread.currentThread().getName();
                    kotlin.jvm.internal.o.f(name, "getName(...)");
                    kotlin.jvm.internal.o.g(sql, "sql");
                    new t32.r("FinderSessionInfoStorage.getSessionInfoByTalker", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
                    if (cursorJ.moveToFirst()) {
                        t32.x1 x1Var3 = new t32.x1();
                        x1Var3.convertFrom(cursorJ);
                        ConcurrentHashMap concurrentHashMap2 = this.f120341f;
                        String field_sessionId = x1Var3.field_sessionId;
                        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
                        concurrentHashMap2.put(field_sessionId, x1Var3);
                        concurrentHashMap.put(str + '_' + strA, x1Var3);
                        ai5.b.a(cursorJ, null);
                        x1Var = x1Var3;
                    } else {
                        ai5.b.a(cursorJ, null);
                        x1Var = null;
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        ai5.b.a(cursorJ, th6);
                        throw th7;
                    }
                }
            } else {
                x1Var = x1Var2;
            }
        }
        String str2 = x1Var != null ? x1Var.field_sessionId : null;
        return str2 == null ? "" : str2;
    }

    public LinkedList O0(String senderUserName) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(senderUserName, "senderUserName");
        if (senderUserName.length() == 0) {
            return null;
        }
        String sql = "select * , rowid from FinderSessionInfo where senderUserName = '" + senderUserName + "' ";
        LinkedList linkedList = new LinkedList();
        long jUptimeMillis = SystemClock.uptimeMillis();
        Cursor cursorJ = this.f120339d.j(sql, null);
        try {
            String name = Thread.currentThread().getName();
            kotlin.jvm.internal.o.f(name, "getName(...)");
            kotlin.jvm.internal.o.g(sql, "sql");
            new t32.r("FinderSessionInfoStorage.getSessionInfoBySenderUserName", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
            while (cursorJ.moveToNext()) {
                t32.x1 x1Var = new t32.x1();
                x1Var.convertFrom(cursorJ);
                linkedList.add(x1Var);
            }
            ai5.b.a(cursorJ, null);
            return linkedList;
        } finally {
        }
    }

    public t32.x1 R0(String str) {
        if (str == null || str.length() == 0) {
            return new t32.x1();
        }
        ConcurrentHashMap concurrentHashMap = this.f120341f;
        t32.x1 x1Var = (t32.x1) concurrentHashMap.get(str);
        if (x1Var == null) {
            String sql = "select * , rowid from FinderSessionInfo where sessionId = '" + str + "' ";
            x1Var = new t32.x1();
            long jUptimeMillis = SystemClock.uptimeMillis();
            Cursor cursorJ = this.f120339d.j(sql, null);
            try {
                String name = Thread.currentThread().getName();
                kotlin.jvm.internal.o.f(name, "getName(...)");
                kotlin.jvm.internal.o.g(sql, "sql");
                new t32.r("FinderSessionInfoStorage.getSessionInfoBySessionId", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
                if (cursorJ.moveToFirst()) {
                    x1Var.convertFrom(cursorJ);
                }
                ai5.b.a(cursorJ, null);
                if (x1Var.systemRowid > 0) {
                    concurrentHashMap.put(str, x1Var);
                    this.f120340e.put(x1Var.field_talker + '_' + x1Var.field_senderUserName, x1Var);
                }
            } finally {
            }
        }
        return x1Var;
    }

    public void S0(String sessionId, String talker, int i16, int i17, pp2.u9 source, int i18, int i19, String senderUserName, int i26, boolean z16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(senderUserName, "senderUserName");
        t32.x1 x1Var = new t32.x1();
        x1Var.field_sessionId = sessionId;
        x1Var.field_talker = talker;
        x1Var.field_type = i16;
        x1Var.field_updateTime = nt0.kc.c();
        x1Var.field_selfUsername = k12.b.f285577e.A();
        x1Var.field_actionPermission = i17;
        x1Var.field_rejectMsg = i18;
        x1Var.field_disableSendMsg = i19;
        x1Var.field_senderUserName = senderUserName;
        x1Var.field_senderRoleType = com.tencent.mm.storage.d3.L3(senderUserName) ? 3 : com.tencent.mm.storage.d3.M3(senderUserName) ? 2 : 1;
        x1Var.field_followFlag = i26;
        x1Var.field_disableSendmsgNeedFollow = z16;
        if (com.tencent.mm.storage.d3.O3(talker)) {
            throw new RuntimeException(talker.concat(" is invalid"));
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean zReplace = replace(x1Var, false);
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        new t32.r("FinderSessionInfoStorage.replaceSessionInfo", wk5.i0.s("replace", ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        if (zReplace) {
            this.f120340e.remove(x1Var.field_talker + '_' + x1Var.field_senderUserName);
            this.f120341f.remove(sessionId);
            doNotify(x1Var.field_sessionId);
        }
        if (source == pp2.u9.f329598g) {
            a30 a30VarJc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Jc();
            t32.t tVarO0 = a30VarJc.O0(sessionId);
            tVarO0.field_talker = talker;
            tVarO0.field_actionPermission = i17;
            tVarO0.field_type = i16;
            if (!a30VarJc.replace(tVarO0, false)) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.SessionStorage", "[replaceSessionInfo] fail! sessionId=".concat(sessionId), null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SessionStorage", "[replaceSessionInfo] source=" + source + ", ret=" + zReplace + ", sessionId=" + sessionId + ", talker=" + talker + ", actionPermission=" + i17 + ", type=" + i16 + ", followType=" + i26, null);
    }

    public void d1(String sessionId, int i16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        t32.x1 x1VarR0 = R0(sessionId);
        x1VarR0.field_rejectMsg = i16;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean zUpdateNotify = updateNotify(x1VarR0, false, new String[0]);
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        new t32.r("FinderSessionInfoStorage.updateOpType", wk5.i0.s("updateNotify", ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        if (zUpdateNotify) {
            this.f120340e.remove(x1VarR0.field_talker + '_' + x1VarR0.field_senderUserName);
            this.f120341f.remove(x1VarR0.field_sessionId);
            doNotify(x1VarR0.field_sessionId);
        }
    }

    public void e1(String sessionId, int i16, int i17, int i18, boolean z16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        t32.x1 x1VarR0 = R0(sessionId);
        x1VarR0.field_rejectMsg = i16;
        x1VarR0.field_actionPermission = i17;
        x1VarR0.field_followFlag = i18;
        x1VarR0.field_disableSendmsgNeedFollow = z16;
        long jUptimeMillis = SystemClock.uptimeMillis();
        updateNotify(x1VarR0, false, new String[0]);
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        new t32.r("FinderSessionInfoStorage.updateOpTypeAndAction", wk5.i0.s("updateNotify", ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        if (updateNotify(x1VarR0, false, new String[0])) {
            this.f120340e.remove(x1VarR0.field_talker + '_' + x1VarR0.field_senderUserName);
            this.f120341f.remove(x1VarR0.field_sessionId);
            doNotify(x1VarR0.field_sessionId);
        }
    }

    public boolean x0(String sessionId, boolean z16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        t32.x1 x1VarR0 = R0(sessionId);
        this.f120341f.remove(sessionId);
        this.f120340e.remove(x1VarR0.field_talker + '_' + x1VarR0.field_senderUserName);
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean zDelete = delete(x1VarR0, z16, "sessionId");
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        new t32.r("FinderSessionInfoStorage.deleteSession", wk5.i0.s("updateNotify", ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        return zDelete;
    }
}
