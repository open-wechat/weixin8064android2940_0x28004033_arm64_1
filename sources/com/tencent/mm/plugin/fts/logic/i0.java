package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class i0 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129327q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(v0 v0Var, fs2.t tVar) {
        super(tVar);
        this.f129327q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchChatroomInMemberTask";
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        Cursor cursorO;
        super.p(uVar);
        ls2.b bVar = this.f129327q.f129462g;
        String str = this.f233105n.f233112d;
        fs2.q qVar = uVar.f233129d;
        bVar.getClass();
        if (qVar.a()) {
            cursorO = new xu4.d();
        } else {
            String strF = qVar.f();
            cursorO = ((com.tencent.mm.plugin.fts.o) bVar.f223637f).o(String.format("SELECT aux_index FROM %s NOT INDEXED JOIN (SELECT docid, aux_index, timestamp FROM %s NOT INDEXED JOIN FTS5ChatRoomMembers ON (aux_index = chatroom) WHERE member=?) as temp ON (%s.rowid = temp.docid) WHERE %s MATCH '%s' ORDER BY -timestamp;", bVar.o(), bVar.q(), bVar.o(), bVar.o(), strF), new String[]{str});
        }
        HashSet hashSet = new HashSet();
        uVar.f233130e = new ArrayList();
        while (cursorO.moveToNext()) {
            fs2.w wVar = new fs2.w();
            String string = cursorO.getString(0);
            wVar.f233145e = string;
            if (hashSet.add(string)) {
                uVar.f233130e.add(wVar);
            }
        }
        cursorO.close();
        uVar.f233128c = 0;
    }
}
