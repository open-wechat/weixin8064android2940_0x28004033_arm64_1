package gg1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f246829d;

    public d1(j1 j1Var) {
        this.f246829d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(13735, 23, Integer.valueOf(fg1.c.i().j().f228986o));
        fg1.c.i().j().e(4);
        fg1.c.i().e().f444539a = 22;
        boolean z16 = x8.f182599a;
        this.f246829d.D(22);
        g0Var.idkeyStat(400L, 16L, 1L, false);
        rg1.b.f345612a.a(6, 1, fg1.c.o().f228981j);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
