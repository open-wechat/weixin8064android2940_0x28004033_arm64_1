package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class i2 extends fs2.s {

    /* renamed from: q */
    public final /* synthetic */ j2 f129329q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(j2 j2Var, fs2.t tVar) {
        super(tVar);
        this.f129329q = j2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchSOSHistoryTask";
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        super.p(uVar);
        uVar.f233130e = new ArrayList();
        ls2.g gVar = this.f129329q.f129334e;
        int i16 = this.f233105n.f233117i;
        gVar.getClass();
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) gVar.f300250g).o(String.format("SELECT content, timestamp FROM %s ORDER BY timestamp desc LIMIT " + i16, "FTS5MetaSOSHistory"), null);
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                uVar.f233128c = 0;
                return;
            } else {
                String string = cursorWrapper.getString(0);
                fs2.x xVar = new fs2.x();
                xVar.f233148h = string;
                uVar.f233130e.add(xVar);
            }
        }
    }
}
