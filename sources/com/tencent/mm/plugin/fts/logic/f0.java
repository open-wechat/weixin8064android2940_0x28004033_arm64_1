package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class f0 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129306q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(v0 v0Var, fs2.t tVar) {
        super(tVar);
        this.f129306q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchChatroomByMemberTask";
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        super.p(uVar);
        ls2.b bVar = this.f129306q.f129462g;
        String str = this.f233105n.f233111c;
        String str2 = String.format("SELECT aux_index FROM %s NOT INDEXED JOIN FTS5ChatRoomMembers ON (aux_index = chatroom) WHERE member=? AND subtype=38 AND type=131075 ORDER BY timestamp desc", bVar.q());
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) bVar.f223637f).o(str2, new String[]{str});
        uVar.f233130e = new ArrayList();
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                uVar.f233128c = 0;
                return;
            } else {
                fs2.w wVar = new fs2.w();
                wVar.f233145e = cursorWrapper.getString(0);
                uVar.f233130e.add(wVar);
            }
        }
    }
}
