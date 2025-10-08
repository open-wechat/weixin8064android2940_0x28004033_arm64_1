package jm2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes2.dex */
public final class b2 implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ d2 f281071a;

    public b2(d2 d2Var) {
        this.f281071a = d2Var;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, pj0.u status) {
        f2 task = (f2) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        d2 d2Var = d2.f281083d;
        m2.j("Finder.ThankActionMgr", "task callback " + status, null);
        pj0.u uVar = pj0.u.f327774f;
        d2 d2Var2 = this.f281071a;
        if (status == uVar) {
            d2Var2.c();
            return;
        }
        if (task.f281105g) {
            d2Var2.f281085b.add(task.f281104f);
        }
        x3.l(d2Var2.f281086c);
        x3.i(d2Var2.f281086c, a.f281041a);
    }
}
