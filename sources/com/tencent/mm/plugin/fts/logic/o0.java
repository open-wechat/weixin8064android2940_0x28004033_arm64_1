package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class o0 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129381q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(v0 v0Var, fs2.t tVar) {
        super(tVar);
        this.f129381q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchContactSmallerTimestampTask";
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        long jLongValue = Long.valueOf(this.f233105n.f233111c).longValue();
        ls2.b bVar = this.f129381q.f129462g;
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) bVar.f223637f).o(String.format("SELECT distinct(aux_index) FROM %s WHERE timestamp < %d AND type = %d", bVar.q(), Long.valueOf(jLongValue), 131072), null);
        uVar.f233130e = new ArrayList();
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                return;
            } else {
                fs2.w wVar = new fs2.w();
                wVar.f233145e = cursorWrapper.getString(0);
                uVar.f233130e.add(wVar);
            }
        }
    }
}
