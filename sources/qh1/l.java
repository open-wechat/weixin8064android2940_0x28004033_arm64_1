package qh1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.device.NewPcDeviceUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewPcDeviceUI f336997d;

    public l(NewPcDeviceUI newPcDeviceUI) {
        this.f336997d = newPcDeviceUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/device/NewPcDeviceUI$updateView$delay$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = NewPcDeviceUI.f87349u;
        NewPcDeviceUI newPcDeviceUI = this.f336997d;
        newPcDeviceUI.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("CLICK_ENTER_SCAN", true);
        if (!gp.b.i(newPcDeviceUI, true, bundle) && !gp.b.v(newPcDeviceUI) && !gp.b.c(newPcDeviceUI, true) && !gp.b.o(newPcDeviceUI, true)) {
            Intent intent = new Intent();
            intent.putExtra("key_scan_report_enter_scene", 18);
            intent.putExtra("BaseScanUI_select_scan_mode", 8);
            oq4.l.j(newPcDeviceUI, "scanner", ".ui.BaseScanUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/device/NewPcDeviceUI$updateView$delay$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
