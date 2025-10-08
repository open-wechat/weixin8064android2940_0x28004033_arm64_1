package rs4;

import android.content.DialogInterface;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;

/* loaded from: classes11.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppUpdaterUI f349298d;

    public k(AppUpdaterUI appUpdaterUI) {
        this.f349298d = appUpdaterUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AppUpdaterUI appUpdaterUI = this.f349298d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = appUpdaterUI.f181835f;
        if (g0Var != null && g0Var.isShowing()) {
            appUpdaterUI.f181835f.dismiss();
        }
        AppUpdaterUI.H6(appUpdaterUI, 6);
        if (appUpdaterUI.f181837h.f349359u) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 59L, 1L, true);
        }
        appUpdaterUI.f181837h.k();
        appUpdaterUI.f181837h.l(2, true);
        appUpdaterUI.I6();
    }
}
