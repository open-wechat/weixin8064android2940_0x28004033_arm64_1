package kb2;

import android.content.Context;
import android.content.DialogInterface;
import bv4.n0;

/* loaded from: classes.dex */
public final class o implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s f288124d;

    public o(s sVar) {
        this.f288124d = sVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = this.f288124d.f3734d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
