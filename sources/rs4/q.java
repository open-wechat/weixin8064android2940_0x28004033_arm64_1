package rs4;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;
import tw4.e1;

/* loaded from: classes11.dex */
public class q implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppUpdaterUI f349318d;

    public q(AppUpdaterUI appUpdaterUI) {
        this.f349318d = appUpdaterUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        AppUpdaterUI appUpdaterUI = this.f349318d;
        x0 x0Var = appUpdaterUI.f181837h;
        if (x0Var.f349362x) {
            e1.G(appUpdaterUI, js4.m.b(appUpdaterUI, R.string.aq9), js4.m.b(appUpdaterUI, R.string.f46545yv), false, new k(appUpdaterUI), new l(appUpdaterUI));
            return;
        }
        if (x0Var.f349356r == 1) {
            o0.h(appUpdaterUI, 7, 0);
            if (appUpdaterUI.f181837h.f349359u) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 57L, 1L, true);
            }
        }
        o0.i(appUpdaterUI, 6);
        appUpdaterUI.f181837h.l(2, true);
        appUpdaterUI.I6();
    }
}
