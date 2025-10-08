package jm2;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class z1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f281243a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a2 f281244b;

    public z1(n1 n1Var, a2 a2Var) {
        this.f281243a = n1Var;
        this.f281244b = a2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("Finder.ThankActionTask", "ThankAction callback " + fVar.f66520a + ' ' + fVar.f66521b + ' ' + fVar.f66522c, null);
        int i16 = fVar.f66520a;
        n1 n1Var = this.f281243a;
        if (i16 == 0 && fVar.f66521b == 0) {
            n1Var.a(pj0.u.f327774f, false);
        } else if (i16 == 4) {
            IEvent iEventD = this.f281244b.d(false);
            if (iEventD != null) {
                iEventD.e();
            }
            n1Var.a(pj0.u.f327775g, false);
        } else {
            n1Var.a(pj0.u.f327775g, true);
        }
        return oh5.f0.f319900a;
    }
}
