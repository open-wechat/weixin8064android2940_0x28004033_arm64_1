package defpackage;

import com.tencent.wcdb.database.SQLiteException;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import rg0.j1;
import xu4.a0;

/* loaded from: classes2.dex */
public final class s {
    public s(i iVar) {
    }

    public final t a() {
        a0 a0Var = new a0();
        String str = j1.u().h() + "UniComment.db";
        s sVar = t.f360018f;
        HashMap map = new HashMap();
        map.put(Integer.valueOf(t.f360020h.hashCode()), r.f341263a);
        if (a0Var.x(str, map, true, true)) {
            return new t(a0Var);
        }
        throw new SQLiteException("db init failed");
    }
}
