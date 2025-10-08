package gg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backuppcui.BackupPcUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f246865d;

    public u0(j1 j1Var) {
        this.f246865d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BackupPcUI.Q6(this.f246865d.f246846d);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
