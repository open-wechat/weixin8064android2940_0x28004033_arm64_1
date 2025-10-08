package xf4;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public final class j0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f423076d;

    public j0(s0 s0Var) {
        this.f423076d = s0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        s0 s0Var = this.f423076d;
        s0.a(s0Var, false, 0, 0, 0);
        s0Var.e();
    }
}
