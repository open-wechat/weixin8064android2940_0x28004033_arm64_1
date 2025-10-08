package ei4;

import android.content.DialogInterface;
import ji4.o0;

/* loaded from: classes9.dex */
public final class d implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f221706d;

    public d(l lVar) {
        this.f221706d = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        l lVar = this.f221706d;
        ((ki4.h) lVar.f221715b).d(true);
        ((o0) lVar.f221714a).g();
    }
}
