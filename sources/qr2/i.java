package qr2;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public final class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f339338d;

    public i(t tVar) {
        this.f339338d = tVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        rr2.m mVar = this.f339338d.f339363m;
        if (mVar != null) {
            if (mVar.f166337s) {
                mVar.h0(true);
            } else {
                mVar.h0(false);
            }
        }
    }
}
