package tf3;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class y implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f364286d;

    public y(a0 a0Var) {
        this.f364286d = a0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f364286d.f364248i = true;
    }
}
