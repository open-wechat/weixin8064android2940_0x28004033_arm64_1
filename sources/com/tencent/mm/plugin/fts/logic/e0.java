package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes9.dex */
public class e0 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129291q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(v0 v0Var, fs2.t tVar) {
        super(tVar);
        this.f129291q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "QueryRecommendLabelByCommonChatroomTask";
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        super.p(uVar);
        ls2.b bVar = this.f129291q.f129462g;
        String str = this.f233105n.f233111c;
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) bVar.f223637f).o("SELECT\n    l.label_id,\n    COUNT(DISTINCT m.member) AS user_count,\n    (SELECT COUNT(DISTINCT chatroom) FROM FTS5ChatRoomMembers) AS total_chatrooms,\n    (SELECT COUNT(DISTINCT member) FROM FTS5ChatRoomMembers) AS total_members,\n    (SELECT COUNT(DISTINCT chatroom) FROM FTS5ChatRoomMembers WHERE member = ?) AS member_chatroom_count,\n    (SELECT COUNT(DISTINCT m.member) FROM FTS5ChatRoomMembers m\n     INNER JOIN (\n         SELECT chatroom\n         FROM FTS5ChatRoomMembers\n         WHERE member = ?\n         GROUP BY chatroom\n     ) g ON m.chatroom = g.chatroom\n     INNER JOIN FTS5ContactLabels l ON m.member = l.user\n     WHERE m.member != ?) AS labeled_member_count\nFROM FTS5ChatRoomMembers m\nINNER JOIN (\n    SELECT chatroom\n    FROM FTS5ChatRoomMembers\n    WHERE member = ?\n    GROUP BY chatroom\n) g ON m.chatroom = g.chatroom\nINNER JOIN FTS5ContactLabels l ON m.member = l.user\nWHERE m.member != ?\nGROUP BY l.label_id\nORDER BY user_count DESC;", new String[]{str, str, str, str, str});
        CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "cursor getColumnNames: %s", Arrays.toString(cursorWrapper.getColumnNames()));
        uVar.f233130e = new ArrayList();
        while (cursorWrapper.moveToNext()) {
            if (cursorWrapper.getColumnCount() >= 6) {
                fs2.w wVar = new fs2.w();
                wVar.f233152l = new String[]{cursorWrapper.getString(0), cursorWrapper.getString(1), cursorWrapper.getString(2), cursorWrapper.getString(3), cursorWrapper.getString(4), cursorWrapper.getString(5)};
                uVar.f233130e.add(wVar);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "cursor find: label_id=%s, user_count=%s", cursorWrapper.getString(0), cursorWrapper.getString(1));
        }
        ((com.tencent.mm.plugin.fts.e) cursorO).close();
        uVar.f233128c = 0;
    }
}
