package p05;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class l implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f323612d;

    public l(n nVar) {
        this.f323612d = nVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f323612d.f323614d.finish();
    }
}
