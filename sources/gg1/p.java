package gg1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupMigratePCUI f246855d;

    public p(BackupMigratePCUI backupMigratePCUI) {
        this.f246855d = backupMigratePCUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$recoverImport$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BackupMigratePCUI backupMigratePCUI = this.f246855d;
        backupMigratePCUI.b7(R.string.abt, R.string.acf, new o(backupMigratePCUI));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$recoverImport$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
