package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.widget.CheckBox;
import com.tencent.mm.R;
import wq4.ns0;
import wq4.ta2;

/* loaded from: classes2.dex */
public final class y3 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f117501d;

    public y3(g4 g4Var) {
        this.f117501d = g4Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ta2 req = (ta2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfileEduUIC", "profileSettingCallback, " + ret.getInteger(1), null);
        int integer = ret.getInteger(1);
        g4 g4Var = this.f117501d;
        if (integer != 0) {
            CheckBox checkBoxK3 = g4Var.K3();
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            Activity context = g4Var.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
            checkBoxK3.setChecked(((bVarT != null ? bVarT.field_extFlag : 0) & 262144) != 0);
            tw4.u7.makeText(g4Var.getActivity(), g4Var.getString(R.string.f9b), 0).show();
        }
        qp2.f fVar = g4Var.f116793h;
        if (fVar != null) {
            fVar.b();
        }
    }
}
