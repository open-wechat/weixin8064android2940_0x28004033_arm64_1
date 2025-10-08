package qe2;

import wq4.mm1;
import wq4.pr1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class n0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f336220a;

    public n0(v0 v0Var) {
        this.f336220a = v0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        tr1 tr1Var;
        pr1 pr1Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            mm1 mm1Var = (mm1) fVar.f66523d;
            v0 v0Var = this.f336220a;
            v0Var.R = mm1Var;
            if (mm1Var != null && (tr1Var = (tr1) mm1Var.getCustom(1)) != null && (pr1Var = (pr1) tr1Var.getCustom(13)) != null) {
                v0Var.Q3(pr1Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
