package gr4;

import android.os.Build;
import android.view.View;
import com.tencent.mm.recovery.ui.RecoveryToolsUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecoveryToolsUI f255515d;

    public g(RecoveryToolsUI recoveryToolsUI) {
        this.f255515d = recoveryToolsUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/recovery/ui/RecoveryToolsUI$initSaveLogsToDownloadDir$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RecoveryToolsUI.f181721m;
        RecoveryToolsUI recoveryToolsUI = this.f255515d;
        recoveryToolsUI.getClass();
        boolean z16 = true;
        if (Build.VERSION.SDK_INT < 29 && u3.j.a(recoveryToolsUI, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            s3.h.d(recoveryToolsUI, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
            z16 = false;
        }
        if (z16) {
            recoveryToolsUI.F6();
        }
        ie0.a.h(this, "com/tencent/mm/recovery/ui/RecoveryToolsUI$initSaveLogsToDownloadDir$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
