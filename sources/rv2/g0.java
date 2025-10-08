package rv2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class g0 extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f349819d = {ht4.l0.getCreateSQLs(x.L, "GameHaowanPublishEdition")};

    public g0(ht4.i0 i0Var) {
        super(i0Var, x.L, "GameHaowanPublishEdition", null);
    }

    public LinkedList G0(LinkedList linkedList) {
        String str = String.format("select * from %s where %s in %s", "GameHaowanPublishEdition", "taskId", aw2.f.f(linkedList));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "batchQuery, sql : %s", str);
        Cursor cursorRawQuery = rawQuery(str, new String[0]);
        if (cursorRawQuery == null) {
            return null;
        }
        LinkedList linkedList2 = new LinkedList();
        while (cursorRawQuery.moveToNext()) {
            x xVar = new x();
            xVar.convertFrom(cursorRawQuery);
            linkedList2.add(xVar);
        }
        cursorRawQuery.close();
        return linkedList2;
    }

    public x O0(String str) {
        String str2 = String.format("select * from %s where %s=\"%s\"", "GameHaowanPublishEdition", "taskId", str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "query, sql : %s", str2);
        Cursor cursorRawQuery = rawQuery(str2, new String[0]);
        x xVar = null;
        if (cursorRawQuery == null) {
            return null;
        }
        if (cursorRawQuery.moveToNext()) {
            xVar = new x();
            xVar.convertFrom(cursorRawQuery);
        }
        cursorRawQuery.close();
        return xVar;
    }

    public LinkedList R0(int i16) {
        String str = String.format("select * from %s where %s=%d", "GameHaowanPublishEdition", "publishState", Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "queryAllPublish: %s", str);
        Cursor cursorRawQuery = rawQuery(str, new String[0]);
        if (cursorRawQuery == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        while (cursorRawQuery.moveToNext()) {
            x xVar = new x();
            xVar.convertFrom(cursorRawQuery);
            linkedList.add(xVar);
        }
        cursorRawQuery.close();
        return linkedList;
    }

    public boolean S0(String str, int i16) {
        String str2 = String.format("update %s set %s=%d where %s=\"%s\"", "GameHaowanPublishEdition", "uploadState", Integer.valueOf(i16), "taskId", str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "updateMediaUploadState, sql : %s", str2);
        return execSQL("GameHaowanPublishEdition", str2);
    }

    public boolean d1(String str, int i16) {
        String str2 = String.format("update %s set %s=%d where %s=\"%s\"", "GameHaowanPublishEdition", "mixState", Integer.valueOf(i16), "taskId", str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "updateMixState, sql : %s", str2);
        return execSQL("GameHaowanPublishEdition", str2);
    }

    public boolean e1(String str, int i16) {
        String str2 = String.format("update %s set %s=%d where %s=\"%s\"", "GameHaowanPublishEdition", "publishState", Integer.valueOf(i16), "taskId", str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "updatePublishState, sql : %s", str2);
        return execSQL("GameHaowanPublishEdition", str2);
    }

    public void x0(LinkedList linkedList) {
        LinkedList linkedListG0 = G0(linkedList);
        if (linkedListG0 != null) {
            Iterator it = linkedListG0.iterator();
            while (it.hasNext()) {
                x xVar = (x) it.next();
                if (!x8.K0(xVar.field_localIdList)) {
                    ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).aa().x0(aw2.f.G(xVar.field_localIdList));
                }
            }
            String str = String.format("delete from %s where %s in %s", "GameHaowanPublishEdition", "taskId", aw2.f.f(linkedList));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "batchDelete, sql : %s", str);
            execSQL("GameHaowanPublishEdition", str);
        }
    }
}
