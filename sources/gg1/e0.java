package gg1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import com.tencent.mm.plugin.backup.backupui.PCChooseConversationUI;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackupMigratePCUI f246831d;

    public e0(BackupMigratePCUI backupMigratePCUI) {
        this.f246831d = backupMigratePCUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$startBackup$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = BackupMigratePCUI.f87039p;
        BackupMigratePCUI backupMigratePCUI = this.f246831d;
        backupMigratePCUI.getClass();
        Intent intent = new Intent(backupMigratePCUI, (Class<?>) PCChooseConversationUI.class);
        intent.putExtra("isMigrate", true);
        MMWizardActivity.O6(backupMigratePCUI, intent);
        backupMigratePCUI.Q6().e();
        backupMigratePCUI.Q6().f();
        backupMigratePCUI.Q6().d(false);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$startBackup$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
