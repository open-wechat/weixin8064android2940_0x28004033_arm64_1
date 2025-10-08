package v74;

import android.content.DialogInterface;
import vj.a9;
import vj.ga;
import vj.ia;

/* loaded from: classes12.dex */
public final class r implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f380071d;

    public r(a9 a9Var) {
        this.f380071d = a9Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        a9 a9Var = this.f380071d;
        if (a9Var != null) {
            a9Var.a(new ga(ia.f383107g, null));
        }
    }
}
