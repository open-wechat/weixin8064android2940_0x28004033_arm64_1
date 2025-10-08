package gg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backuppcui.BackupPcUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f246869d;

    public w0(j1 j1Var) {
        this.f246869d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BackupPcUI backupPcUI = this.f246869d.f246846d;
        boolean z16 = BackupPcUI.f87047p;
        backupPcUI.N6(1);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
