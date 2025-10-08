package lb1;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public final class c3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k3 f297105d;

    public c3(k3 k3Var) {
        this.f297105d = k3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        k3.a(this.f297105d, "fail");
    }
}
