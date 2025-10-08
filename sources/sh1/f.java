package sh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupRangeManagerUI f356213d;

    public f(BackupRangeManagerUI backupRangeManagerUI) {
        this.f356213d = backupRangeManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/BackupRangeManagerUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BackupRangeManagerUI backupRangeManagerUI = this.f356213d;
        BackupRangeInfo backupRangeInfo = backupRangeManagerUI.f87369g;
        if (backupRangeInfo == null) {
            kotlin.jvm.internal.o.o("rangeInfo");
            throw null;
        }
        backupRangeInfo.f87303d = ih1.b.f270015d;
        backupRangeManagerUI.O6();
        backupRangeManagerUI.M6();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/BackupRangeManagerUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
