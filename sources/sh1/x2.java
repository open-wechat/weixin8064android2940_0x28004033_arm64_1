package sh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageDeleteConfirmUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageManagerUI;
import com.tencent.mm.ui.tc;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class x2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PackageManagerUI f356440d;

    public x2(PackageManagerUI packageManagerUI) {
        this.f356440d = packageManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + com.tencent.mm.plugin.backup.roambackup.x1.Q, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 8L;
        roamBackupRecoverReport28098Struct.f57143e = 7L;
        roamBackupRecoverReport28098Struct.k();
        PackageManagerUI packageManagerUI = this.f356440d;
        Intent intent = new Intent(packageManagerUI.getContext(), (Class<?>) PackageDeleteConfirmUI.class);
        com.tencent.wechat.aff.affroam.g gVar = packageManagerUI.f87421f;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        intent.putExtra("packageId", gVar.f202440d);
        ((tc) packageManagerUI.startActivityForResult(intent)).f196675a = new w2(packageManagerUI);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
