package se2;

import java.util.Map;
import qe2.z2;
import wq4.or1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class w0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f355161a;

    public w0(l1 l1Var) {
        this.f355161a = l1Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        tr1 tr1Var;
        or1 or1Var;
        l1 l1Var = this.f355161a;
        xd2.x xVar = ((z2) l1Var.f355047a.P0(z2.class)).f336339m;
        int integer = 0;
        if (xVar != null && (tr1Var = xVar.f422778d) != null && (or1Var = (or1) tr1Var.getCustom(5)) != null) {
            integer = or1Var.getInteger(0);
        }
        return l1Var.a(integer);
    }
}
