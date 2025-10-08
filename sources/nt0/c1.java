package nt0;

import android.database.Cursor;

/* loaded from: classes7.dex */
public abstract class c1 {
    public static int a() {
        int i16 = 0;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BottleConversationLogic", "get Bottle Total Conversation Unread, but has not set uin", null);
            return 0;
        }
        com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        q3VarGa.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "get bottle total conversation unread sql is %s", "select count(*) from rbottleconversation where unReadCount > 0");
        Cursor cursorJ = q3VarGa.f183699d.j("select count(*) from rbottleconversation where unReadCount > 0", null);
        if (cursorJ != null && cursorJ.getCount() > 0) {
            cursorJ.moveToFirst();
            i16 = cursorJ.getInt(0);
        }
        if (cursorJ != null) {
            cursorJ.close();
        }
        return i16;
    }
}
