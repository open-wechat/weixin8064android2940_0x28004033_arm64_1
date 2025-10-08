package y62;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class nj implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f431340d;

    public nj(kotlin.jvm.internal.h0 h0Var) {
        this.f431340d = h0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        qp2.j jVar = (qp2.j) this.f431340d.f292782d;
        if (jVar != null) {
            jVar.e();
        }
    }
}
