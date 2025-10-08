package pp3;

import android.content.DialogInterface;
import android.os.CancellationSignal;

/* loaded from: classes.dex */
public final class l implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f329666d;

    public l(CancellationSignal cancellationSignal) {
        this.f329666d = cancellationSignal;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f329666d.cancel();
    }
}
