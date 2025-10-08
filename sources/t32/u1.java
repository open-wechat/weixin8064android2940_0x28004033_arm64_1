package t32;

import android.database.Cursor;
import com.tencent.mm.plugin.finder.storage.md0;
import com.tencent.mm.plugin.finder.storage.w40;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public final class u1 {

    /* renamed from: a, reason: collision with root package name */
    public static final u1 f360527a = new u1();

    public final boolean a(int i16) {
        w40 w40VarAe = ((w6) bv4.n0.c(w6.class)).ae();
        String str = "DELETE FROM " + w40VarAe.getTableName() + " WHERE type = " + i16;
        boolean zExecSQL = w40VarAe.execSQL(w40VarAe.getTableName(), str);
        m2.j("Finder.NewXmlDataLogic", "clearAll sql: " + str + ", success: " + zExecSQL, null);
        return zExecSQL;
    }

    public final boolean b(int i16, long j16) {
        w40 w40VarAe = ((w6) bv4.n0.c(w6.class)).ae();
        String str = "DELETE FROM " + w40VarAe.getTableName() + " WHERE type = " + i16 + " AND createTime < " + j16;
        boolean zExecSQL = w40VarAe.execSQL(w40VarAe.getTableName(), str);
        m2.j("Finder.NewXmlDataLogic", "clearBeforeTime sql: " + str + ", success: " + zExecSQL, null);
        return zExecSQL;
    }

    public final List c(int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        LinkedList linkedList;
        w40 w40VarAe = ((w6) bv4.n0.c(w6.class)).ae();
        String str = "SELECT * FROM " + w40VarAe.getTableName() + " WHERE type = " + i16 + " ORDER BY createTime ASC";
        Cursor cursorRawQuery = w40VarAe.rawQuery(str, new String[0]);
        if (cursorRawQuery != null) {
            linkedList = new LinkedList();
            while (cursorRawQuery.moveToNext()) {
                try {
                    ht4.f0 f0Var = (ht4.f0) md0.class.newInstance();
                    f0Var.convertFrom(cursorRawQuery);
                    linkedList.add(f0Var);
                } finally {
                }
            }
            ai5.b.a(cursorRawQuery, null);
        } else {
            linkedList = new LinkedList();
        }
        m2.j("Finder.NewXmlDataLogic", "queryAll sql: " + str + ", size: " + linkedList.size(), null);
        return linkedList;
    }

    public final boolean d(String localId) {
        kotlin.jvm.internal.o.g(localId, "localId");
        w40 w40VarAe = ((w6) bv4.n0.c(w6.class)).ae();
        String str = "DELETE FROM " + w40VarAe.getTableName() + " WHERE localId = " + localId;
        boolean zExecSQL = w40VarAe.execSQL(w40VarAe.getTableName(), str);
        m2.j("Finder.NewXmlDataLogic", "removeById sql: " + str + ", success: " + zExecSQL, null);
        return zExecSQL;
    }
}
