package gg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backuppcui.BackupPcUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f246867d;

    public v0(j1 j1Var) {
        this.f246867d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BackupPcUI backupPcUI = this.f246867d.f246846d;
        boolean z16 = BackupPcUI.f87047p;
        backupPcUI.R6();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
