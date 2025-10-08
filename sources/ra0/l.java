package ra0;

import android.app.Activity;
import android.content.DialogInterface;
import bv4.n0;
import pp4.u;

/* loaded from: classes.dex */
public final class l implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f343696d;

    public l(Activity activity) {
        this.f343696d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
        u.g(this.f343696d);
    }
}
