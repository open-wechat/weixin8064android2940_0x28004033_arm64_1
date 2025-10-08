package im2;

import android.database.Cursor;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.m30;
import dz0.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class o implements n {
    @Override // im2.n
    public List a() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((w6) bv4.n0.c(w6.class)).jd().O0().iterator();
        while (it.hasNext()) {
            q.b(q.f271016a, (FinderItem) it.next(), arrayList);
        }
        m30 m30VarJd = ((w6) bv4.n0.c(w6.class)).jd();
        m30VarJd.getClass();
        ArrayList arrayList2 = new ArrayList();
        Cursor cursorA = m30VarJd.f120019f.a("SELECT * FROM FinderFeedItem  WHERE localFlag IN (64);", null, 2);
        while (cursorA.moveToNext()) {
            FinderItem finderItem = new FinderItem();
            finderItem.convertFrom(cursorA);
            arrayList2.add(finderItem);
        }
        cursorA.close();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            q.b(q.f271016a, (FinderItem) it5.next(), arrayList);
        }
        return arrayList;
    }

    @Override // im2.n
    public String name() {
        return "unsentFileClaimer";
    }
}
