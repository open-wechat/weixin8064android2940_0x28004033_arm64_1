package com.tencent.mm.plugin.fts.logic;

import android.database.CursorWrapper;
import java.util.Collections;

/* loaded from: classes9.dex */
public class s2 extends fs2.s {

    /* renamed from: q */
    public final boolean f129419q;

    /* renamed from: r */
    public final /* synthetic */ x2 f129420r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(x2 x2Var, fs2.t tVar, boolean z16) {
        super(tVar);
        this.f129420r = x2Var;
        this.f129419q = false;
        this.f129419q = z16;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchMessageTask";
    }

    @Override // fs2.c
    public int k() {
        return 34;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.database.Cursor, android.database.CursorWrapper] */
    /* JADX WARN: Type inference failed for: r1v6, types: [fs2.w, fs2.x, java.lang.Object] */
    @Override // fs2.s
    public void p(fs2.u uVar) {
        ?? L;
        o("start");
        fs2.q qVarC = fs2.q.c(this.f233105n.f233111c, false, this.f129420r.f129503p);
        uVar.f233129d = qVarC;
        if (this.f129419q) {
            ls2.h hVar = this.f129420r.f129498h;
            String str = this.f233105n.f233112d;
            hVar.getClass();
            String strF = qVarC.f();
            String strQ = hVar.q();
            String strO = hVar.o();
            L = ((com.tencent.mm.plugin.fts.o) hVar.f223637f).o("SELECT " + strQ + ".docid, type, subtype, entity_id, aux_index, timestamp, talker FROM " + strQ + " JOIN " + strO + " ON (" + strQ + ".docid = " + strO + ".rowid) WHERE " + strO + " MATCH '" + strF + "' AND aux_index = '" + str + "' AND status >= 0 ORDER BY timestamp desc;", null);
        } else {
            L = this.f129420r.f129498h.L(qVarC, this.f233105n.f233112d);
        }
        do {
            L = (CursorWrapper) L;
            if (!L.moveToNext()) {
                break;
            }
            ?? xVar = new fs2.x();
            xVar.d(L);
            xVar.f233155o = 1;
            uVar.f233130e.add(xVar);
        } while (uVar.f233130e.size() <= 100);
        L.close();
        Collections.sort(uVar.f233130e, this.f233105n.f233120l);
        o("findMessage");
    }
}
