package co3;

import android.database.Cursor;
import ht4.i0;
import ht4.l0;

/* loaded from: classes10.dex */
public class a extends l0 {

    /* renamed from: e */
    public static final String[] f25581e = {l0.getCreateSQLs(ln3.a.f298858x, "ScanHistoryItem")};

    /* renamed from: d */
    public final i0 f25582d;

    public a(i0 i0Var) {
        super(i0Var, ln3.a.f298858x, "ScanHistoryItem", null);
        this.f25582d = i0Var;
    }

    @Override // ht4.l0
    public Cursor getAll() {
        return this.f25582d.j("select * from ScanHistoryItem order by ScanTime desc", null);
    }
}
