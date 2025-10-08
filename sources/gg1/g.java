package gg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupMigratePCUI f246835d;

    public g(BackupMigratePCUI backupMigratePCUI) {
        this.f246835d = backupMigratePCUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$noRecordsUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = BackupMigratePCUI.f87039p;
        this.f246835d.N6(1);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$noRecordsUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
