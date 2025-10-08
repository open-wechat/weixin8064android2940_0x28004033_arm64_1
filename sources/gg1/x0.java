package gg1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f246872d;

    public x0(j1 j1Var) {
        this.f246872d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fg1.c.i().j().e(2);
        fg1.c.i().e().f444539a = 12;
        boolean z16 = x8.f182599a;
        j1 j1Var = this.f246872d;
        j1Var.D(12);
        j1Var.f246846d.T6();
        fg1.c.i().m().e();
        fg1.c.i().m().f();
        fg1.c.i().m().d(true);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(400L, 7L, 1L, false);
        g0Var.c(13735, 9, Integer.valueOf(fg1.c.i().j().f228986o));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
