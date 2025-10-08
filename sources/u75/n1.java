package u75;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class n1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f371062d;

    public n1(Context context) {
        this.f371062d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialog, int i16) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        dialog.dismiss();
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        pp4.u.g(this.f371062d);
    }
}
