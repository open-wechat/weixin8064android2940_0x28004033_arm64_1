package qh1;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final e f336986d = new e();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/device/AddNewDeviceListUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.C, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 6L;
        roamBackupRecoverReport28098Struct.f57143e = 5L;
        roamBackupRecoverReport28098Struct.k();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/device/AddNewDeviceListUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
