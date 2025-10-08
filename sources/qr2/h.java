package qr2;

import android.app.Activity;
import android.content.DialogInterface;
import bv4.n0;
import pp4.u;

/* loaded from: classes.dex */
public final class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f339337d;

    public h(Activity activity) {
        this.f339337d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
        u.g(this.f339337d);
    }
}
