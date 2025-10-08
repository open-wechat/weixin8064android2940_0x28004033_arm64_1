package xu1;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class t implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ su1.f f427665d;

    public t(su1.f fVar) {
        this.f427665d = fVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ((su1.h) this.f427665d).a(true);
    }
}
