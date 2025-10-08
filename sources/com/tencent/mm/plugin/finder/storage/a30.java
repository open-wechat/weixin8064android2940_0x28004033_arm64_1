package com.tencent.mm.plugin.finder.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.SystemClock;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class a30 extends ht4.l0 {

    /* renamed from: e */
    public static final x20 f119328e = new x20(null);

    /* renamed from: f */
    public static final String[] f119329f;

    /* renamed from: g */
    public static final w20 f119330g;

    /* renamed from: d */
    public final ht4.i0 f119331d;

    static {
        ht4.e0 e0Var = t32.t.A1;
        f119329f = new String[]{ht4.l0.getCreateSQLs(t32.t.A1, "FinderConversation")};
        f119330g = new w20();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a30(ht4.i0 db6) {
        super(db6, t32.t.A1, "FinderConversation", gl.v3.K);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = t32.t.A1;
        this.f119331d = db6;
        db6.i("FinderConversation", "CREATE INDEX IF NOT EXISTS FinderConversation_scene_type_senderUserName_index ON FinderConversation(scene,type,senderUserName)");
        db6.i("FinderConversation", "CREATE INDEX IF NOT EXISTS FinderConversation_scene_type_senderUserNameVersion_index ON FinderConversation(scene,type,senderUserNameVersion)");
        db6.i("FinderConversation", "CREATE INDEX IF NOT EXISTS FinderConversation_scene_type_talker_index ON FinderConversation(scene,type,talker)");
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G0 */
    public boolean delete(t32.t tVar, boolean z16, String... keys) {
        kotlin.jvm.internal.o.g(keys, "keys");
        StringBuilder sb6 = new StringBuilder("[delete] ");
        sb6.append(tVar != null ? b30.a(tVar) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ConversationStorage", sb6.toString(), null);
        return super.delete(tVar, z16, (String[]) Arrays.copyOf(keys, keys.length));
    }

    public t32.t O0(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        long jUptimeMillis = SystemClock.uptimeMillis();
        String sql = "select *, rowid from FinderConversation where sessionId = '" + sessionId + "' ";
        Cursor cursorJ = this.f119331d.j(sql, null);
        t32.t tVar = new t32.t(f119330g);
        tVar.field_sessionId = sessionId;
        if (cursorJ != null) {
            if (cursorJ.moveToFirst()) {
                tVar.convertFrom(cursorJ);
            }
            cursorJ.close();
        }
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        kotlin.jvm.internal.o.g(sql, "sql");
        new t32.r("FinderConversationStorage.get", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        return tVar;
    }

    public int R0(int i16, String finderUsername) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        q12.b bVarR0 = k12.b.f285577e.r0(finderUsername, true);
        if (bVarR0 == null) {
            return 0;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        lt4.i0 i0Var = gl.v3.B;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        lt4.i iVarD = gl.v3.H.i(Integer.valueOf(i16)).d(gl.v3.G.i(1));
        lt4.a aVar = gl.v3.I;
        String field_finder_version_username_history = bVarR0.field_finder_version_username_history;
        kotlin.jvm.internal.o.f(field_finder_version_username_history, "field_finder_version_username_history");
        lt4.u uVar = (lt4.u) iVarD;
        uVar.f(aVar.l(ph5.n0.Q0(wk5.n0.b0(field_finder_version_username_history, new String[]{";"}, false, 0, 6, null))));
        lt4.d0 d0VarG = gl.v3.B.g(linkedList);
        d0VarG.f300465d = uVar;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        lt4.g0 g0VarA = d0VarG.a();
        List listK = g0VarA.k(this.f119331d, t32.t.class);
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        String sql = g0VarA.f300524a;
        kotlin.jvm.internal.o.g(sql, "sql");
        new t32.r("FinderConversationStorage.getGreetConvCount", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        return ((ArrayList) listK).size();
    }

    public int S0(int i16, int i17, String finderUsername) throws Throwable {
        lt4.g0 g0VarA;
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        if (i16 != 1) {
            q12.b bVarR0 = k12.b.f285577e.r0(finderUsername, true);
            if (bVarR0 == null) {
                return 0;
            }
            if (i17 >= 0) {
                lt4.d0 d0VarH = gl.v3.B.h(gl.v3.D.y());
                lt4.a aVar = gl.v3.I;
                String field_finder_version_username_history = bVarR0.field_finder_version_username_history;
                kotlin.jvm.internal.o.f(field_finder_version_username_history, "field_finder_version_username_history");
                d0VarH.f300465d = aVar.l(wk5.n0.b0(field_finder_version_username_history, new String[]{";"}, false, 0, 6, null)).d(gl.v3.G.i(Integer.valueOf(i17)).d(gl.v3.H.i(Integer.valueOf(i16))));
                d0VarH.f300464c = "Finder.ConversationStorage";
                g0VarA = d0VarH.a();
            } else {
                lt4.d0 d0VarH2 = gl.v3.B.h(gl.v3.D.y());
                lt4.a aVar2 = gl.v3.I;
                String field_finder_version_username_history2 = bVarR0.field_finder_version_username_history;
                kotlin.jvm.internal.o.f(field_finder_version_username_history2, "field_finder_version_username_history");
                d0VarH2.f300465d = aVar2.l(wk5.n0.b0(field_finder_version_username_history2, new String[]{";"}, false, 0, 6, null)).d(gl.v3.H.i(Integer.valueOf(i16)));
                d0VarH2.f300464c = "Finder.ConversationStorage";
                g0VarA = d0VarH2.a();
            }
        } else if (i17 >= 0) {
            lt4.d0 d0VarH3 = gl.v3.B.h(gl.v3.D.y());
            d0VarH3.f300465d = gl.v3.G.i(Integer.valueOf(i17)).d(gl.v3.H.i(Integer.valueOf(i16)));
            d0VarH3.f300464c = "Finder.ConversationStorage";
            g0VarA = d0VarH3.a();
        } else {
            lt4.d0 d0VarH4 = gl.v3.B.h(gl.v3.D.y());
            d0VarH4.f300465d = gl.v3.G.i(Integer.valueOf(i17)).d(gl.v3.H.i(Integer.valueOf(i16)));
            d0VarH4.f300464c = "Finder.ConversationStorage";
            g0VarA = d0VarH4.a();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iM = g0VarA.m(this.f119331d);
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        String sql = g0VarA.f300524a;
        kotlin.jvm.internal.o.g(sql, "sql");
        new t32.r("FinderConversationStorage.getUnreadCount", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ConversationStorage", "[getUnreadCount] type=" + i17 + " count=" + iM, null);
        return iM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [lt4.a] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List, ph5.p0] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.util.ArrayList] */
    public List d1(String finderUsername, int i16, int i17, int[] iArr, int i18) {
        List listQ0;
        ArrayList arrayList;
        ArrayList arrayList2;
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        LinkedList linkedList = new LinkedList();
        ?? arrayList3 = ph5.p0.f327427d;
        if (i18 == 1) {
            listQ0 = ph5.c0.i(nt0.w1.s(), nt0.w1.l());
        } else {
            q12.b bVarR0 = k12.b.f285577e.r0(finderUsername, true);
            if (bVarR0 == null) {
                return arrayList3;
            }
            String field_finder_version_username_history = bVarR0.field_finder_version_username_history;
            kotlin.jvm.internal.o.f(field_finder_version_username_history, "field_finder_version_username_history");
            listQ0 = ph5.n0.Q0(wk5.n0.b0(field_finder_version_username_history, new String[]{";"}, false, 0, 6, null));
        }
        if (iArr != null) {
            arrayList = new ArrayList();
            int length = iArr.length;
            for (int i19 = 0; i19 < length; i19++) {
                int i26 = iArr[i19];
                if (i26 >= 100) {
                    arrayList.add(Integer.valueOf(i26));
                }
            }
        } else {
            arrayList = arrayList3;
        }
        if (iArr != null) {
            arrayList3 = new ArrayList();
            int length2 = iArr.length;
            for (int i27 = 0; i27 < length2; i27++) {
                int i28 = iArr[i27];
                if (i28 < 100) {
                    arrayList3.add(Integer.valueOf(i28));
                }
            }
        }
        lt4.i0 i0Var = gl.v3.B;
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        LinkedList linkedList4 = new LinkedList();
        lt4.h0 h0VarI = gl.v3.H.i(Integer.valueOf(i18));
        lt4.h0 h0VarL = gl.v3.I.l(listQ0);
        ?? r142 = gl.v3.G;
        lt4.u uVar = (lt4.u) h0VarI.d(h0VarL.d(r142.k(arrayList3)));
        uVar.g(r142.k(arrayList), lt4.k.f300491e);
        linkedList3.add(gl.v3.F.u());
        linkedList3.add(gl.v3.E.u());
        lt4.d0 d0VarG = gl.v3.B.g(linkedList2);
        d0VarG.f300465d = uVar;
        d0VarG.f300467f = linkedList3;
        d0VarG.f300468g = linkedList4;
        d0VarG.c(i17, i16);
        lt4.g0 g0VarA = d0VarG.a();
        Iterator it = ((ArrayList) g0VarA.k(this.f119331d, t32.t.class)).iterator();
        while (it.hasNext()) {
            t32.t tVar = (t32.t) it.next();
            tVar.f360515v1 = f119330g;
            tVar.D0();
            linkedList.add(tVar);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ConversationStorage", "SQL=" + g0VarA, null);
        long jUptimeMillis = SystemClock.uptimeMillis();
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        String sql = g0VarA.toString();
        kotlin.jvm.internal.o.g(sql, "sql");
        new t32.r("FinderConversationStorage.queryLimit", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        StringBuilder sb6 = new StringBuilder("[query] finderUsername=");
        sb6.append(finderUsername);
        sb6.append(" offset=");
        sb6.append(i16);
        sb6.append(" pageCount=");
        sb6.append(i17);
        sb6.append(" type=");
        if (iArr != null) {
            arrayList2 = new ArrayList(iArr.length);
            for (int i29 : iArr) {
                arrayList2.add(Integer.valueOf(i29));
            }
        } else {
            arrayList2 = null;
        }
        sb6.append(arrayList2);
        sb6.append(" list size=");
        sb6.append(linkedList.size());
        sb6.append(", scene=");
        sb6.append(i18);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ConversationStorage", sb6.toString(), null);
        return linkedList;
    }

    @Override // ht4.l0
    public boolean deleteNotify(long j16, boolean z16) {
        t32.t tVar = new t32.t(f119330g);
        if (get(j16, tVar)) {
            tVar.D0();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ConversationStorage", "[delete] rowId=" + j16 + " isNotify=" + z16 + ' ' + b30.a(tVar), null);
        return super.deleteNotify(j16, z16);
    }

    @Override // ht4.l0
    /* renamed from: e1 */
    public boolean replace(t32.t tVar, boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sb6 = new StringBuilder("[replace] ");
        sb6.append(tVar != null ? b30.a(tVar) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ConversationStorage", sb6.toString(), null);
        boolean zInsertNotify = false;
        if (tVar == null) {
            return false;
        }
        ContentValues contentValuesConvertTo = tVar.convertTo();
        String field_sessionId = tVar.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        long jUptimeMillis = SystemClock.uptimeMillis();
        String sql = "select *, rowid from FinderConversation where sessionId = '" + field_sessionId + "' ";
        ht4.i0 i0Var = this.f119331d;
        Cursor cursorJ = i0Var.j(sql, null);
        try {
            String name = Thread.currentThread().getName();
            kotlin.jvm.internal.o.f(name, "getName(...)");
            kotlin.jvm.internal.o.g(sql, "sql");
            new t32.r("FinderConversationStorage.isExit", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
            boolean z17 = cursorJ.getCount() > 0;
            ai5.b.a(cursorJ, null);
            if (z17) {
                if (i0Var.e(getTableName(), contentValuesConvertTo, "sessionId = ?", new String[]{"" + tVar.field_sessionId}) > 0) {
                    zInsertNotify = true;
                }
            } else {
                zInsertNotify = super.insertNotify(tVar, false);
            }
            if (zInsertNotify && z16) {
                doNotify(tVar.field_sessionId);
            }
            return zInsertNotify;
        } finally {
        }
    }

    public boolean x0(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        boolean zUpdate = false;
        if (sessionId.length() == 0) {
            return false;
        }
        t32.t tVarO0 = O0(sessionId);
        int i16 = tVarO0.field_unReadCount;
        tVarO0.field_unReadCount = 0;
        tVarO0.field_readStatus = 1;
        if (i16 != 0) {
            zUpdate = update(tVarO0.systemRowid, tVarO0, false);
            doNotify(tVarO0.field_sessionId, 5, tVarO0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ConversationStorage", "[clearUnreadCount] ret=" + zUpdate + ' ' + i16 + " => " + tVarO0.field_unReadCount + " sessionId=" + sessionId, null);
        return zUpdate;
    }

    @Override // ht4.l0
    public boolean delete(ht4.f0 f0Var, String[] keys) {
        t32.t tVar = (t32.t) f0Var;
        kotlin.jvm.internal.o.g(keys, "keys");
        StringBuilder sb6 = new StringBuilder("[delete] ");
        sb6.append(tVar != null ? b30.a(tVar) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ConversationStorage", sb6.toString(), null);
        return super.delete(tVar, (String[]) Arrays.copyOf(keys, keys.length));
    }
}
