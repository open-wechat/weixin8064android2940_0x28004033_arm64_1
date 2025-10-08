package qh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.device.AddNewDeviceListUI;
import com.tencent.mm.plugin.backup.roambackup.ui.device.NewPcDeviceUI;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddNewDeviceListUI f336983d;

    public b(AddNewDeviceListUI addNewDeviceListUI) {
        this.f336983d = addNewDeviceListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/device/AddNewDeviceListUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.f87534z, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 6L;
        roamBackupRecoverReport28098Struct.f57143e = 2L;
        roamBackupRecoverReport28098Struct.k();
        Intent intent = new Intent(this.f336983d, (Class<?>) NewPcDeviceUI.class);
        AddNewDeviceListUI addNewDeviceListUI = this.f336983d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(addNewDeviceListUI, arrayList2.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/device/AddNewDeviceListUI$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        addNewDeviceListUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(addNewDeviceListUI, "com/tencent/mm/plugin/backup/roambackup/ui/device/AddNewDeviceListUI$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/device/AddNewDeviceListUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
