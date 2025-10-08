package sh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.ui.component.AllConversationAdapter;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.RoamSelectContactUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;
import com.tencent.mm.repairer.config.roambackup.RepairerConfigRoamNewContactSelectUI;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes7.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupRangeManagerUI f356268d;

    public j(BackupRangeManagerUI backupRangeManagerUI) {
        this.f356268d = backupRangeManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        Intent intent;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/BackupRangeManagerUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Calendar calendar = BackupRangeManagerUI.f87366u;
        BackupRangeManagerUI backupRangeManagerUI = this.f356268d;
        backupRangeManagerUI.getClass();
        int iC = qy1.d.g().c(new RepairerConfigRoamNewContactSelectUI());
        com.tencent.mm.sdk.platformtools.m2.j("RoamBackupExpt", "Exp value of clicfg_roam_backup_new_contact_select_ui is " + iC, null);
        if (iC == 1) {
            intent = new Intent(backupRangeManagerUI, (Class<?>) RoamSelectContactUI.class);
            if (backupRangeManagerUI.f87367e < 0) {
                intent.putExtra("contactListShowSize", true);
                intent.putExtra("contactListSortType", 3);
            } else {
                intent.putExtra("contactListShowSize", false);
                intent.putExtra("contactListSortType", 1);
            }
            intent.putExtra("titile", backupRangeManagerUI.getString(R.string.mzg));
            BackupRangeInfo backupRangeInfo = backupRangeManagerUI.f87369g;
            if (backupRangeInfo == null) {
                kotlin.jvm.internal.o.o("rangeInfo");
                throw null;
            }
            intent.putExtra("already_select_contact", (String[]) backupRangeInfo.f87305f.toArray(new String[0]));
            com.tencent.mm.plugin.backup.roambackup.x1 x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87503f;
            intent.putExtra("reportPageId", 4L);
            intent.putExtra("contactListPushDownAnim", true);
            d05.j0.a(intent, th1.f.class);
            d05.j0.a(intent, th1.n0.class);
            d05.j0.a(intent, th1.w0.class);
            d05.j0.a(intent, th1.w1.class);
            d05.j0.a(intent, th1.e1.class);
            d05.j0.a(intent, th1.o1.class);
            d05.j0.a(intent, th1.t1.class);
            d05.j0.a(intent, th1.a2.class);
        } else {
            intent = new Intent(backupRangeManagerUI, (Class<?>) SelectContactUI.class);
            intent.putExtra("contactAdapterClass", AllConversationAdapter.class.getName());
            BackupRangeInfo backupRangeInfo2 = backupRangeManagerUI.f87369g;
            if (backupRangeInfo2 == null) {
                kotlin.jvm.internal.o.o("rangeInfo");
                throw null;
            }
            intent.putExtra("already_select_contact", (String[]) backupRangeInfo2.f87305f.toArray(new String[0]));
            intent.putExtra("contactListShowSize", backupRangeManagerUI.f87367e < 0);
            com.tencent.mm.plugin.backup.roambackup.x1 x1Var2 = com.tencent.mm.plugin.backup.roambackup.x1.f87503f;
            intent.putExtra("reportPageId", 4L);
        }
        backupRangeManagerUI.startActivityForResult(intent, 126);
        backupRangeManagerUI.overridePendingTransition(R.anim.df, R.anim.q);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/BackupRangeManagerUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
