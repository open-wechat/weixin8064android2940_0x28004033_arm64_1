package vz4;

import android.app.Activity;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.j3;
import com.tencent.mm.ui.chatting.q9;
import com.tencent.mm.ui.chatting.viewitems.gt;
import nt0.g9;
import nt0.s9;
import tw4.g4;

/* loaded from: classes7.dex */
public abstract class f1 {
    public static final void a(g4 g4Var, View view, nx4.c cVar, i8 i8Var) {
        Object tag = view.getTag();
        gt gtVar = tag instanceof gt ? (gt) tag : null;
        if (gtVar == null) {
            return;
        }
        int iC = gtVar.c();
        rn0.q qVarU = rn0.q.u(g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        if (qVarU == null) {
            return;
        }
        if (!s9.z(i8Var) && !s9.w(i8Var) && !j3.g(i8Var) && (qVarU.f347435i != 19 || i8Var.S0() != 1)) {
            g4Var.c(iC, 111, 0, cVar.q().getString(R.string.i24), R.raw.icons_filled_share);
        }
        if ((i8Var.L1() || i8Var.k2() == 1) && com.tencent.mm.ui.chatting.viewitems.a0.H(i8Var, cVar) && com.tencent.mm.ui.chatting.viewitems.a0.F(i8Var.V0()) && !cVar.y()) {
            g4Var.c(iC, 123, 0, view.getContext().getString(R.string.b40), R.raw.icons_filled_previous);
        }
        if (!s9.z(i8Var)) {
            oq4.l.g("favorite");
            g4Var.c(iC, 116, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
        }
        if (cVar.D()) {
            return;
        }
        g4Var.c(iC, 100, 0, cVar.q().getString(R.string.b3p), R.raw.icons_filled_delete);
    }

    public static final boolean b(MenuItem menuItem, nx4.c cVar, i8 i8Var) {
        if (menuItem.getItemId() != 111) {
            return true;
        }
        if (!q9.a(i8Var)) {
            tw4.e1.x(cVar.g(), cVar.g().getString(R.string.c96), "", cVar.g().getString(R.string.l_e), null);
            return false;
        }
        e1 e1Var = new e1(cVar, i8Var);
        Activity activityG = cVar.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        com.tencent.mm.ui.chatting.manager.z.a(i8Var, activityG, e1Var);
        return false;
    }
}
