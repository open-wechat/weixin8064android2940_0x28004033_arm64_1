package aa4;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class f implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ g f2089d;

    public f(h hVar, g gVar) {
        this.f2089d = gVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f2089d.onDismiss();
    }
}
