package lq;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class q implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f299220d;

    public q(di5.a aVar) {
        this.f299220d = aVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f299220d.invoke();
    }
}
