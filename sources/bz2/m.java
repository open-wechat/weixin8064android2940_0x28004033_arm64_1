package bz2;

import android.database.Cursor;
import ht4.i0;
import ht4.l0;

/* loaded from: classes10.dex */
public class m extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f18742e = {l0.getCreateSQLs(l.f18741x, "IPCallRecord")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f18743f = {"*", "rowid"};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f18744d;

    public m(i0 i0Var) {
        super(i0Var, l.f18741x, "IPCallRecord", null);
        this.f18744d = i0Var;
    }

    public void G0(l lVar) {
        if (lVar != null) {
            update(lVar.systemRowid, lVar);
        }
    }

    public Cursor x0(long j16) {
        return this.f18744d.l("IPCallRecord", f18743f, "addressId=?", new String[]{j16 + ""}, null, null, "calltime desc");
    }
}
