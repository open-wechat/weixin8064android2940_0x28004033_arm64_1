package rv2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class w extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f350001d = {ht4.l0.getCreateSQLs(u.S, "GameHaowanMedia")};

    public w(ht4.i0 i0Var) {
        super(i0Var, u.S, "GameHaowanMedia", null);
    }

    public u G0(String str) {
        String str2 = String.format("select * from %s where %s=\"%s\"", "GameHaowanMedia", gl.d4.COL_LOCALID, str);
        u uVar = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "get, sql: " + str2, null);
        Cursor cursorRawQuery = rawQuery(str2, new String[0]);
        if (cursorRawQuery == null) {
            return null;
        }
        if (cursorRawQuery.moveToNext()) {
            uVar = new u();
            uVar.convertFrom(cursorRawQuery);
        }
        cursorRawQuery.close();
        return uVar;
    }

    public void x0(LinkedList linkedList) {
        LinkedList linkedList2;
        String str = String.format("select * from %s where %s in %s", "GameHaowanMedia", gl.d4.COL_LOCALID, aw2.f.f(linkedList));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "batchGet, sql: " + str, null);
        Cursor cursorRawQuery = rawQuery(str, new String[0]);
        if (cursorRawQuery == null) {
            linkedList2 = null;
        } else {
            linkedList2 = new LinkedList();
            while (cursorRawQuery.moveToNext()) {
                u uVar = new u();
                uVar.convertFrom(cursorRawQuery);
                linkedList2.add(uVar);
            }
            cursorRawQuery.close();
        }
        if (!x8.L0(linkedList2)) {
            iv4.a.a(new v(this, linkedList2));
        }
        String str2 = String.format("delete from %s where %s in %s", "GameHaowanMedia", gl.d4.COL_LOCALID, aw2.f.f(linkedList));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "batchDelete, sql: " + str2, null);
        execSQL("GameHaowanMedia", str2);
    }
}
