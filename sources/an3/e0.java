package an3;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class e0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f4655d;

    public e0(j0 j0Var) {
        this.f4655d = j0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        k0 k0Var = this.f4655d.f4675p;
        if (k0Var != null) {
            ((m0) k0Var).onCancel(dialogInterface);
        }
    }
}
