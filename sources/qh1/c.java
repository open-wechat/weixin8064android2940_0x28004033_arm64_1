package qh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.device.AddNewDeviceListUI;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRequestUI;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddNewDeviceListUI f336984d;

    public c(AddNewDeviceListUI addNewDeviceListUI) {
        this.f336984d = addNewDeviceListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/device/AddNewDeviceListUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.A, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 6L;
        roamBackupRecoverReport28098Struct.f57143e = 3L;
        roamBackupRecoverReport28098Struct.k();
        AddNewDeviceListUI addNewDeviceListUI = this.f336984d;
        addNewDeviceListUI.startActivityForResult(new Intent(addNewDeviceListUI, (Class<?>) PermissionRequestUI.class), addNewDeviceListUI.f87344e);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/device/AddNewDeviceListUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
