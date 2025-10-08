package com.tencent.mm.plugin.dbbackup;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.wcdb.database.SQLiteDatabase;
import rg0.j1;

/* loaded from: classes10.dex */
public class k implements n3 {
    public k(b bVar) {
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        SQLiteDatabase sQLiteDatabaseR = j1.u().f345459f.r();
        int i16 = message.what;
        if (i16 == 1) {
            sQLiteDatabaseR.beginTransaction();
            return true;
        }
        if (i16 != 2) {
            return false;
        }
        sQLiteDatabaseR.endTransaction();
        return true;
    }
}
