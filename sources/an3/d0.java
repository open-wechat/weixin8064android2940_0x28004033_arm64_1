package an3;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class d0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f4653d;

    public d0(j0 j0Var) {
        this.f4653d = j0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        j0 j0Var = this.f4653d;
        m2.j("MicroMsg.ScanBoxDialog", "dismiss dialog exitType: %s", Integer.valueOf(j0Var.f4678s));
        k0 k0Var = j0Var.f4675p;
        if (k0Var != null) {
            ((m0) k0Var).a(dialogInterface, j0Var.f4678s);
        }
        ((oh5.n) j0Var.F).getValue();
    }
}
