package cj3;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class e implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ f f24207d;

    public e(f fVar) {
        this.f24207d = fVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f24207d.f24209b.invoke();
    }
}
