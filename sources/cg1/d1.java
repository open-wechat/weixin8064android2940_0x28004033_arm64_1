package cg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f23575d;

    public d1(e1 e1Var) {
        this.f23575d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveUI$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bg1.d.i().h().e();
        bg1.d.i().k().e(true);
        bg1.d.i().e().f444539a = -100;
        boolean z16 = x8.f182599a;
        BackupMoveUI backupMoveUI = this.f23575d.f23583d;
        int i16 = BackupMoveUI.f87025p;
        backupMoveUI.N6(1);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveUI$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
