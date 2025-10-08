package gg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backuppcui.BackupPcUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f246824d;

    public c1(j1 j1Var) {
        this.f246824d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fg1.c.i().h().e();
        fg1.c.i().l().e(true);
        fg1.c.i().e().f444539a = -100;
        boolean z16 = x8.f182599a;
        BackupPcUI backupPcUI = this.f246824d.f246846d;
        boolean z17 = BackupPcUI.f87047p;
        backupPcUI.N6(1);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
