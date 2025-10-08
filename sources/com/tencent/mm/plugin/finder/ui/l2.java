package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import com.tencent.mm.R;
import wq4.ns0;
import wq4.ta2;

/* loaded from: classes9.dex */
public final class l2 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f121773d;

    public l2(m2 m2Var) {
        this.f121773d = m2Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ta2 req = (ta2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        m2 m2Var = this.f121773d;
        qp2.f fVar = m2Var.f121802e;
        if (fVar != null) {
            fVar.b();
        }
        if (ret.getInteger(1) != 0) {
            Activity activity = m2Var.f121798a;
            tw4.u7.makeText(activity, activity.getString(R.string.f9b), 0).show();
        } else {
            k12.b bVar = k12.b.f285577e;
            q12.b bVarT = k12.a.T(bVar, m2Var.f121801d, false, 2, null);
            int i16 = bVarT != null ? bVarT.field_extFlag : 0;
            int i17 = req.getInteger(15) == 1 ? i16 | 1024 : i16 & (-1025);
            q12.c cVar = new q12.c(m2Var.f121801d);
            cVar.field_extFlag = i17;
            bVar.P2(cVar, q12.j.f332234p);
        }
        qp2.f fVar2 = m2Var.f121802e;
        if (fVar2 != null) {
            fVar2.b();
        }
    }
}
