package km;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class i implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f291383d;

    public i(j jVar) {
        this.f291383d = jVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j jVar = this.f291383d;
        jVar.f291384d.a(false, null, -1);
        jVar.f291384d.b();
    }
}
