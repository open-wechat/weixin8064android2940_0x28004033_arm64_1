package dz0;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class q2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f217334d;

    public q2(boolean z16) {
        this.f217334d = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        if (this.f217334d) {
            ((a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Na(11);
        } else {
            ((a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Na(13);
        }
        fk2.k2.f230402a.B(5, null);
    }
}
