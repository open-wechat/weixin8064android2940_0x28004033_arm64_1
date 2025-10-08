package xs1;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.downloader.api.g;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import rg0.j1;
import rg0.m;
import ss1.t;

/* loaded from: classes4.dex */
public abstract class b {
    public static LinkedList a() {
        LinkedList linkedList = null;
        if (b() == null) {
            return null;
        }
        c cVarB = b();
        cVarB.getClass();
        Cursor cursorRawQuery = cVarB.rawQuery(String.format("select * from %s order by %s desc", "DownloadTaskItem", "modifyTime"), new String[0]);
        if (cursorRawQuery != null) {
            linkedList = new LinkedList();
            while (cursorRawQuery.moveToNext()) {
                a aVar = new a();
                aVar.convertFrom(cursorRawQuery);
                linkedList.add(aVar);
            }
            cursorRawQuery.close();
        }
        return linkedList;
    }

    public static c b() {
        if (j1.b().m()) {
            j1.b();
            if (!m.s()) {
                if (n0.c(g.class) == null) {
                    m2.e("MicroMsg.DownloadTaskItemDbHelp", "service not ready", null);
                    return null;
                }
                t tVar = (t) ((ts1.t) n0.c(ts1.t.class));
                if (tVar.f358627d == null) {
                    synchronized (tVar) {
                        if (tVar.f358627d == null) {
                            tVar.f358627d = new c(j1.u().f345459f);
                        }
                    }
                }
                return tVar.f358627d;
            }
        }
        m2.e("MicroMsg.DownloadTaskItemDbHelp", "no user login", null);
        return null;
    }

    public static boolean c(String str, int i16) {
        if (b() == null) {
            return false;
        }
        a aVar = new a();
        aVar.field_appId = str;
        aVar.field_status = i16;
        aVar.field_modifyTime = System.currentTimeMillis();
        return b().update(aVar, new String[0]);
    }
}
