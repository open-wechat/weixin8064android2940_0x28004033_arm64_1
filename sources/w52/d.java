package w52;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class d implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f389034d;

    public d(g gVar) {
        this.f389034d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        di5.a aVar = this.f389034d.f389057r;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
