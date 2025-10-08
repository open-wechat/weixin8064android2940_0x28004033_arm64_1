package rs4;

import android.content.DialogInterface;
import com.tencent.mm.sandbox.updater.Updater;

/* loaded from: classes9.dex */
public class q0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Updater f349319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnCancelListener f349320e;

    public q0(Updater updater, DialogInterface.OnCancelListener onCancelListener) {
        this.f349319d = updater;
        this.f349320e = onCancelListener;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener;
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(99);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 49L, 1L, true);
        Updater.e(2);
        Updater updater = this.f349319d;
        updater.d();
        if (updater.f181844g || (onCancelListener = this.f349320e) == null) {
            return;
        }
        onCancelListener.onCancel(dialogInterface);
    }
}
