package qp;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class q implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f338663d;

    public q(kotlin.jvm.internal.c0 c0Var) {
        this.f338663d = c0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f338663d.f292771d = true;
    }
}
