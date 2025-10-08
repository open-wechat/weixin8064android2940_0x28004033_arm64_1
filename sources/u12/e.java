package u12;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.database.SQLiteException;
import java.util.HashMap;
import kotlin.jvm.internal.q;
import rg0.j1;
import xu4.a0;

/* loaded from: classes9.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f368943d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar) {
        super(0);
        this.f368943d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f368943d.getClass();
        a0 a0Var = new a0();
        String str = j1.u().h() + "FinderAccounts_01.db";
        HashMap map = new HashMap();
        map.put(-1527282937, g.f368945a);
        if (!a0Var.x(str, map, true, true)) {
            throw new SQLiteException("finder db init failed");
        }
        m2.j("MicroMsg.FinderAccountFeatureService", "[initAccountDb] path=".concat(str), null);
        return a0Var;
    }
}
