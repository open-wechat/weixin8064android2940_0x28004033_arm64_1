package gg1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.backup.backupui.PCChooseConversationUI;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f246875d;

    public y0(j1 j1Var) {
        this.f246875d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j1 j1Var = this.f246875d;
        Intent intent = new Intent(j1Var.f246846d, (Class<?>) PCChooseConversationUI.class);
        intent.putExtra("KEY_IS_BACKUP", true);
        MMWizardActivity.O6(j1Var.f246846d, intent);
        fg1.c.i().m().e();
        fg1.c.i().m().f();
        fg1.c.i().m().d(false);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
