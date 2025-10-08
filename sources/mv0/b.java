package mv0;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;

/* loaded from: classes7.dex */
public class b extends ht4.q0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f307170e = {"CREATE TABLE IF NOT EXISTS chattingbginfo ( username text  PRIMARY KEY , bgflag int  , path text  , reserved1 text  , reserved2 text  , reserved3 int  , reserved4 int  ) "};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f307171d;

    public b(xu4.a0 a0Var) {
        this.f307171d = a0Var;
    }

    public a e0(String str) {
        a aVar = null;
        m2.j("MicroMsg.ChattingBgInfoStorage", "getByUsername() called with: username = [" + str + "]", null);
        StringBuilder sb6 = new StringBuilder("select chattingbginfo.username,chattingbginfo.bgflag,chattingbginfo.path,chattingbginfo.reserved1,chattingbginfo.reserved2,chattingbginfo.reserved3,chattingbginfo.reserved4 from chattingbginfo   where chattingbginfo.username = \"");
        String str2 = "" + str;
        x8.n(str2);
        sb6.append(str2);
        sb6.append("\"");
        Cursor cursorA = this.f307171d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            aVar = new a();
            aVar.f307162a = cursorA.getString(0);
            aVar.f307163b = cursorA.getInt(1);
            aVar.f307164c = cursorA.getString(2);
            aVar.f307165d = cursorA.getString(3);
            aVar.f307166e = cursorA.getString(4);
            aVar.f307167f = cursorA.getInt(5);
            aVar.f307168g = cursorA.getInt(6);
        }
        cursorA.close();
        return aVar;
    }

    public boolean q0(a aVar) {
        m2.j("MicroMsg.ChattingBgInfoStorage", "insert() called with: chattingbginfo = [" + aVar + "]", null);
        if (aVar == null) {
            return false;
        }
        aVar.f307169h = -1;
        if (((int) this.f307171d.y("chattingbginfo", d4.COL_USERNAME, aVar.a(), false)) == -1) {
            return false;
        }
        String str = aVar.f307162a;
        if (str == null) {
            str = "";
        }
        doNotify(str);
        return true;
    }

    public boolean s0(a aVar) {
        m2.j("MicroMsg.ChattingBgInfoStorage", "update() called with: info = [" + aVar + "]", null);
        nh5.a.g(null, aVar != null);
        ContentValues contentValuesA = aVar.a();
        if (contentValuesA.size() > 0) {
            String str = aVar.f307162a;
            if (str == null) {
                str = "";
            }
            if (this.f307171d.e("chattingbginfo", contentValuesA, "username= ?", new String[]{str}) > 0) {
                String str2 = aVar.f307162a;
                doNotify(str2 != null ? str2 : "");
                return true;
            }
        }
        return false;
    }
}
