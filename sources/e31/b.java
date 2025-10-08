package e31;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;
import ht4.o0;

/* loaded from: classes4.dex */
public class b extends l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f218129d = {l0.getCreateSQLs(a.D, "WxagGameInfo")};

    public b(i0 i0Var) {
        super(i0Var, a.D, "WxagGameInfo", null);
        if (i0Var != null) {
            return;
        }
        m2.e("MicroMsg.MiniGameInfoStorage", "storage can not work!!!", null);
    }

    @Override // ht4.q0, ht4.j0
    public void add(o0 o0Var) {
        add("MicroMsg.MiniGameInfoStorage.WORKER", o0Var);
    }
}
