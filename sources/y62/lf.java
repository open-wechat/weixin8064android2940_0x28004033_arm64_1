package y62;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class lf implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ag f431185d;

    public lf(ag agVar) {
        this.f431185d = agVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431185d.f430229m, "dialog cancel", null);
        dialogInterface.dismiss();
    }
}
