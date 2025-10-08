package xf4;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public final class k0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f423084d;

    public k0(s0 s0Var) {
        this.f423084d = s0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        s0.a(this.f423084d, false, 0, 0, 0);
    }
}
