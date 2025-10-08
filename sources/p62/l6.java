package p62;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class l6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f324915d;

    public l6(kotlinx.coroutines.q2 q2Var) {
        this.f324915d = q2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        kotlinx.coroutines.o2.a(this.f324915d, null, 1, null);
    }
}
