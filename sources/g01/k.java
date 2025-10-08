package g01;

import android.content.DialogInterface;
import rg0.j1;

/* loaded from: classes10.dex */
public final class k implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d01.g f234538d;

    public k(d01.g gVar) {
        this.f234538d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        j1.d().d(this.f234538d);
    }
}
