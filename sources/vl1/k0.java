package vl1;

import android.content.ContentValues;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.database.SQLiteDatabase;
import gl.d4;
import java.util.concurrent.Callable;
import rg0.j1;

/* loaded from: classes10.dex */
public final class k0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f384246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f384247e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f384248f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f384249g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f384250h;

    public k0(long j16, String str, String str2, String str3, long j17) {
        this.f384246d = j16;
        this.f384247e = str;
        this.f384248f = str2;
        this.f384249g = str3;
        this.f384250h = j17;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        StringBuilder sb6 = new StringBuilder("migrateFromDownload2Attachment, rowid=");
        long j16 = this.f384246d;
        sb6.append(j16);
        sb6.append(", filePath=");
        String str = this.f384247e;
        sb6.append(str);
        sb6.append(", newAttachmentName = ");
        String str2 = this.f384248f;
        sb6.append(str2);
        sb6.append(", indexFileName = ");
        String str3 = this.f384249g;
        sb6.append(str3);
        m2.j("MicroMsg.DuplicateFileLinkifyLogic", sb6.toString(), null);
        String strD = m0.f384259a.d(str, "_backup");
        r4.G().putBoolean("DownloadMigrationError", true);
        xl1.i iVar = m0.f384260b;
        SQLiteDatabase sQLiteDatabaseR = iVar.f424677d.r();
        ContentValues contentValues = new ContentValues();
        contentValues.put("originalPath", str);
        contentValues.put("targetPath", str2);
        contentValues.put("status", (Integer) 0);
        contentValues.put("indexRowId", Long.valueOf(j16));
        long j17 = this.f384250h;
        contentValues.put("msgId", Long.valueOf(j17));
        long jInsert = sQLiteDatabaseR.insert("WxFileIndexDownloadMigration", d4.COL_ID, contentValues);
        if (w6.d(str, strD, false) < 0) {
            return -101;
        }
        iVar.F3(jInsert, 1);
        if (!w6.y(strD, str2, true)) {
            return -102;
        }
        iVar.F3(jInsert, 2);
        try {
            j1.u().f345459f.r().execSQL("UPDATE appattach SET fileFullPath=? WHERE msgInfoId=?", new Object[]{str2, Long.valueOf(j17)});
            iVar.F3(jInsert, 3);
            x.f384279a.l().I3(j16, str3);
            iVar.F3(jInsert, 4);
            if (!w6.h(str)) {
                return -105;
            }
            iVar.F3(jInsert, 200);
            r4.G().putBoolean("DownloadMigrationError", false);
            return 200;
        } catch (Exception unused) {
            return -103;
        }
    }
}
