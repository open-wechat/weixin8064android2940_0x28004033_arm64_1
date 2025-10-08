package cg1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f23630d;

    public t0(y0 y0Var) {
        this.f23630d = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.BackupMoveRecoverUI", "backupmove stop click start merge already move data.", null);
        if (bg1.d.i().j().h()) {
            bg1.d.i().j().j(false);
            ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.e("MicroMsg.BackupMoveRecoverUI", "miss recover merge data.", null);
        bg1.d.i().e().f444539a = -22;
        boolean z16 = x8.f182599a;
        this.f23630d.D(-22);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 6L, 1L, false);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
