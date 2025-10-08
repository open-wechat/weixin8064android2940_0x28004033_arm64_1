package h64;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class e1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f259422d;

    public e1(h1 h1Var) {
        this.f259422d = h1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        h1 h1Var = this.f259422d;
        h1Var.f259440m = null;
        h1Var.cancel();
    }
}
