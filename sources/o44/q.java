package o44;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class q implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f316508d;

    public q(di5.a aVar) {
        this.f316508d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        di5.a aVar = this.f316508d;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
