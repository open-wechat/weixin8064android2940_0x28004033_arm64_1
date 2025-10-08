package m83;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public final class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f303491d;

    public p0(v0 v0Var) {
        this.f303491d = v0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        v0.u(this.f303491d, false, 1, null);
        dialogInterface.dismiss();
    }
}
