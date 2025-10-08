package hf2;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class x0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f261242d;

    public x0(di5.a aVar) {
        this.f261242d = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f261242d.invoke();
    }
}
