package n02;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f307911e = {l0.getCreateSQLs(a.G, "FavOffline")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f307912f = new String[0];

    /* renamed from: d, reason: collision with root package name */
    public final i0 f307913d;

    public b(i0 i0Var) {
        super(i0Var, a.G, "FavOffline", f307912f);
        this.f307913d = i0Var;
    }

    public a G0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Cursor cursorL = this.f307913d.l("FavOffline", a.G.f264827c, "url=?", new String[]{str}, null, null, "rowid");
        if (!cursorL.moveToNext()) {
            return null;
        }
        a aVar = new a();
        aVar.convertFrom(cursorL);
        return aVar;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public boolean insert(a aVar) {
        if (aVar == null) {
            return false;
        }
        return super.insert(aVar);
    }

    public boolean R0(a aVar) {
        if (aVar != null) {
            return update(aVar.systemRowid, aVar);
        }
        m2.e("MicroMsg.offline.FavOfflineStorage", "update() item is null", null);
        return false;
    }

    public List x0() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorL = this.f307913d.l("FavOffline", a.G.f264827c, "status!=?", new String[]{"0"}, null, null, "updateTime asc");
        while (cursorL.moveToNext()) {
            a aVar = new a();
            aVar.convertFrom(cursorL);
            arrayList.add(aVar);
        }
        arrayList.size();
        return arrayList;
    }
}
