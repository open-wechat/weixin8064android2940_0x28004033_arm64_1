package rn0;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class w implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e65.b f347543d;

    public w(e65.b bVar) {
        this.f347543d = bVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f347543d.a(new n0(0, "cancel by user"));
    }
}
