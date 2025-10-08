package cg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class f1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupMoveUI f23594d;

    public f1(BackupMoveUI backupMoveUI) {
        this.f23594d = backupMoveUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = BackupMoveUI.f87025p;
        this.f23594d.R6();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
