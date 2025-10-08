package av1;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class d implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f9538d;

    public d(g gVar) {
        this.f9538d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ((cv1.m) this.f9538d.f9543c).d();
    }
}
