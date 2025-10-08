package b32;

import android.content.DialogInterface;

/* loaded from: classes2.dex */
public final class x implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f11670d;

    public x(kotlin.jvm.internal.h0 h0Var) {
        this.f11670d = h0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        g32.w0 w0Var = (g32.w0) this.f11670d.f292782d;
        if (w0Var != null) {
            w0Var.e();
        }
    }
}
