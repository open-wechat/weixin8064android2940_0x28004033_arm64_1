package dz0;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class r2 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f217353d;

    public r2(boolean z16) {
        this.f217353d = z16;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.f217353d) {
            ((a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Na(11);
        } else {
            ((a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Na(13);
        }
        fk2.k2.f230402a.B(5, null);
    }
}
