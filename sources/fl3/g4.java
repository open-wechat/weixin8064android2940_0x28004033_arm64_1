package fl3;

import android.content.DialogInterface;
import wq4.c96;

/* loaded from: classes9.dex */
public final class g4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c96 f231370d;

    public g4(c96 c96Var) {
        this.f231370d = c96Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        c96 c96Var = this.f231370d;
        if (c96Var.f396257t != 4) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 57L, 1L, false);
        } else {
            ((du.e0) ((eu.l0) bv4.n0.c(eu.l0.class))).getClass();
            fy2.f.k(122);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 122L, 1L, false);
        }
        dialogInterface.dismiss();
        ((ma4.e) bv4.n0.c(ma4.e.class)).getClass();
        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).lb(c96Var.f396256s);
    }
}
