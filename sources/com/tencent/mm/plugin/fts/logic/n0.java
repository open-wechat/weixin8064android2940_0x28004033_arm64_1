package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public class n0 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129368q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(v0 v0Var, fs2.t tVar) {
        super(tVar);
        this.f129368q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchCommonChatroomTask";
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        ArrayList arrayListP1 = x8.P1(this.f233105n.f233111c.split(","));
        ls2.b bVar = this.f129368q.f129462g;
        bVar.getClass();
        StringBuffer stringBuffer = new StringBuffer("member IN (");
        for (int i16 = 0; i16 < arrayListP1.size(); i16++) {
            stringBuffer.append("'");
            stringBuffer.append((String) arrayListP1.get(i16));
            stringBuffer.append("'");
            if (i16 != arrayListP1.size() - 1) {
                stringBuffer.append(",");
            }
        }
        stringBuffer.append(")");
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) bVar.f223637f).o(String.format("SELECT member, chatroom, entity_id FROM FTS5ChatRoomMembers, %s WHERE %s AND chatroom = aux_index", bVar.q(), stringBuffer.toString()), null);
        HashMap map = new HashMap();
        while (true) {
            CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
            if (!cursorWrapper.moveToNext()) {
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                ArrayList arrayList = new ArrayList();
                uVar.f233130e = arrayList;
                fs2.w wVar = new fs2.w();
                wVar.f233155o = map;
                arrayList.add(wVar);
                return;
            }
            String string = cursorWrapper.getString(0);
            List arrayList2 = map.containsKey(string) ? (List) map.get(string) : new ArrayList();
            fs2.w wVar2 = new fs2.w();
            wVar2.f233145e = cursorWrapper.getString(1);
            wVar2.f233144d = cursorWrapper.getLong(2);
            arrayList2.add(wVar2);
            map.put(string, arrayList2);
        }
    }
}
