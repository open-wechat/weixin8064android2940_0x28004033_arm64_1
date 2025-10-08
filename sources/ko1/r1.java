package ko1;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class r1 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ s1 f292403d;

    public r1(s1 s1Var) {
        this.f292403d = s1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f292403d.f292441d = false;
    }
}
