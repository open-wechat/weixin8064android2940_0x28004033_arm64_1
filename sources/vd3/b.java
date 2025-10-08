package vd3;

import android.database.Cursor;
import ht4.f0;
import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f380971e = {l0.getCreateSQLs(a.f380970r, "OrderCommonMsgXml")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f380972d;

    public b(i0 i0Var) {
        super(i0Var, a.f380970r, "OrderCommonMsgXml", null);
        this.f380972d = i0Var;
    }

    @Override // ht4.l0
    public Cursor getAll() {
        return this.f380972d.j("select * from OrderCommonMsgXml order by msgId desc", null);
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(f0 f0Var) {
        return super.insert((a) f0Var);
    }

    @Override // ht4.l0, ht4.g0
    public boolean update(f0 f0Var, String[] strArr) {
        return super.update((a) f0Var, strArr);
    }
}
