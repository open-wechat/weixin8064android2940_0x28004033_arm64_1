package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class i30 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f126610d;

    public i30(t40 t40Var) {
        this.f126610d = t40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40 t40Var = this.f126610d;
        t40Var.I3();
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((com.tencent.mm.plugin.finder.assist.j0) mVarC).Re(t40Var.getActivity(), null);
        long jR3 = t40Var.R3();
        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ((fk2.f3) mVarC2).qc(t40Var.getActivity(), t40Var.F, t40Var.D, 2L, 7L, (384 & 32) != 0 ? false : jR3 > 0, (384 & 64) != 0 ? 0L : jR3, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : np2.c.e(t40Var.getContext()));
        fk2.p.f230535b.c(1L, 0L, "");
        fk2.p.f230539f.f230490g = t40Var.R3();
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("finder_wx_private_msg_entrance");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("finder_wx_private_msg_entrance");
        if (kr2VarG0 != null && raVarI0 != null) {
            fk2.q2 q2Var = fk2.q2.f230565a;
            AppCompatActivity context = t40Var.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            fk2.q2.i(q2Var, "4", raVarI0, kr2VarG0, 3, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
