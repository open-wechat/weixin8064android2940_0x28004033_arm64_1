package os1;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import hx.r1;

/* loaded from: classes9.dex */
public class b extends l0 implements r1 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f322118d = {l0.getCreateSQLs(a.f322117f2, "FileDownloadInfo"), "CREATE INDEX IF NOT EXISTS filedownloadinfo_appId  on FileDownloadInfo  (  appId )", "CREATE INDEX IF NOT EXISTS filedownloadinfo_status  on FileDownloadInfo  (  status )"};

    public b(i0 i0Var) {
        super(i0Var, a.f322117f2, "FileDownloadInfo", null);
    }

    public a G0(String str) {
        a aVar = null;
        if (x8.K0(str)) {
            m2.e("MicroMsg.FileDownloadInfoStorage", "appId is null", null);
            return null;
        }
        Cursor cursorRawQuery = rawQuery("select * from FileDownloadInfo where appId=? or rawAppId=?", str, str);
        if (cursorRawQuery == null) {
            return null;
        }
        if (cursorRawQuery.moveToFirst()) {
            aVar = new a();
            aVar.convertFrom(cursorRawQuery);
        }
        cursorRawQuery.close();
        return aVar;
    }

    public a O0(long j16) {
        a aVar = null;
        if (j16 < 0) {
            m2.e("MicroMsg.FileDownloadInfoStorage", "download id is not avaiable", null);
            return null;
        }
        Cursor cursorRawQuery = rawQuery("select * from FileDownloadInfo where downloadId=" + j16, new String[0]);
        if (cursorRawQuery == null) {
            return null;
        }
        if (cursorRawQuery.moveToFirst()) {
            aVar = new a();
            aVar.convertFrom(cursorRawQuery);
        }
        cursorRawQuery.close();
        return aVar;
    }

    public boolean x0() {
        return execSQL("FileDownloadInfo", "delete from FileDownloadInfo");
    }
}
