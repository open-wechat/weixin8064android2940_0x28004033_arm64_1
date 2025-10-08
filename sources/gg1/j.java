package gg1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupMigratePCUI f246844d;

    public j(BackupMigratePCUI backupMigratePCUI) {
        this.f246844d = backupMigratePCUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$pauseUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = BackupMigratePCUI.f87039p;
        BackupMigratePCUI backupMigratePCUI = this.f246844d;
        backupMigratePCUI.b7(backupMigratePCUI.R6().f228978g == 100 ? R.string.a6y : R.string.abq, R.string.acf, new i(backupMigratePCUI));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$pauseUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
