package oc2;

import android.view.View;
import bv4.n0;
import gf5.d10;
import gf5.fz;
import gf5.kb0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import pa0.i4;
import pa0.m4;
import qb2.q;
import vj.k9;
import wq4.su1;

/* loaded from: classes7.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ su1 f317852d;

    /* renamed from: e */
    public final /* synthetic */ k f317853e;

    public i(su1 su1Var, k kVar) {
        this.f317852d = su1Var;
        this.f317853e = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveMusicInfoPanel$fillMusicPanel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kb0 kb0Var = new kb0();
        su1 su1Var = this.f317852d;
        kb0Var.g(q.e(su1Var));
        fz fzVarD = kb0Var.d();
        fzVarD.A(1);
        String string = su1Var.getString(9);
        if (string == null) {
            string = "";
        }
        fzVarD.x(string);
        String string2 = su1Var.getString(2);
        if (string2 == null) {
            string2 = "";
        }
        fzVarD.r(string2);
        String string3 = su1Var.getString(1);
        if (string3 == null) {
            string3 = "";
        }
        fzVarD.z(string3);
        String string4 = su1Var.getString(4);
        if (string4 == null) {
            string4 = "";
        }
        fzVarD.s(string4);
        fzVarD.t(su1Var.getInteger(12) * 1000);
        fzVarD.w(true);
        d10 d10Var = new d10();
        String string5 = su1Var.getString(1);
        if (string5 == null) {
            string5 = "";
        }
        d10Var.D(string5);
        String string6 = su1Var.getString(2);
        if (string6 == null) {
            string6 = "";
        }
        d10Var.C(string6);
        String string7 = su1Var.getString(7);
        if (string7 == null) {
            string7 = "";
        }
        d10Var.z(string7);
        String string8 = su1Var.getString(4);
        d10Var.t(string8 != null ? string8 : "");
        d10Var.u(su1Var.getInteger(12) * 1000);
        fzVarD.y(d10Var);
        kb0Var.j(fzVarD);
        k9 k9Var = (k9) n0.c(k9.class);
        fz fzVarD2 = kb0Var.d();
        o.f(fzVarD2, "getListenItem(...)");
        h hVar = new h(kb0Var, this.f317853e, su1Var);
        ((m4) k9Var).getClass();
        k74.c cVar = new k74.c(fzVarD2);
        cVar.j().i(new i4(cVar, hVar));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveMusicInfoPanel$fillMusicPanel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
