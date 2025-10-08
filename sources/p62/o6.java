package p62;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class o6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f325022d;

    public o6(kotlinx.coroutines.q2 q2Var) {
        this.f325022d = q2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        kotlinx.coroutines.o2.a(this.f325022d, null, 1, null);
    }
}
