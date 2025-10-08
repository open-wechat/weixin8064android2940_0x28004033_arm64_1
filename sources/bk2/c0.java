package bk2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import md2.j4;
import md2.k4;

/* loaded from: classes.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q0 f16675d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f16676e;

    public c0(q0 q0Var, ViewGroup viewGroup) {
        this.f16675d = q0Var;
        this.f16676e = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/plugin/ReplayMoreActionPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f16676e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q0 q0Var = this.f16675d;
        q0Var.getClass();
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        com.tencent.mm.pluginsdk.forward.m mVar = new com.tencent.mm.pluginsdk.forward.m();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 0, true);
        i1Var.O1 = true;
        i1Var.L1 = true;
        i1Var.s(true);
        i1Var.U1 = false;
        i1Var.f198461i = new i0(i1Var, q0Var, context);
        i1Var.f198463m = new j0(i1Var, q0Var);
        if (k4.f304092a.p(((zd2.v0) q0Var.P0(zd2.v0.class)).G1)) {
            j4 j4Var = j4.f304079a;
            FinderObject finderObject = ((zd2.v0) q0Var.P0(zd2.v0.class)).f444180m;
            if (((finderObject != null ? finderObject.getPermissionFlag() : 0) & 1) == 0) {
                i1Var.f198464n = new l0(i1Var, mVar, context);
                i1Var.f198477u = new o0(q0Var, mVar, context, i1Var);
                i1Var.f198479v = new p0(i1Var, mVar);
            }
        }
        h0 h0Var = new h0(i1Var, context, q0Var.S0(), q0Var.R0());
        i1Var.f198469q = h0Var;
        i1Var.f198475t = h0Var;
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayMoreActionPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
