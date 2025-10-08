package dd2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import gl.d4;
import gl.f7;
import ht4.e0;
import ht4.i0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nt0.w1;
import ph5.d0;

/* loaded from: classes4.dex */
public abstract class z extends y52.j {

    /* renamed from: d */
    public final i0 f210276d;

    /* renamed from: e */
    public final String f210277e;

    /* renamed from: f */
    public final u2 f210278f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(i0 db6, String table) {
        super(db6, z52.n.f441983r, table, f7.f249429h);
        kotlin.jvm.internal.o.g(db6, "db");
        kotlin.jvm.internal.o.g(table, "table");
        e0 e0Var = z52.n.f441983r;
        this.f210276d = db6;
        this.f210277e = table;
        this.f210278f = new u2(100);
    }

    @Override // y52.j
    public z52.n G0(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        u2 u2Var = this.f210278f;
        z52.n nVar = (z52.n) u2Var.get(id6);
        StringBuilder sb6 = new StringBuilder("selectResource id:");
        sb6.append(id6);
        sb6.append(",resource:");
        sb6.append(nVar != null ? nVar.field_md5 : null);
        sb6.append(",cache size:");
        sb6.append(u2Var.size());
        m2.j(this.f210277e, sb6.toString(), null);
        return nVar;
    }

    public List O0() {
        Collection collectionValues = this.f210278f.values();
        kotlin.jvm.internal.o.f(collectionValues, "values(...)");
        Collection collection = collectionValues;
        ArrayList arrayList = new ArrayList(d0.q(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((z52.n) it.next());
        }
        return arrayList;
    }

    public void R0() {
        u2 u2Var = this.f210278f;
        boolean zIsEmpty = u2Var.p().isEmpty();
        String str = this.f210277e;
        if (zIsEmpty) {
            Cursor cursorA = this.f210276d.a("SELECT * FROM " + str, null, 2);
            while (cursorA.moveToNext()) {
                z52.n nVar = new z52.n();
                nVar.convertFrom(cursorA);
                u2Var.put(nVar.field_id, nVar);
            }
            cursorA.close();
        }
        m2.j(str, "initResource: " + w1.s() + ", isEmpty:" + zIsEmpty + ", cache size:" + u2Var.size(), null);
    }

    public void S0() {
        u2 u2Var = this.f210278f;
        Set setP = u2Var.p();
        kotlin.jvm.internal.o.f(setP, "entrySet(...)");
        Iterator it = setP.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String str = this.f210277e;
            if (!zHasNext) {
                m2.j(str, "saveResource finish size:" + u2Var.size() + '!', null);
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            kotlin.jvm.internal.o.f(key, "<get-key>(...)");
            Object value = entry.getValue();
            kotlin.jvm.internal.o.f(value, "<get-value>(...)");
            z52.n nVar = (z52.n) value;
            i0 i0Var = this.f210276d;
            Cursor cursorA = i0Var.a("SELECT * FROM " + str + " where " + str + ".id=" + ((String) key), null, 2);
            boolean zMoveToNext = cursorA.moveToNext();
            boolean z16 = !zMoveToNext;
            cursorA.close();
            m2.j(str, "saveCache " + nVar.field_id + ',' + nVar.field_md5 + ",needReplace:" + zMoveToNext + ", needInsert:" + z16 + ", result:" + (zMoveToNext ? replace(nVar) : z16 && i0Var.c(str, d4.COL_ID, nVar.convertTo()) > 0), null);
        }
    }

    @Override // y52.j
    public void x0(String id6, String path, String md52) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(md52, "md5");
        u2 u2Var = this.f210278f;
        z52.n nVar = new z52.n();
        nVar.field_id = id6;
        nVar.field_path = path;
        nVar.field_md5 = md52;
        u2Var.put(id6, nVar);
        m2.j(this.f210277e, "insertResource id:" + id6 + ",path:" + path + ",md5:" + md52 + ",cache size:" + u2Var.size(), null);
    }
}
