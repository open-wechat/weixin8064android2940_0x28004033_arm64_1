package ap0;

import com.tencent.maas.base.MJID;

/* loaded from: classes12.dex */
public final class n implements b {

    /* renamed from: a */
    public final a f8459a;

    /* renamed from: b */
    public final /* synthetic */ a0 f8460b;

    public n(a0 a0Var, a timbreCallback) {
        kotlin.jvm.internal.o.g(timbreCallback, "timbreCallback");
        this.f8460b = a0Var;
        this.f8459a = timbreCallback;
    }

    public void a(MJID segmentID, String roleID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        kotlin.jvm.internal.o.g(roleID, "roleID");
        this.f8459a.a(segmentID, roleID);
        a0 a0Var = this.f8460b;
        a0Var.D.f8461a.decrementAndGet();
        op0.c cVarF4 = a0Var.f4(roleID);
        if (cVarF4 != null) {
            a0Var.j4(cVarF4, true);
        }
    }

    public void b(do0.e roleResult) {
        kotlin.jvm.internal.o.g(roleResult, "roleResult");
        this.f8459a.e(roleResult);
        a0 a0Var = this.f8460b;
        a0Var.D.f8461a.decrementAndGet();
        op0.c cVarF4 = a0Var.f4(roleResult.f215123b);
        if (cVarF4 != null) {
            a0Var.j4(cVarF4, false);
        }
    }
}
