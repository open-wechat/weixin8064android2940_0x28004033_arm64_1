package fh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.roamlite.CreateRoamLitePkgUI;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CreateRoamLitePkgUI f229252d;

    public g(CreateRoamLitePkgUI createRoamLitePkgUI) {
        this.f229252d = createRoamLitePkgUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/roamlite/CreateRoamLitePkgUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.f87509n, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 2L;
        roamBackupRecoverReport28098Struct.f57143e = 3L;
        roamBackupRecoverReport28098Struct.k();
        CreateRoamLitePkgUI createRoamLitePkgUI = this.f229252d;
        Intent intent = new Intent(createRoamLitePkgUI.getContext(), (Class<?>) BackupRangeManagerUI.class);
        BackupRangeInfo backupRangeInfo = createRoamLitePkgUI.f87278o;
        if (backupRangeInfo == null) {
            kotlin.jvm.internal.o.o("rangeInfo");
            throw null;
        }
        intent.putExtra("convParcelRange", backupRangeInfo);
        intent.putExtra("autoBackupEnable", false);
        createRoamLitePkgUI.startActivityForResult(intent, 125);
        createRoamLitePkgUI.overridePendingTransition(R.anim.df, R.anim.q);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/roamlite/CreateRoamLitePkgUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
