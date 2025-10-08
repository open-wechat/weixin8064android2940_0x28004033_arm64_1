package nh1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.widget.dialog.v1;
import com.tencent.wechat.aff.affroam.s1;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ih1.d f311480d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f311481e;

    public l(ih1.d dVar, v1 v1Var) {
        this.f311480d = dVar;
        this.f311481e = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/BackupUIUtils$showBottomSheetSwitchToUsb$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.backup.roambackup.u uVar = com.tencent.mm.plugin.backup.roambackup.u.f87310a;
        ih1.d dVar = this.f311480d;
        s1 s1VarC = uVar.c(dVar.f270021a);
        String str = z.f182616a;
        if (s1VarC == null) {
            m2.e("BackupUIUtils", "Device manager is null, deviceInfo=" + dVar, null);
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/BackupUIUtils$showBottomSheetSwitchToUsb$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.j("BackupUIUtils", "Disconnect device now, device=" + dVar, null);
        s1VarC.b(new k(dVar));
        this.f311481e.o();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/BackupUIUtils$showBottomSheetSwitchToUsb$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
