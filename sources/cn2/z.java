package cn2;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class z implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f25502d;

    public z(b0 b0Var) {
        this.f25502d = b0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ui3.z.p(this.f25502d.f25424e, ui3.y.f373235q, null, 2, null);
    }
}
