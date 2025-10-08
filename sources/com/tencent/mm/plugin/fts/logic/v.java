package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;

/* loaded from: classes9.dex */
public class v extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129458q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(v0 v0Var, fs2.t tVar) {
        super(tVar);
        this.f129458q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "CheckContactTask";
    }

    @Override // fs2.c
    public int k() {
        return 48;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        String str;
        boolean z16;
        long jCurrentTimeMillis = System.currentTimeMillis();
        fs2.q qVarB = fs2.q.b(this.f233105n.f233111c, true);
        uVar.f233129d = qVarB;
        ls2.b bVar = this.f129458q.f129462g;
        fs2.t tVar = this.f233105n;
        int[] iArr = tVar.f233115g;
        int[] iArr2 = tVar.f233116h;
        bVar.getClass();
        if (qVarB.a()) {
            z16 = false;
        } else {
            String strF = qVarB.f();
            String str2 = "";
            if (iArr2 == null || iArr2.length <= 0) {
                str = "";
            } else {
                str = " AND subtype IN " + es2.n.l(iArr2);
            }
            if (iArr != null && iArr.length > 0) {
                str2 = " AND type IN " + es2.n.l(iArr);
            }
            Cursor cursorO = ((com.tencent.mm.plugin.fts.o) bVar.f223637f).o(String.format("SELECT 1 FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s'" + str2 + " AND status >= 0" + str + " LIMIT 1;", bVar.q(), bVar.o(), bVar.q(), bVar.o(), bVar.o(), strF), null);
            boolean zMoveToNext = ((CursorWrapper) cursorO).moveToNext();
            ((com.tencent.mm.plugin.fts.e) cursorO).close();
            z16 = zMoveToNext;
        }
        if (z16) {
            uVar.f233130e.add(new fs2.w());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "CheckContactTask execSearch coast %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
