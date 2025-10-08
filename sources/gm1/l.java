package gm1;

import android.database.Cursor;

/* loaded from: classes13.dex */
public class l extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f254461e = {ht4.l0.getCreateSQLs(k.D1, "CardMsgInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f254462d;

    public l(ht4.i0 i0Var) {
        super(i0Var, k.D1, "CardMsgInfo", null);
        this.f254462d = i0Var;
    }

    @Override // ht4.l0
    public Cursor getAll() {
        return this.f254462d.j("select * from CardMsgInfo order by time desc", null);
    }

    public int x0() {
        Cursor cursorA = this.f254462d.a(" select count(*) from CardMsgInfo where read_state = ? ", new String[]{"1"}, 2);
        if (cursorA == null) {
            return 0;
        }
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }
}
