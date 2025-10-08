package hb5;

import android.database.Cursor;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class d implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList;
        m.b bVar = m.a.f301578a;
        bVar.getClass();
        if (j.f260490b.f260482p) {
            n.a aVar = bVar.f301580b;
            aVar.getClass();
            synchronized (n.a.f307870e) {
                arrayList = new ArrayList();
                Cursor cursorQuery = null;
                try {
                    try {
                        cursorQuery = aVar.a().query("lookupDB", null, null, null, null, null, null);
                        if (cursorQuery != null && cursorQuery.getCount() > 0) {
                            cursorQuery.moveToFirst();
                            do {
                                arrayList.add(new n.b(cursorQuery.getString(cursorQuery.getColumnIndex("host")), c.a.f(cursorQuery.getBlob(cursorQuery.getColumnIndex("result")))));
                            } while (cursorQuery.moveToNext());
                        }
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e16) {
                                g.b.c("cursor close error " + e16, new Object[0]);
                            }
                        }
                    } finally {
                    }
                } catch (Exception e17) {
                    g.b.c("read from db fail " + e17, new Object[0]);
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception e18) {
                            g.b.c("cursor close error " + e18, new Object[0]);
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                n.b bVar2 = (n.b) it.next();
                ((ConcurrentHashMap) bVar.f301579a).put(bVar2.f307872a, bVar2.f307873b);
                mb5.a aVar2 = (mb5.a) bVar2.f307873b.f288287e;
                if (aVar2 == null || SystemClock.elapsedRealtime() > aVar2.f303803p) {
                    arrayList2.add(bVar2.f307872a);
                }
            }
            bVar.f301580b.b((String[]) arrayList2.toArray(new String[arrayList2.size()]));
        }
    }
}
