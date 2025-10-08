package u75;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class a5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f370850d;

    public a5(Activity activity) {
        this.f370850d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        pp4.u.g(this.f370850d);
    }
}
