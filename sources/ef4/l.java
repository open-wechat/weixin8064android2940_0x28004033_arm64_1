package ef4;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class l implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f221025d;

    public l(s sVar) {
        this.f221025d = sVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        s sVar = this.f221025d;
        af4.j jVar = sVar.f221090m;
        if (jVar != null) {
            jVar.a(sVar, Boolean.TRUE);
        }
    }
}
