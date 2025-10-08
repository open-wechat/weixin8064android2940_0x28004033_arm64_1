package av1;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class m implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f9574d;

    public m(v vVar) {
        this.f9574d = vVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) throws Throwable {
        this.f9574d.e();
    }
}
