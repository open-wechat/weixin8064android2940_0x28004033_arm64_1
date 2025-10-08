package ap0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.vfs.r6;

/* loaded from: classes12.dex */
public final class e implements jo0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f8439a;

    public e(g gVar) {
        this.f8439a = gVar;
    }

    @Override // jo0.a
    public void a(MJID segmentID, String roleID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        kotlin.jvm.internal.o.g(roleID, "roleID");
        segmentID.toString();
        ((n) this.f8439a.f8441a).a(segmentID, roleID);
    }

    @Override // jo0.a
    public void b(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        segmentID.toString();
        n nVar = (n) this.f8439a.f8441a;
        nVar.getClass();
        nVar.f8459a.b(segmentID);
    }

    @Override // jo0.a
    public void c(do0.e roleResult) {
        kotlin.jvm.internal.o.g(roleResult, "roleResult");
        r6 r6Var = roleResult.f215125d;
        if (r6Var != null) {
            r6Var.o();
        }
        ((n) this.f8439a.f8441a).b(roleResult);
    }
}
