package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.component.BackedUpConversationAdapter;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.StartRestoringUI;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.repairer.config.roambackup.RepairerConfigRoamNewContactSelectUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import d05.j0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import th1.a2;
import th1.e1;
import th1.n0;
import th1.o1;
import th1.t1;
import th1.v;
import th1.w0;
import th1.w1;
import yg1.q;

/* loaded from: classes7.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StartRestoringUI.RestoreTaskStatusView f87482d;

    /* renamed from: e */
    public final /* synthetic */ ih1.d f87483e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f87484f;

    public g(StartRestoringUI.RestoreTaskStatusView restoreTaskStatusView, ih1.d dVar, com.tencent.wechat.aff.affroam.g gVar) {
        this.f87482d = restoreTaskStatusView;
        this.f87483e = dVar;
        this.f87484f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        Intent intent;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/StartRestoringUI$RestoreTaskStatusView$onInitialState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.f87529x0, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 10L;
        roamBackupRecoverReport28098Struct.f57143e = 3L;
        roamBackupRecoverReport28098Struct.k();
        q qVar = q.f436621a;
        StartRestoringUI.RestoreTaskStatusView restoreTaskStatusView = this.f87482d;
        StartRestoringUI startRestoringUI = restoreTaskStatusView.f87467v;
        if (startRestoringUI == null) {
            o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            throw null;
        }
        com.tencent.wechat.aff.affroam.g gVar = this.f87484f;
        if (!qVar.a(startRestoringUI, this.f87483e, new f(gVar))) {
            m2.j("MicroMsg.StartRestoringUI", "Check permission failed, going to request it.", null);
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/StartRestoringUI$RestoreTaskStatusView$onInitialState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.j("MicroMsg.StartRestoringUI", "try to get restore conversation list.", null);
        StartRestoringUI startRestoringUI2 = restoreTaskStatusView.f87467v;
        if (startRestoringUI2 == null) {
            o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            throw null;
        }
        long j16 = gVar.f202440d;
        int i16 = StartRestoringUI.f87463h;
        int iC = qy1.d.g().c(new RepairerConfigRoamNewContactSelectUI());
        m2.j("RoamBackupExpt", "Exp value of clicfg_roam_backup_new_contact_select_ui is " + iC, null);
        if (iC == 1) {
            intent = new Intent(startRestoringUI2.getContext(), (Class<?>) RoamSelectContactUI.class);
            intent.putExtra("titile", startRestoringUI2.getString(R.string.mvn));
            intent.putExtra("contactListShowSize", true);
            intent.putExtra("contactListSortType", 2);
            intent.putExtra("reportPageId", 11L);
            intent.putExtra("packageId", j16);
            intent.putExtra("contactListPushDownAnim", true);
            j0.a(intent, v.class);
            j0.a(intent, n0.class);
            j0.a(intent, w0.class);
            j0.a(intent, w1.class);
            j0.a(intent, e1.class);
            j0.a(intent, o1.class);
            j0.a(intent, t1.class);
            j0.a(intent, a2.class);
        } else {
            intent = new Intent(startRestoringUI2, (Class<?>) SelectContactUI.class);
            intent.putExtra("contactAdapterClass", BackedUpConversationAdapter.class.getName());
            intent.putExtra("packageId", j16);
            intent.putExtra("reportPageId", 11L);
        }
        startRestoringUI2.startActivityForResult(intent, 126);
        startRestoringUI2.overridePendingTransition(R.anim.df, R.anim.q);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/StartRestoringUI$RestoreTaskStatusView$onInitialState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
