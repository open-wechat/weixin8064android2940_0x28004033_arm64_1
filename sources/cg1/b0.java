package cg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveRecoverUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f23562d;

    public b0(y0 y0Var) {
        this.f23562d = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bg1.d.i().h().e();
        bg1.d.i().e().f444539a = -100;
        boolean z16 = x8.f182599a;
        BackupMoveRecoverUI backupMoveRecoverUI = this.f23562d.f23641d;
        boolean z17 = BackupMoveRecoverUI.f87014r;
        backupMoveRecoverUI.N6(1);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
