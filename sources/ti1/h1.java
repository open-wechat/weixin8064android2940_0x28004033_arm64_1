package ti1;

import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteTrace;
import java.util.List;

/* loaded from: classes14.dex */
public class h1 implements SQLiteTrace {
    public h1(l1 l1Var) {
    }

    @Override // com.tencent.wcdb.database.SQLiteTrace
    public void onConnectionObtained(SQLiteDatabase sQLiteDatabase, String str, long j16, boolean z16) {
    }

    @Override // com.tencent.wcdb.database.SQLiteTrace
    public void onConnectionPoolBusy(SQLiteDatabase sQLiteDatabase, String str, long j16, boolean z16, List list, List list2) {
        WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcDBEnable(), WXHardCoderJNI.getInstance().getHcDBDelayWrite(), WXHardCoderJNI.getInstance().getHcDBCPU(), WXHardCoderJNI.getInstance().getHcDBIO(), WXHardCoderJNI.getInstance().getHcDBThr() ? rg0.j1.e().c() : 0, WXHardCoderJNI.getInstance().getHcDBTimeoutBusy(), 501, WXHardCoderJNI.getInstance().getHcDBActionWrite(), "MicroMsg.PluginBigBallOfMud");
    }

    @Override // com.tencent.wcdb.database.SQLiteTrace
    public void onDatabaseCorrupted(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // com.tencent.wcdb.database.SQLiteTrace
    public void onSQLExecuted(SQLiteDatabase sQLiteDatabase, String str, int i16, long j16) {
    }
}
