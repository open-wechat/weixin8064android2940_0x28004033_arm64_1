package o53;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.a7;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public class m implements Runnable {
    public m(r rVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        a7 a7Var = (a7) ((u1) ((i3) j1.s(i3.class))).Ba();
        a7Var.getClass();
        Cursor cursorJ = a7Var.f183230d.j(String.format("select count(rowid) from %s", "FriendUser"), null);
        int i16 = 0;
        if (cursorJ != null && cursorJ.moveToFirst()) {
            i16 = cursorJ.getInt(0);
            cursorJ.close();
            m2.j("MicroMsg.FriendUserStorage", "#recordCnts#, count:" + i16, null);
        }
        a7 a7Var2 = (a7) ((u1) ((i3) j1.s(i3.class))).Ba();
        a7Var2.getClass();
        int iDelete = a7Var2.f183230d.delete("FriendUser", "(modifyTime< ?)", new String[]{"" + (System.currentTimeMillis() - (7 * 86400000))});
        if (iDelete > 0) {
            a7Var2.doNotify();
        }
        m2.j("MicroMsg.FriendUserStorage", "#Clear Records#, result:" + iDelete, null);
        g0.INSTANCE.c(20460, Integer.valueOf(i16), Integer.valueOf(iDelete));
    }
}
