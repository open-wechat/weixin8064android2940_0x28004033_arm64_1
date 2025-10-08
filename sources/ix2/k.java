package ix2;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class k implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f274944d;

    public k(m mVar) {
        this.f274944d = mVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f274944d.f274947d = null;
    }
}
