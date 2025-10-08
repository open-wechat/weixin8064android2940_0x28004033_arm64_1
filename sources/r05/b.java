package r05;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class b implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f341328d;

    public b(d dVar) {
        this.f341328d = dVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f341328d.B();
    }
}
