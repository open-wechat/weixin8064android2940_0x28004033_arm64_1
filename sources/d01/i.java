package d01;

import android.database.Cursor;
import ht4.f0;
import ht4.i0;
import ht4.l0;
import java.util.LinkedList;
import java.util.List;
import xu4.a0;

/* loaded from: classes4.dex */
public class i extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f207329e = {l0.getCreateSQLs(h.f207328v, "SafeDeviceInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final a0 f207330d;

    public i(i0 i0Var) {
        super(i0Var, h.f207328v, "SafeDeviceInfo", null);
        if (i0Var instanceof a0) {
            this.f207330d = (a0) i0Var;
        }
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(f0 f0Var) {
        return super.insert((h) f0Var);
    }

    @Override // ht4.l0
    public boolean replace(f0 f0Var) {
        return super.replace((h) f0Var);
    }

    public List x0() {
        LinkedList linkedList = new LinkedList();
        if (getCount() > 0) {
            Cursor all = super.getAll();
            while (all.moveToNext()) {
                h hVar = new h();
                hVar.convertFrom(all);
                linkedList.add(hVar);
            }
            all.close();
        }
        return linkedList;
    }
}
