package sh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupRangeManagerUI f356192d;

    public d(BackupRangeManagerUI backupRangeManagerUI) {
        this.f356192d = backupRangeManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/BackupRangeManagerUI$onCreate$11$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupRangeManagerUI", "on endTime timeSubMenu clicked", null);
        BackupRangeManagerUI backupRangeManagerUI = this.f356192d;
        BackupRangeManagerUI.L6(backupRangeManagerUI, false);
        backupRangeManagerUI.M6();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/BackupRangeManagerUI$onCreate$11$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
