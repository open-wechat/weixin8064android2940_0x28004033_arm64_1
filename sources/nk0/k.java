package nk0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.database.SQLiteException;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f312470d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar) {
        super(0);
        this.f312470d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f312470d.getClass();
        xu4.a0 a0Var = new xu4.a0();
        String str = j1.u().h() + "MagicBrushScl.db";
        HashMap map = new HashMap();
        map.put(166680306, j.f312469a);
        if (!a0Var.x(str, map, true, true)) {
            throw new SQLiteException("mb scl db init failed");
        }
        m2.j("MicroMsg.MagicBrushSclFeatureService", "[initMbSclDb path=" + str + ']', null);
        return a0Var;
    }
}
