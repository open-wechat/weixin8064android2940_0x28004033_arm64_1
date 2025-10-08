package ox0;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class x0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f322987d;

    public x0(c1 c1Var) {
        this.f322987d = c1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        c1 c1Var = this.f322987d;
        w1.c(c1Var.k(), c1Var.l(), false, 7, "contact is deleted");
        c1Var.g(7, "contact is deleted");
    }
}
