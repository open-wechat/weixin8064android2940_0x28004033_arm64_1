package rs4;

import android.content.DialogInterface;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;

/* loaded from: classes11.dex */
public class h implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ AppUpdaterUI f349278d;

    public h(AppUpdaterUI appUpdaterUI) {
        this.f349278d = appUpdaterUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        AppUpdaterUI.F6(this.f349278d, 2);
    }
}
