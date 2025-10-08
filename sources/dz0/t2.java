package dz0;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class t2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.m4 f217387d;

    public t2(pp2.m4 m4Var) {
        this.f217387d = m4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        pp2.m4 m4Var = this.f217387d;
        if (m4Var != null) {
            m4Var.a(Boolean.FALSE);
        }
        fk2.k2.f230402a.B(7, null);
    }
}
