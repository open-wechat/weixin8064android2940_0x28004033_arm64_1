package rs4;

import android.content.DialogInterface;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;

/* loaded from: classes11.dex */
public class u implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ AppUpdaterUI f349332d;

    public u(AppUpdaterUI appUpdaterUI) {
        this.f349332d = appUpdaterUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        AppUpdaterUI appUpdaterUI = this.f349332d;
        AppUpdaterUI.H6(appUpdaterUI, 12);
        AppUpdaterUI.F6(appUpdaterUI, 2);
    }
}
