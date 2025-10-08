package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.r1;

/* loaded from: classes4.dex */
public final class c0 extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // kz3.g
    public void a(View view) {
        SnsMethodCalculate.markStartTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveDeleteClick");
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveDeleteClick");
            return;
        }
        r1 r1Var = new r1(b());
        String string = pVarC.isInValid() ? b().getResources().getString(R.string.jg8) : b().getResources().getString(R.string.jg7);
        kotlin.jvm.internal.o.d(string);
        r1Var.g(string);
        r1Var.n(b().getResources().getString(R.string.t0));
        r1Var.k(b().getResources().getColor(R.color.a31));
        r1Var.l(new a0(pVarC, this));
        r1Var.j(b().getResources().getString(R.string.sg));
        r1Var.i(b0.f294684a);
        r1Var.o();
        SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveDeleteClick");
    }

    public final void n(long j16, long j17, int i16) {
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("notifyDBDeleteByLocalId", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveDeleteClick");
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
        }
        ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).L3(j16, j17, i16);
        SnsMethodCalculate.markEndTimeMs("notifyDBDeleteByLocalId", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveDeleteClick");
    }
}
