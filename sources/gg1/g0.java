package gg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupMigratePCUI f246836d;

    public g0(BackupMigratePCUI backupMigratePCUI) {
        this.f246836d = backupMigratePCUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$updateProgress$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = BackupMigratePCUI.f87039p;
        BackupMigratePCUI backupMigratePCUI = this.f246836d;
        backupMigratePCUI.R6();
        com.tencent.mm.modelsimple.h1.M("weixin", 20);
        backupMigratePCUI.R6().k();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$updateProgress$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
