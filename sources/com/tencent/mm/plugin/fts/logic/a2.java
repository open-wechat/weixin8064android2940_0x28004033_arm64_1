package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class a2 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ e2 f129252q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(e2 e2Var, fs2.t tVar) {
        super(tVar);
        this.f129252q = e2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchConversationMessageTask";
    }

    @Override // fs2.c
    public int k() {
        return 14;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        o("start");
        fs2.q qVarC = fs2.q.c(this.f233105n.f233111c, false, this.f129252q.f129303r);
        uVar.f233129d = qVarC;
        ls2.f fVar = this.f129252q.f129296h;
        fVar.getClass();
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) fVar.f223637f).o(String.format("SELECT %s.docid, type, subtype, entity_id, talker, MAX(timestamp) as maxTime, count(talker) as msgCount FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE aux_index = '%s' AND %s MATCH '%s' AND status >= 0 GROUP BY talker ORDER BY timestamp desc;", fVar.q(), fVar.q(), fVar.o(), fVar.q(), fVar.o(), "opencustomerservicemsg", fVar.o(), qVarC.f()), null);
        uVar.f233130e = new ArrayList();
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                o("findkefuConversationMessage");
                return;
            }
            fs2.x xVar = new fs2.x();
            xVar.f233141a = cursorWrapper.getLong(0);
            xVar.f233142b = cursorWrapper.getInt(1);
            xVar.f233143c = cursorWrapper.getInt(2);
            xVar.f233144d = cursorWrapper.getLong(3);
            xVar.f233145e = cursorWrapper.getString(4);
            xVar.f233146f = cursorWrapper.getLong(5);
            xVar.f233155o = Integer.valueOf(cursorWrapper.getInt(6));
            xVar.f233147g = cursorWrapper.getString(4);
            uVar.f233130e.add(xVar);
        }
    }
}
