package xu4;

import com.tencent.wcdb.database.SQLiteAsyncCheckpointer;
import com.tencent.wcdb.database.SQLiteDatabase;

/* loaded from: classes10.dex */
public class g extends SQLiteAsyncCheckpointer {
    @Override // com.tencent.wcdb.database.SQLiteAsyncCheckpointer
    public void onCheckpointResult(SQLiteDatabase sQLiteDatabase, int i16, int i17, long j16) {
        int i18 = i16 == i17 ? 18 : 21;
        f.f427810s.b(i18 + 1, i18 + 2, j16);
        sQLiteDatabase.getPath();
    }
}
