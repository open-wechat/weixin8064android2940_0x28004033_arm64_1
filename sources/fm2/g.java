package fm2;

import com.tencent.wcdb.database.SQLiteException;
import java.util.HashMap;
import rg0.j1;
import xu4.a0;

/* loaded from: classes2.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final h a() {
        a0 a0Var = new a0();
        String str = j1.u().h() + "UniComment.db";
        g gVar = h.f231783f;
        HashMap map = new HashMap();
        map.put(Integer.valueOf(h.f231785h.hashCode()), f.f231782a);
        if (a0Var.x(str, map, true, true)) {
            return new h(a0Var);
        }
        throw new SQLiteException("db init failed");
    }
}
