package th1;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class m implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ v f364496d;

    public m(v vVar) {
        this.f364496d = vVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ft4.f fVarJ3 = this.f364496d.J3();
        if (fVarJ3 != null) {
            fVarJ3.v(new c(null, 1, null));
        }
    }
}
