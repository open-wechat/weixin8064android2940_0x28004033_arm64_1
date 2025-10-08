package kk3;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class t0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ di5.l f291000d;

    public t0(di5.l lVar) {
        this.f291000d = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        di5.l lVar = this.f291000d;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        u0.a(u0.f291005a, -2 == i16 ? 2 : 3);
    }
}
