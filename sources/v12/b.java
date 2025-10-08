package v12;

import gl.r3;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import kotlin.jvm.internal.o;
import lt4.d0;

/* loaded from: classes9.dex */
public final class b extends l0 {

    /* renamed from: d, reason: collision with root package name */
    public final i0 f377804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i0 db6) {
        super(db6, q12.b.M1, "FinderAccount", r3.Q);
        o.g(db6, "db");
        e0 e0Var = q12.b.M1;
        this.f377804d = db6;
    }

    public final long x0(String username) {
        o.g(username, "username");
        String str = new q12.b(username).field_username;
        d0 d0VarI = r3.N.i();
        d0VarI.f300465d = r3.P.j(str);
        d0VarI.f300464c = "MicroMsg.SDK.BaseFinderAccount";
        q12.b bVar = (q12.b) d0VarI.a().o(this.f377804d, q12.b.class);
        if (bVar != null) {
            return bVar.systemRowid;
        }
        return -1L;
    }
}
