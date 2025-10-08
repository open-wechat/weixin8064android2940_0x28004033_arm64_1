package e45;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class d implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f218512d;

    public d(e eVar) {
        this.f218512d = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f218512d.getContext().finish();
    }
}
