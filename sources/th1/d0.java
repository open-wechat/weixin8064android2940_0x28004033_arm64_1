package th1;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class d0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f364437d;

    public d0(h0 h0Var) {
        this.f364437d = h0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ft4.f fVarJ3 = this.f364437d.J3();
        if (fVarJ3 != null) {
            fVarJ3.v(new c(null, 1, null));
        }
    }
}
