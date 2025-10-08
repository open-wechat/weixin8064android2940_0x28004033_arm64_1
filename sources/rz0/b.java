package rz0;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class b extends ht4.y0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f350876e = {"CREATE TABLE IF NOT EXISTS addr_upload2 ( id int  PRIMARY KEY , md5 text  , peopleid text  , uploadtime long  , realname text  , realnamepyinitial text  , realnamequanpin text  , username text  , nickname text  , nicknamepyinitial text  , nicknamequanpin text  , type int  , moblie text  , email text  , status int  , reserved1 text  , reserved2 text  , reserved3 int  , reserved4 int , lvbuf BLOG , showhead int  ) ", "CREATE INDEX IF NOT EXISTS upload_time_index ON addr_upload2 ( uploadtime ) ", "CREATE INDEX IF NOT EXISTS addr_upload_user_index ON addr_upload2 ( username ) "};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f350877d;

    public b(xu4.a0 a0Var) {
        this.f350877d = a0Var;
        Cursor cursorA = a0Var.a("PRAGMA table_info( addr_upload2 )", null, 2);
        int columnIndex = cursorA.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        boolean z16 = false;
        boolean z17 = false;
        while (cursorA.moveToNext()) {
            if (columnIndex >= 0) {
                String string = cursorA.getString(columnIndex);
                if ("lvbuf".equalsIgnoreCase(string)) {
                    z16 = true;
                } else if ("showhead".equalsIgnoreCase(string)) {
                    z17 = true;
                }
            }
        }
        cursorA.close();
        if (!z16) {
            a0Var.i("addr_upload2", "Alter table addr_upload2 add lvbuf BLOB ");
        }
        if (z17) {
            return;
        }
        a0Var.i("addr_upload2", "Alter table addr_upload2 add showhead int ");
    }

    @Override // ht4.y0
    public boolean f() {
        xu4.a0 a0Var = this.f350877d;
        if (a0Var != null && !a0Var.m()) {
            return true;
        }
        Object[] objArr = new Object[1];
        objArr[0] = a0Var == null ? "null" : Boolean.valueOf(a0Var.m());
        m2.s("MicroMsg.AddrUploadStorage", "shouldProcessEvent db is close :%s", objArr);
        return false;
    }

    public a g(String str) {
        if (x8.K0(str)) {
            return null;
        }
        a aVar = new a();
        StringBuilder sb6 = new StringBuilder("select addr_upload2.id,addr_upload2.md5,addr_upload2.peopleid,addr_upload2.uploadtime,addr_upload2.realname,addr_upload2.realnamepyinitial,addr_upload2.realnamequanpin,addr_upload2.username,addr_upload2.nickname,addr_upload2.nicknamepyinitial,addr_upload2.nicknamequanpin,addr_upload2.type,addr_upload2.moblie,addr_upload2.email,addr_upload2.status,addr_upload2.reserved1,addr_upload2.reserved2,addr_upload2.reserved3,addr_upload2.reserved4,addr_upload2.lvbuf,addr_upload2.showhead from addr_upload2 where addr_upload2.username=\"");
        x8.n(str);
        sb6.append(str);
        sb6.append("\"");
        Cursor cursorA = this.f350877d.a(sb6.toString(), null, 2);
        if (cursorA.moveToFirst()) {
            aVar.b(cursorA);
        }
        cursorA.close();
        return aVar;
    }

    public a h(String str) {
        a aVar = null;
        if (str != null && str.length() > 0) {
            Cursor cursorA = this.f350877d.a("select addr_upload2.id,addr_upload2.md5,addr_upload2.peopleid,addr_upload2.uploadtime,addr_upload2.realname,addr_upload2.realnamepyinitial,addr_upload2.realnamequanpin,addr_upload2.username,addr_upload2.nickname,addr_upload2.nicknamepyinitial,addr_upload2.nicknamequanpin,addr_upload2.type,addr_upload2.moblie,addr_upload2.email,addr_upload2.status,addr_upload2.reserved1,addr_upload2.reserved2,addr_upload2.reserved3,addr_upload2.reserved4,addr_upload2.lvbuf,addr_upload2.showhead from addr_upload2 where addr_upload2.id=" + a.d(str) + "", null, 2);
            if (cursorA.moveToFirst()) {
                aVar = new a();
                aVar.b(cursorA);
            }
            cursorA.close();
        }
        return aVar;
    }

    public int i(String str, a aVar) {
        int iE;
        ContentValues contentValuesC = aVar.c();
        if (contentValuesC.size() > 0) {
            iE = this.f350877d.e("addr_upload2", contentValuesC, "id=?", new String[]{"" + a.d(str)});
        } else {
            iE = 0;
        }
        if (iE > 0) {
            if (aVar.e().equals(str)) {
                b(3, this, str);
            } else {
                b(5, this, str);
                b(2, this, aVar.e());
            }
        }
        return iE;
    }
}
