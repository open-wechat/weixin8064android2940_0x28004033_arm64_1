package rs4;

import android.content.DialogInterface;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;

/* loaded from: classes11.dex */
public class t implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.sandbox.monitor.l f349328d;

    /* renamed from: e */
    public final /* synthetic */ AppUpdaterUI f349329e;

    public t(AppUpdaterUI appUpdaterUI, com.tencent.mm.sandbox.monitor.l lVar) {
        this.f349329e = appUpdaterUI;
        this.f349328d = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AppUpdaterUI appUpdaterUI = this.f349329e;
        AppUpdaterUI.H6(appUpdaterUI, 11);
        com.tencent.mm.sandbox.monitor.l lVar = this.f349328d;
        if (lVar != null) {
            try {
                File file = new File(lVar.d());
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception unused) {
                m2.e("MM.GetUpdatePack", "error in deleteTempFile", null);
            }
        }
        x0 x0Var = appUpdaterUI.f181837h;
        x0Var.f349357s = true;
        x0Var.m(false);
    }
}
