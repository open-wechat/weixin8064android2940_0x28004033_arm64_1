package gg1;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupMigratePCUI f246862d;

    public t(BackupMigratePCUI backupMigratePCUI) {
        this.f246862d = backupMigratePCUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$retryStartAndCancel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f246862d.S6();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$retryStartAndCancel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
