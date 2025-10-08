package u75;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class d5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o6 f370917d;

    public d5(o6 o6Var) {
        this.f370917d = o6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Activity activity = this.f370917d.f371091d;
        ((g70.f) jVar).getClass();
        pp4.u.g(activity);
        t2.f371180d.t(false);
    }
}
