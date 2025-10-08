package sh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageManagerUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class u2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PackageManagerUI f356400d;

    public u2(PackageManagerUI packageManagerUI) {
        this.f356400d = packageManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + com.tencent.mm.plugin.backup.roambackup.x1.N, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 8L;
        roamBackupRecoverReport28098Struct.f57143e = 4L;
        roamBackupRecoverReport28098Struct.k();
        PackageManagerUI packageManagerUI = this.f356400d;
        Intent intent = new Intent(packageManagerUI.getContext(), (Class<?>) BackupRangeManagerUI.class);
        intent.putExtra("packageId", packageManagerUI.f87420e);
        packageManagerUI.startActivityForResult(intent, 125);
        packageManagerUI.overridePendingTransition(R.anim.df, R.anim.q);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
