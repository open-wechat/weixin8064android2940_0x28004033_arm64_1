package w95;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class u implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f390028d;

    public u(b0 b0Var) {
        this.f390028d = b0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f390028d.f();
    }
}
