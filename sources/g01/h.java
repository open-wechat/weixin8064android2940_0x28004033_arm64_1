package g01;

import android.content.DialogInterface;
import rg0.j1;

/* loaded from: classes10.dex */
public final class h implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d01.e f234532d;

    public h(d01.e eVar) {
        this.f234532d = eVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        j1.d().d(this.f234532d);
    }
}
