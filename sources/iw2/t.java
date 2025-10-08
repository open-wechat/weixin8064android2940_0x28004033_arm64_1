package iw2;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import cw2.m0;
import gl.h5;
import ht4.e0;
import ht4.f0;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class t extends l0 implements h20.j {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f274816e = {l0.getCreateSQLs(i.I, "GameLifeConversation")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f274817d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(i0 db6) {
        super(db6, i.I, "GameLifeConversation", h5.f249846r);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = i.I;
        this.f274817d = db6;
        add(((m0) n0.c(m0.class)).f206550p);
    }

    public final i G0(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        Cursor cursorJ = this.f274817d.j("select *, rowid from GameLifeConversation where sessionId = '" + sessionId + "' ", null);
        i iVar = new i();
        iVar.field_sessionId = sessionId;
        if (cursorJ != null) {
            if (cursorJ.moveToFirst()) {
                iVar.convertFrom(cursorJ);
            }
            cursorJ.close();
        }
        return iVar;
    }

    public final i O0() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Cursor cursorJ = this.f274817d.j("SELECT *, rowid FROM GameLifeConversation WHERE unReadCount>0 ORDER BY updateTime DESC LIMIT 1", null);
        try {
            if (!cursorJ.moveToFirst() || cursorJ.isAfterLast()) {
                ai5.b.a(cursorJ, null);
                return null;
            }
            i iVar = new i();
            iVar.convertFrom(cursorJ);
            ai5.b.a(cursorJ, null);
            return iVar;
        } finally {
        }
    }

    @Override // ht4.l0
    public boolean replace(f0 f0Var) {
        i iVar = (i) f0Var;
        StringBuilder sb6 = new StringBuilder("[replace] ");
        sb6.append(iVar != null ? u.a(iVar) : null);
        m2.j("GameLife.ConversationStorage", sb6.toString(), null);
        return super.replace(iVar);
    }

    public final boolean x0(String sessionId) {
        boolean z16;
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        if (d3.T3(sessionId)) {
            z16 = true;
        } else {
            m2.j("GameLife.PluginGameLife", "check sessionId failed", null);
            z16 = false;
        }
        if (!z16) {
            return false;
        }
        i iVarG0 = G0(sessionId);
        int i16 = iVarG0.field_unReadCount;
        iVarG0.field_unReadCount = 0;
        iVarG0.field_digestFlag = 0L;
        iVarG0.field_digestPrefix = null;
        boolean zUpdate = update(iVarG0.systemRowid, iVarG0, false);
        doNotify("single", 4, iVarG0);
        m2.j("GameLife.ConversationStorage", "[clearUnreadCount] ret=" + zUpdate + ' ' + i16 + " => " + iVarG0.field_unReadCount + " sessionId=" + sessionId, null);
        return zUpdate;
    }

    public final List y9(int i16, int i17) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        LinkedList linkedList = new LinkedList();
        Cursor cursorJ = this.f274817d.j("select *, rowid from GameLifeConversation ORDER BY updateTime DESC limit " + i17 + " offset " + i16, null);
        try {
            if (cursorJ.moveToFirst()) {
                while (!cursorJ.isAfterLast()) {
                    i iVar = new i();
                    iVar.convertFrom(cursorJ);
                    linkedList.add(iVar);
                    cursorJ.moveToNext();
                }
            }
            ai5.b.a(cursorJ, null);
            m2.j("GameLife.ConversationStorage", "[query] offset=" + i16 + " pageCount=" + i17 + " list size=" + linkedList.size(), null);
            return linkedList;
        } finally {
        }
    }
}
