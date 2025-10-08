package sh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupRangeManagerUI f356256d;

    public i(BackupRangeManagerUI backupRangeManagerUI) {
        this.f356256d = backupRangeManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/BackupRangeManagerUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Calendar calendar = BackupRangeManagerUI.f87366u;
        BackupRangeManagerUI backupRangeManagerUI = this.f356256d;
        backupRangeManagerUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupRangeManagerUI", "goto select group", null);
        Intent intent = new Intent();
        BackupRangeInfo backupRangeInfo = backupRangeManagerUI.f87369g;
        if (backupRangeInfo == null) {
            kotlin.jvm.internal.o.o("rangeInfo");
            throw null;
        }
        BackupRangeInfo backupRangeInfo2 = backupRangeManagerUI.f87369g;
        if (backupRangeInfo2 == null) {
            kotlin.jvm.internal.o.o("rangeInfo");
            throw null;
        }
        ArrayList<String> arrayList2 = new ArrayList<>(backupRangeInfo2.f87304e.size());
        Iterator it = backupRangeInfo.f87304e.iterator();
        while (it.hasNext()) {
            arrayList2.add(String.valueOf(((Number) it.next()).intValue()));
        }
        intent.putStringArrayListExtra("label_id", arrayList2);
        intent.setClassName(backupRangeManagerUI, "com.tencent.mm.plugin.label.ui.ContactLabelSelectUI");
        backupRangeManagerUI.startActivityForResult(intent, 127);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/BackupRangeManagerUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
