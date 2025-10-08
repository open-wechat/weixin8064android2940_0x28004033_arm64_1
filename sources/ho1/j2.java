package ho1;

import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteException;

/* loaded from: classes7.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f263670d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(String str) {
        super(0);
        this.f263670d = str;
    }

    @Override // di5.a
    public Object invoke() {
        SQLiteDatabase sQLiteDatabaseR = vl1.x.f384279a.l().f424677d.r();
        String str = this.f263670d;
        Object[] objArr = {str};
        try {
            try {
                sQLiteDatabaseR.beginTransaction();
                sQLiteDatabaseR.execSQL("INSERT OR IGNORE INTO WxFileIndexRefresh SELECT rowId FROM WxFileIndex3 WHERE linkUUID IN (SELECT linkUUID FROM WxFileIndex3 WHERE username = ?)", objArr);
                sQLiteDatabaseR.execSQL("DELETE FROM WxFileIndexRefresh WHERE indexRowId IN (SELECT rowId FROM WxFileIndex3 WHERE username = ?)", objArr);
                sQLiteDatabaseR.execSQL("DELETE FROM WxFileIndex3 WHERE username = ?", objArr);
                sQLiteDatabaseR.setTransactionSuccessful();
            } finally {
                try {
                    sQLiteDatabaseR.endTransaction();
                } catch (RuntimeException unused) {
                }
            }
        } catch (SQLiteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxFileIndexStorage", e16, "Cannot delete WxFileIndex of user: " + str, new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
