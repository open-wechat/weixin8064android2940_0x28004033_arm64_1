package kk3;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class q0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f290983d;

    public q0(di5.l lVar) {
        this.f290983d = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        di5.l lVar = this.f290983d;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
    }
}
