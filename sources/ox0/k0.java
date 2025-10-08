package ox0;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class k0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f322904d;

    public k0(c1 c1Var) {
        this.f322904d = c1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f322904d.b();
    }
}
