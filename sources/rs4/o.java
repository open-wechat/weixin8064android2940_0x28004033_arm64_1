package rs4;

import android.content.DialogInterface;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;

/* loaded from: classes11.dex */
public class o implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ p f349314d;

    public o(p pVar) {
        this.f349314d = pVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        AppUpdaterUI appUpdaterUI = this.f349314d.f349315d;
        AppUpdaterUI appUpdaterUI2 = AppUpdaterUI.f181834n;
        appUpdaterUI.I6();
    }
}
