package p05;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class q implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f323627d;

    public q(u uVar) {
        this.f323627d = uVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f323627d.f323638g = true;
    }
}
