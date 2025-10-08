package cn2;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class x implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f25500d;

    public x(b0 b0Var) {
        this.f25500d = b0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        ui3.z.p(this.f25500d.f25424e, ui3.y.f373235q, null, 2, null);
    }
}
