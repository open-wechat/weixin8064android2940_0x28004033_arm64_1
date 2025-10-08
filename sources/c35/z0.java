package c35;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.c3;
import tw4.f3;
import tw4.t4;

/* loaded from: classes.dex */
public final class z0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ e1 f19468d;

    public z0(int i16, e1 e1Var, int i17) {
        this.f19468d = e1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        int itemId = menuItem.getItemId();
        if (itemId != 1) {
            if (itemId == 2) {
                e1 e1Var = this.f19468d;
                e1Var.getClass();
                m2.j("MicroMsg.Mvvm.SelectLabelActionBarUIC", "showDeleteTipsBottomSheet() called", null);
                i1 i1Var = new i1((Context) e1Var.getContext(), 1, true);
                i1Var.f198461i = new w0(1, e1Var);
                i1Var.q(e1Var.getContext().getResources().getString(R.string.mb9), 17, 0);
                i1Var.f198469q = new x0(1, e1Var);
                i1Var.u();
                return;
            }
            return;
        }
        e1 e1Var2 = this.f19468d;
        e1Var2.getClass();
        m2.j("MicroMsg.Mvvm.SelectLabelActionBarUIC", "showRenameBottomSheet() called", null);
        AppCompatActivity activity = e1Var2.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        sz2.v0 v0Var = (sz2.v0) d05.z.f207384a.a(activity).a(sz2.v0.class);
        z3 z3Var = new z3(v0Var.getActivity());
        v0Var.f359993d = z3Var;
        z3Var.f197543b = v0Var;
        z3 z3Var2 = v0Var.f359993d;
        if (z3Var2 != null) {
            z3Var2.e();
        }
        f3 f3Var = new f3(v0Var.getActivity(), false);
        f3Var.y(48);
        f3Var.l(new sz2.r0(v0Var));
        f3Var.L.setText(v0Var.getString(R.string.mbd));
        f3Var.M.setHint(v0Var.getString(R.string.mbd));
        f3Var.N.setOnClickListener(new c3(f3Var, new sz2.s0(v0Var, f3Var)));
        f3Var.A();
        f3Var.M.postDelayed(new sz2.t0(f3Var, v0Var), 100L);
        v0Var.f359995f = f3Var;
    }
}
