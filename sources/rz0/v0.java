package rz0;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;

/* loaded from: classes7.dex */
public class v0 extends ht4.q0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f351028e = {"CREATE TABLE IF NOT EXISTS invitefriendopen ( username text  PRIMARY KEY , friendtype int  , updatetime int  , reserved1 int  , reserved2 int  , reserved3 text  , reserved4 text  ) "};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f351029d;

    public v0(xu4.a0 a0Var) {
        this.f351029d = a0Var;
    }

    public boolean e0(String str) {
        StringBuilder sb6 = new StringBuilder("select invitefriendopen.username,invitefriendopen.friendtype,invitefriendopen.updatetime,invitefriendopen.reserved1,invitefriendopen.reserved2,invitefriendopen.reserved3,invitefriendopen.reserved4 from invitefriendopen   where invitefriendopen.username = \"");
        String str2 = "" + str;
        x8.n(str2);
        sb6.append(str2);
        sb6.append("\"");
        Cursor cursorA = this.f351029d.a(sb6.toString(), null, 2);
        boolean zMoveToFirst = cursorA.moveToFirst();
        cursorA.close();
        return zMoveToFirst;
    }

    public boolean q0(u0 u0Var) {
        String str = u0Var.f351020a;
        if (str == null) {
            str = "";
        }
        boolean zE0 = e0(str);
        xu4.a0 a0Var = this.f351029d;
        if (!zE0) {
            u0Var.f351025f = -1;
            return ((int) a0Var.y("invitefriendopen", d4.COL_USERNAME, u0Var.a(), false)) != -1;
        }
        u0Var.f351025f = -1;
        ContentValues contentValuesA = u0Var.a();
        String str2 = u0Var.f351020a;
        return a0Var.e("invitefriendopen", contentValuesA, "username=?", new String[]{str2 != null ? str2 : ""}) > 0;
    }
}
