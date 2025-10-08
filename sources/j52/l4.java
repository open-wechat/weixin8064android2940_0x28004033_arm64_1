package j52;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class l4 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q4 f277095a;

    public l4(q4 q4Var) {
        this.f277095a = q4Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        lf0.g gVar = new lf0.g();
        gVar.h("switch_status", String.valueOf(z16 ? 1 : 0));
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        q4 q4Var = this.f277095a;
        String str = q4Var.f277191e;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        z3Var.b(str, fx1.b.c(), "person_page_more_recent_switch", string);
        if (z16) {
            q4.B3(q4Var, 1, new k4(q4Var));
            return;
        }
        Activity context = q4Var.getContext();
        j4 j4Var = new j4(q4Var);
        q4Var.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 1, true);
        i1Var.q(context.getResources().getString(R.string.mah), 17, 0);
        i1Var.f198461i = new m4(context);
        i1Var.f198469q = new o4(q4Var, context, j4Var);
        i1Var.f198453d = new p4(q4Var, j4Var);
        i1Var.u();
        String str2 = q4Var.f277191e;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        z3Var.a(str2, "", fx1.b.c(), "person_page_more_recent_switch_pop", "");
    }
}
