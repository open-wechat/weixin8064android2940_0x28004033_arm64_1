package im2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes2.dex */
public final class f implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ l f270963a;

    public f(l lVar) {
        this.f270963a = lVar;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, pj0.u status) {
        b task = (b) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        l lVar = l.f270995d;
        m2.j("Finder.FinderActionManager", "task callback " + status, null);
        pj0.u uVar = pj0.u.f327774f;
        l lVar2 = this.f270963a;
        if (status == uVar) {
            lVar2.e();
        } else {
            x3.l(lVar2.f270998c);
            x3.i(lVar2.f270998c, jm2.a.f281041a);
        }
    }
}
