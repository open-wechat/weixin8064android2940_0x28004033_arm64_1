package m83;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public final class c1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f303409d;

    public c1(f1 f1Var) {
        this.f303409d = f1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        f1 f1Var = this.f303409d;
        b.c(f1Var.f303419b, a.f303348e, null, 2, null);
        f1Var.getClass();
        dialogInterface.dismiss();
    }
}
