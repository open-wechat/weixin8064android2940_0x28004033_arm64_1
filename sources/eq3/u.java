package eq3;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class u extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f223179e = {"CREATE INDEX IF NOT EXISTS  shakemessage_status_index ON shakemessage ( status )", "CREATE INDEX IF NOT EXISTS shakemessage_type_index ON shakemessage ( type )"};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f223180f = {ht4.l0.getCreateSQLs(t.L, "shakemessage")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f223181d;

    public u(ht4.i0 i0Var) {
        super(i0Var, t.L, "shakemessage", f223179e);
        this.f223181d = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public boolean insert(t tVar) {
        if (tVar == null) {
            m2.e("MicroMsg.ShakeMessageStorage", "insert fail, shakeMsg is null", null);
            return false;
        }
        if (!super.insert(tVar)) {
            return false;
        }
        doNotify(tVar.systemRowid + "");
        return true;
    }

    public int x0() {
        Cursor cursorA = this.f223181d.a("select count(*) from " + getTableName() + " where status != 1", null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        if (i16 > 0) {
            return i16;
        }
        return 0;
    }
}
