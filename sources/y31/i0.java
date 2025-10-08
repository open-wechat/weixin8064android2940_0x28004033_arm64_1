package y31;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public final class i0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e65.b f428986d;

    public i0(e65.b bVar) {
        this.f428986d = bVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f428986d.a("user cancel");
    }
}
