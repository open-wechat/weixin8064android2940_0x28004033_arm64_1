package ix2;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class c implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ g f274895d;

    public c(g gVar) {
        this.f274895d = gVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f274895d.f274928a = null;
    }
}
