package sh1;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356298d;

    public l1(CreatePackageUI createPackageUI) {
        this.f356298d = createPackageUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/CreatePackageUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + com.tencent.mm.plugin.backup.roambackup.x1.f87510o, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 2L;
        roamBackupRecoverReport28098Struct.f57143e = 4L;
        roamBackupRecoverReport28098Struct.k();
        nh1.w wVar = nh1.w.f311502a;
        CreatePackageUI createPackageUI = this.f356298d;
        int i16 = createPackageUI.f87407r;
        ih1.d dVar = createPackageUI.f87409t;
        String strB = dVar != null ? dVar.b() : null;
        CreatePackageUI createPackageUI2 = this.f356298d;
        BackupRangeInfo backupRangeInfo = createPackageUI2.f87408s;
        if (backupRangeInfo == null) {
            kotlin.jvm.internal.o.o("rangeInfo");
            throw null;
        }
        wVar.a(createPackageUI, i16, strB, -1L, backupRangeInfo.f87307h > 0, new k1(createPackageUI2));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CreatePackageUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
