package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class h0 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129321q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(v0 v0Var, fs2.t tVar) {
        super(tVar);
        this.f129321q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchChatroomCountTask";
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        super.p(uVar);
        ls2.b bVar = this.f129321q.f129462g;
        String str = this.f233105n.f233111c;
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) bVar.f223637f).o(String.format("SELECT count(aux_index) FROM %s NOT INDEXED JOIN FTS5ChatRoomMembers ON (aux_index = chatroom) WHERE member=? AND subtype=38 AND type=131075", bVar.q()), new String[]{str});
        CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
        int i16 = cursorWrapper.moveToNext() ? cursorWrapper.getInt(0) : 0;
        ((com.tencent.mm.plugin.fts.e) cursorO).close();
        fs2.w wVar = new fs2.w();
        wVar.f233155o = Integer.valueOf(i16);
        ArrayList arrayList = new ArrayList();
        uVar.f233130e = arrayList;
        arrayList.add(wVar);
    }
}
