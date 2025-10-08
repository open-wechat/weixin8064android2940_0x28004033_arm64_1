package gg1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class e1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f246832d;

    public e1(j1 j1Var) {
        this.f246832d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.BackupPcUI", "onUpdateUIProgress user click start merge.", null);
        if (fg1.c.i().k().e() || fg1.c.i().k().e()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13735, 27, Integer.valueOf(fg1.c.i().j().f228986o));
            fg1.c.i().k().h();
            ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            fg1.c.i().e().f444539a = -22;
            boolean z16 = x8.f182599a;
            this.f246832d.D(-22);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(400L, 64L, 1L, false);
            ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
