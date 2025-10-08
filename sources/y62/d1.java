package y62;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class d1 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ e1 f430433d;

    public d1(e1 e1Var) {
        this.f430433d = e1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        qp2.j jVar = this.f430433d.f430505n;
        if (jVar != null) {
            jVar.e();
        }
    }
}
