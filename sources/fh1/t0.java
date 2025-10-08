package fh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import com.tencent.mm.plugin.backup.roambackup.ui.component.BackedUpConversationAdapter;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.RoamSelectContactUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.repairer.config.roambackup.RepairerConfigRoamNewContactSelectUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import th1.a2;
import th1.e1;
import th1.o1;
import th1.t1;
import th1.w1;

/* loaded from: classes7.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoamLiteTaskDetailUI f229302d;

    public t0(RoamLiteTaskDetailUI roamLiteTaskDetailUI) {
        this.f229302d = roamLiteTaskDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        Intent intent;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/roamlite/RoamLiteTaskDetailUI$updateStatus$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeakReference weakReference = RoamLiteTaskDetailUI.f87286p;
        m2.j("MM.Roam.RoamLiteTaskDetailUI", "try to get restore conversation list.", null);
        RoamLiteTaskDetailUI roamLiteTaskDetailUI = this.f229302d;
        long j16 = roamLiteTaskDetailUI.f87287e;
        roamLiteTaskDetailUI.getClass();
        int iC = qy1.d.g().c(new RepairerConfigRoamNewContactSelectUI());
        m2.j("RoamBackupExpt", "Exp value of clicfg_roam_backup_new_contact_select_ui is " + iC, null);
        if (iC == 1) {
            intent = new Intent(roamLiteTaskDetailUI.getContext(), (Class<?>) RoamSelectContactUI.class);
            intent.putExtra("titile", roamLiteTaskDetailUI.getString(R.string.mvn));
            intent.putExtra("contactListShowSize", true);
            intent.putExtra("contactListSortType", 2);
            x1 x1Var = x1.f87503f;
            intent.putExtra("reportPageId", 11L);
            intent.putExtra("packageId", j16);
            intent.putExtra("contactListPushDownAnim", true);
            d05.j0.a(intent, th1.v.class);
            d05.j0.a(intent, th1.n0.class);
            d05.j0.a(intent, th1.w0.class);
            d05.j0.a(intent, w1.class);
            d05.j0.a(intent, e1.class);
            d05.j0.a(intent, o1.class);
            d05.j0.a(intent, t1.class);
            d05.j0.a(intent, a2.class);
        } else {
            intent = new Intent(roamLiteTaskDetailUI, (Class<?>) SelectContactUI.class);
            intent.putExtra("contactAdapterClass", BackedUpConversationAdapter.class.getName());
            intent.putExtra("packageId", j16);
            x1 x1Var2 = x1.f87503f;
            intent.putExtra("reportPageId", 11L);
        }
        roamLiteTaskDetailUI.startActivityForResult(intent, 126);
        roamLiteTaskDetailUI.overridePendingTransition(R.anim.df, R.anim.q);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/roamlite/RoamLiteTaskDetailUI$updateStatus$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
