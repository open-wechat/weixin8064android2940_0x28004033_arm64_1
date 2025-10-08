package jg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backupui.BackupChooseModeUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupChooseModeUI f279806d;

    public l(BackupChooseModeUI backupChooseModeUI) {
        this.f279806d = backupChooseModeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupui/BackupChooseModeUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BackupChooseModeUI.f87057e.a(this.f279806d);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupui/BackupChooseModeUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
