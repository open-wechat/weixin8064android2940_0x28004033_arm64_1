package sh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageManagerUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.RoamSelectContactUI;
import com.tencent.mm.repairer.config.roambackup.RepairerConfigRoamNewContactSelectUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class t2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PackageManagerUI f356393d;

    public t2(PackageManagerUI packageManagerUI) {
        this.f356393d = packageManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16;
        Intent intent;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + com.tencent.mm.plugin.backup.roambackup.x1.M, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 8L;
        roamBackupRecoverReport28098Struct.f57143e = 3L;
        roamBackupRecoverReport28098Struct.k();
        PackageManagerUI packageManagerUI = this.f356393d;
        com.tencent.wechat.aff.affroam.g gVar = packageManagerUI.f87421f;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        com.tencent.wechat.aff.affroam.h hVar = gVar.f202448o;
        if (hVar.f202452e <= 0) {
            i16 = R.string.mzt;
        } else {
            if (gVar == null) {
                kotlin.jvm.internal.o.o("pkgInfo");
                throw null;
            }
            i16 = hVar.f202451d <= 0 ? R.string.mzn : -1;
        }
        if (i16 > 0) {
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(packageManagerUI);
            b4Var.d(i16);
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        packageManagerUI.getClass();
        int iC = qy1.d.g().c(new RepairerConfigRoamNewContactSelectUI());
        com.tencent.mm.sdk.platformtools.m2.j("RoamBackupExpt", "Exp value of clicfg_roam_backup_new_contact_select_ui is " + iC, null);
        if (iC == 1) {
            intent = new Intent(packageManagerUI.getContext(), (Class<?>) RoamSelectContactUI.class);
            intent.putExtra("titile", packageManagerUI.getString(R.string.mvn));
            intent.putExtra("contactListShowSize", true);
            intent.putExtra("contactListSortType", 2);
            intent.putExtra("reportPageId", 9L);
            com.tencent.wechat.aff.affroam.g gVar2 = packageManagerUI.f87421f;
            if (gVar2 == null) {
                kotlin.jvm.internal.o.o("pkgInfo");
                throw null;
            }
            intent.putExtra("packageId", gVar2.f202440d);
            intent.putExtra("contactListPushDownAnim", true);
            d05.j0.a(intent, th1.v.class);
            d05.j0.a(intent, th1.n0.class);
            d05.j0.a(intent, th1.w0.class);
            d05.j0.a(intent, th1.b1.class);
            d05.j0.a(intent, th1.e1.class);
            d05.j0.a(intent, th1.o1.class);
            d05.j0.a(intent, th1.t1.class);
            d05.j0.a(intent, th1.a2.class);
        } else {
            intent = new Intent(packageManagerUI.getContext(), (Class<?>) CheckPackageContentUI.class);
            com.tencent.wechat.aff.affroam.g gVar3 = packageManagerUI.f87421f;
            if (gVar3 == null) {
                kotlin.jvm.internal.o.o("pkgInfo");
                throw null;
            }
            intent.putExtra("packageId", gVar3.f202440d);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(packageManagerUI, arrayList2.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI", "gotoContactSelectUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        packageManagerUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(packageManagerUI, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI", "gotoContactSelectUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        packageManagerUI.overridePendingTransition(R.anim.df, R.anim.q);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
