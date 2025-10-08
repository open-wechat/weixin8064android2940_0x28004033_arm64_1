package nh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.MmAoaManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.widget.dialog.v1;
import com.tencent.wechat.aff.affroam.s1;
import java.util.ArrayList;
import jh1.f0;

/* loaded from: classes7.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ih1.d f311487d;

    /* renamed from: e */
    public final /* synthetic */ f0 f311488e;

    /* renamed from: f */
    public final /* synthetic */ u f311489f;

    /* renamed from: g */
    public final /* synthetic */ v1 f311490g;

    public q(ih1.d dVar, f0 f0Var, u uVar, v1 v1Var) {
        this.f311487d = dVar;
        this.f311488e = f0Var;
        this.f311489f = uVar;
        this.f311490g = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/BackupUIUtils$showConnectionSwitchBottomDialog$2$1$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.backup.roambackup.u uVar = com.tencent.mm.plugin.backup.roambackup.u.f87310a;
        ih1.d dVar = this.f311487d;
        s1 s1VarC = uVar.c(dVar.f270021a);
        String str = z.f182616a;
        if (s1VarC == null) {
            m2.e("BackupUIUtils", "Device manager is null, deviceInfo=" + dVar, null);
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/BackupUIUtils$showConnectionSwitchBottomDialog$2$1$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        StringBuilder sb6 = new StringBuilder("start task now, device=");
        sb6.append(dVar);
        sb6.append(", task=");
        f0 f0Var = this.f311488e;
        sb6.append(f0Var);
        sb6.append(", pkgId=");
        sb6.append(f0Var.f279950i);
        m2.j("BackupUIUtils", sb6.toString(), null);
        f0Var.start();
        MmAoaManager mmAoaManager = MmAoaManager.f87130a;
        com.tencent.mm.plugin.backup.roambackup.k kVar = this.f311489f.f311495e;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("accessoryListener");
            throw null;
        }
        mmAoaManager.g(kVar);
        this.f311490g.o();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/BackupUIUtils$showConnectionSwitchBottomDialog$2$1$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
