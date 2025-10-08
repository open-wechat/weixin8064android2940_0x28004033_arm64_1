package f02;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Table;
import ht4.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import vz1.m3;
import vz1.y1;
import wq4.dl0;

/* loaded from: classes10.dex */
public class e extends q0 implements m3 {

    /* renamed from: d, reason: collision with root package name */
    public final Database f224796d;

    /* renamed from: e, reason: collision with root package name */
    public final Table f224797e;

    public e(Database database) {
        this.f224796d = database;
        this.f224797e = database.getTable("FavEditInfo", da5.e.f209611b);
    }

    public static d e0(y1 y1Var) {
        if (y1Var == null) {
            return null;
        }
        d dVar = new d(null);
        dVar.f209701a = y1Var.field_localId;
        dVar.f209702b = ca5.a.f(y1Var.field_modItem);
        dVar.f209703c = y1Var.field_time;
        dVar.f209704d = y1Var.field_type;
        dVar.f209705e = y1Var.field_scene;
        return dVar;
    }

    public static y1 q0(d dVar) {
        dl0 dl0Var;
        if (dVar == null) {
            return null;
        }
        y1 y1Var = new y1();
        y1Var.field_localId = dVar.f209701a;
        if (dVar.f224795f != null) {
            dl0Var = dVar.f224795f;
        } else {
            byte[] bArr = dVar.f209702b;
            if (bArr == null) {
                dl0Var = new dl0();
            } else {
                dVar.f224795f = (dl0) ca5.a.e(bArr, dl0.class);
                dl0Var = dVar.f224795f;
            }
        }
        y1Var.field_modItem = dl0Var;
        y1Var.field_time = dVar.f209703c;
        y1Var.field_type = dVar.f209704d;
        y1Var.field_scene = dVar.f209705e;
        return y1Var;
    }

    @Override // vz1.m3
    public boolean A9(y1 y1Var) {
        try {
            long lastInsertRowId = this.f224797e.prepareInsert().value(e0(y1Var)).onFields(da5.e.f209612c, da5.e.f209613d, da5.e.f209614e, da5.e.f209615f, da5.e.f209616g).execute().getLastInsertRowId();
            y1Var.systemRowid = lastInsertRowId;
            doNotify(Long.toString(lastInsertRowId), 2, y1Var);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.Fav.FavEditInfoStorage", "Operation failed: " + e16.getMessage(), null);
            return false;
        }
    }

    @Override // vz1.m3
    public void F0(long j16, int i16) {
        try {
            this.f224797e.deleteObjects(da5.e.f209612c.eq(j16).and(da5.e.f209615f.eq(i16)));
        } catch (Exception e16) {
            m2.e("MicroMsg.Fav.FavEditInfoStorage", "Operation failed: " + e16.getMessage(), null);
        }
    }

    @Override // vz1.m3
    public boolean N3(y1 y1Var, String... strArr) {
        try {
            ca5.a.g(e0(y1Var), this.f224797e, strArr);
            doNotify(Long.toString(y1Var.systemRowid), 2, y1Var);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.Fav.FavEditInfoStorage", "Operation failed: " + e16.getMessage(), null);
            return false;
        }
    }

    @Override // vz1.m3
    public List R2() {
        try {
            List<R> allObjects = this.f224797e.getAllObjects(d.class);
            if (allObjects == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList(allObjects.size());
            Iterator it = allObjects.iterator();
            while (it.hasNext()) {
                arrayList.add(q0((d) it.next()));
            }
            return arrayList;
        } catch (Exception e16) {
            m2.e("MicroMsg.Fav.FavEditInfoStorage", "Operation failed: " + e16.getMessage(), null);
            return Collections.emptyList();
        }
    }

    @Override // vz1.m3
    public y1 n0(long j16, int i16) {
        try {
            return q0((d) this.f224797e.getFirstObject(da5.e.f209612c.eq(j16).and(da5.e.f209615f.eq(i16)), d.class));
        } catch (Exception e16) {
            m2.e("MicroMsg.Fav.FavEditInfoStorage", "Operation failed: " + e16.getMessage(), null);
            return null;
        }
    }
}
