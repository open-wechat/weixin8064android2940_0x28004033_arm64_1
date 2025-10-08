package bw;

import android.content.DialogInterface;
import kotlinx.coroutines.o2;

/* loaded from: classes7.dex */
public final class o implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.e1 f18511d;

    public o(kotlinx.coroutines.e1 e1Var) {
        this.f18511d = e1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        o2.a(this.f18511d, null, 1, null);
    }
}
