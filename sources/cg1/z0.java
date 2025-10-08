package cg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveRecoverUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class z0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupMoveRecoverUI f23644d;

    public z0(BackupMoveRecoverUI backupMoveRecoverUI) {
        this.f23644d = backupMoveRecoverUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = BackupMoveRecoverUI.f87014r;
        this.f23644d.S6();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
