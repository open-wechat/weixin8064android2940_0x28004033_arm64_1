package p62;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class n5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f324987d;

    public n5(kotlinx.coroutines.q2 q2Var) {
        this.f324987d = q2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        kotlinx.coroutines.o2.a(this.f324987d, null, 1, null);
    }
}
