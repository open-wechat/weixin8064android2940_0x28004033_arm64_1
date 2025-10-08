package fl3;

import android.content.DialogInterface;
import wq4.c96;

/* loaded from: classes7.dex */
public final class j4 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c96 f231399d;

    public j4(c96 c96Var) {
        this.f231399d = c96Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).lb(this.f231399d.f396256s);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 29L, 1L, false);
    }
}
