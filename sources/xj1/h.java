package xj1;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import gl.c1;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import ht4.o0;
import ht4.u0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import lt4.d0;
import lt4.h0;

/* loaded from: classes9.dex */
public final class h extends l0 implements o0 {

    /* renamed from: e */
    public static final g f424071e = new g(null);

    /* renamed from: f */
    public static final String[] f424072f;

    /* renamed from: g */
    public static final f f424073g;

    /* renamed from: d */
    public final i0 f424074d;

    static {
        e0 e0Var = e.f424070p0;
        f424072f = new String[]{l0.getCreateSQLs(e.f424070p0, "BizFansConversation")};
        f424073g = new f();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i0 db6) {
        super(db6, e.f424070p0, "BizFansConversation", c1.C);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = e.f424070p0;
        this.f424074d = db6;
    }

    public final boolean G0(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        boolean zUpdate = false;
        if (sessionId.length() == 0) {
            return false;
        }
        e eVarO0 = O0(sessionId);
        int i16 = eVarO0.field_unReadCount;
        eVarO0.field_unReadCount = 0;
        eVarO0.field_readStatus = 1;
        if (i16 != 0) {
            zUpdate = update(eVarO0.systemRowid, eVarO0, false);
            doNotify(eVarO0.field_sessionId, 5, eVarO0);
        }
        m2.j("BizFans.ConversationStorage", "[clearUnreadCount] ret=" + zUpdate + ' ' + i16 + " => " + eVarO0.field_unReadCount + " sessionId=" + sessionId, null);
        return zUpdate;
    }

    public final e O0(String sessionId) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        SystemClock.uptimeMillis();
        Cursor cursorJ = this.f424074d.j("select *, rowid from BizFansConversation where sessionId = '" + sessionId + "' ", null);
        e eVar = new e(f424073g);
        eVar.field_sessionId = sessionId;
        if (cursorJ != null) {
            try {
                if (cursorJ.moveToFirst()) {
                    eVar.convertFrom(cursorJ);
                }
                ai5.b.a(cursorJ, null);
            } finally {
            }
        }
        return eVar;
    }

    public final int R0(String sessionId) throws Throwable {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        lt4.i0 i0Var = c1.f248634v;
        lt4.a UNREADCOUNT = c1.f248637y;
        kotlin.jvm.internal.o.f(UNREADCOUNT, "UNREADCOUNT");
        d0 d0VarH = i0Var.h(UNREADCOUNT);
        d0VarH.f300465d = c1.f248635w.j(sessionId);
        d0VarH.f300464c = "BizFans.ConversationStorage";
        int iM = d0VarH.a().m(this.f424074d);
        m2.j("BizFans.ConversationStorage", "[getUnreadCount] sessionId=" + sessionId + ' ' + iM, null);
        return iM;
    }

    public final List S0(String selfBiz, int i16, int i17) {
        kotlin.jvm.internal.o.g(selfBiz, "selfBiz");
        LinkedList linkedList = new LinkedList();
        lt4.i0 i0Var = c1.f248634v;
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        LinkedList linkedList4 = new LinkedList();
        h0 h0VarJ = c1.f248636x.j(selfBiz);
        linkedList3.add(c1.A.u());
        linkedList3.add(c1.f248638z.u());
        d0 d0VarG = c1.f248634v.g(linkedList2);
        d0VarG.f300465d = h0VarJ;
        d0VarG.d(linkedList3);
        d0VarG.b(linkedList4);
        d0VarG.c(i17, i16);
        for (e eVar : d0VarG.a().k(this.f424074d, e.class)) {
            eVar.Z = f424073g;
            eVar.D0();
            linkedList.add(eVar);
        }
        m2.j("BizFans.ConversationStorage", "[query] biz=" + selfBiz + " offset=" + i16 + " pageCount=" + i17 + "list size=" + linkedList.size(), null);
        return linkedList;
    }

    @Override // ht4.l0
    /* renamed from: d1 */
    public boolean replace(e eVar, boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sb6 = new StringBuilder("[replace] ");
        sb6.append(eVar != null ? eVar.toString() : null);
        m2.j("BizFans.ConversationStorage", sb6.toString(), null);
        boolean zInsertNotify = false;
        if (eVar == null) {
            return false;
        }
        ContentValues contentValuesConvertTo = eVar.convertTo();
        String field_sessionId = eVar.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        SystemClock.uptimeMillis();
        i0 i0Var = this.f424074d;
        Cursor cursorJ = i0Var.j("select *, rowid from BizFansConversation where sessionId = '" + field_sessionId + "' ", null);
        try {
            boolean z17 = cursorJ.getCount() > 0;
            ai5.b.a(cursorJ, null);
            if (z17) {
                if (i0Var.e(getTableName(), contentValuesConvertTo, "sessionId = ?", new String[]{"" + eVar.field_sessionId}) > 0) {
                    zInsertNotify = true;
                }
            } else {
                zInsertNotify = super.insertNotify(eVar, false);
            }
            if (zInsertNotify && z16) {
                doNotify(eVar.field_sessionId, 1, eVar);
            }
            return zInsertNotify;
        } finally {
        }
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        Object obj = u0Var != null ? u0Var.f264845d : null;
        if (!(obj instanceof e)) {
            obj = null;
        }
        if (obj == null || kotlin.jvm.internal.o.b(((e) obj).field_sessionId, "bizfansnofiticationholder@bizfansmsg")) {
            return;
        }
        if ((u0Var != null ? u0Var.f264845d : null) instanceof e) {
            int i16 = u0Var.f264843b;
            zj1.k kVar = zj1.k.f445220a;
            if (i16 == 1 || i16 == 2 || i16 == 5 || i16 == 6) {
                kVar.b(Boolean.FALSE);
            } else {
                if (i16 != 8) {
                    return;
                }
                kVar.b(Boolean.TRUE);
            }
        }
    }

    public final void x0() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Cursor all = getAll();
        while (all.moveToNext()) {
            try {
                e eVar = new e();
                eVar.convertFrom(all);
                int i16 = eVar.field_unReadCount;
                eVar.field_unReadCount = 0;
                eVar.field_readStatus = 1;
                if (i16 != 0) {
                    update(eVar.systemRowid, eVar, false);
                }
            } finally {
            }
        }
        ai5.b.a(all, null);
        doNotify("", 8, new e());
        m2.j("BizFans.ConversationStorage", "[clearAllUnreadCount]", null);
    }
}
