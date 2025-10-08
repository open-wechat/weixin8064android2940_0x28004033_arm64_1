package n44;

import android.database.Cursor;
import ht4.i0;
import ht4.l0;
import kotlin.jvm.internal.o;
import l44.e0;

/* loaded from: classes6.dex */
public final class c extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f308719e = {l0.getCreateSQLs(e0.f295752x, "TeenModeAuthorization")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f308720d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i0 db6) {
        super(db6, e0.f295752x, "TeenModeAuthorization", null);
        o.g(db6, "db");
        this.f308720d = db6;
    }

    public final e0 x0(int i16, String key, long j16) {
        o.g(key, "key");
        e0 e0Var = new e0();
        e0Var.field_businessType = i16;
        e0Var.field_businessKey = key;
        e0Var.field_msgSvrId = j16;
        String str = "select * from TeenModeAuthorization where businessType = " + i16 + " and businessKey = '" + key + "' ";
        if (j16 > 0) {
            str = str + " and msgSvrId = " + j16;
        }
        Cursor cursorJ = this.f308720d.j(str + " order by time desc ", null);
        if (cursorJ.moveToNext()) {
            e0Var.convertFrom(cursorJ);
        }
        cursorJ.close();
        return e0Var;
    }
}
