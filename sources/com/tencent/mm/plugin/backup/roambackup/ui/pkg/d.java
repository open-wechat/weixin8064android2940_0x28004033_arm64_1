package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.StartRestoringUI;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import jh1.d1;
import kotlin.jvm.internal.o;
import oh5.l;

/* loaded from: classes7.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StartRestoringUI.RestoreTaskStatusView f87477d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f87478e;

    /* renamed from: f */
    public final /* synthetic */ ih1.d f87479f;

    public d(StartRestoringUI.RestoreTaskStatusView restoreTaskStatusView, com.tencent.wechat.aff.affroam.g gVar, ih1.d dVar) {
        this.f87477d = restoreTaskStatusView;
        this.f87478e = gVar;
        this.f87479f = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/StartRestoringUI$RestoreTaskStatusView$onInitialState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.f87512p0, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 10L;
        roamBackupRecoverReport28098Struct.f57143e = 2L;
        roamBackupRecoverReport28098Struct.k();
        ih1.d dVar = this.f87479f;
        StartRestoringUI.RestoreTaskStatusView restoreTaskStatusView = this.f87477d;
        com.tencent.wechat.aff.affroam.g gVar = this.f87478e;
        l lVarA = restoreTaskStatusView.a(gVar, dVar, false);
        d1 d1Var = (d1) lVarA.f319907d;
        ((Boolean) lVarA.f319908e).booleanValue();
        if (d1Var == d1.f279930d) {
            m2.j("MicroMsg.StartRestoringUI", "task launched(pkgId=" + gVar.f202440d + "), finish current activity.", null);
            StartRestoringUI startRestoringUI = restoreTaskStatusView.f87467v;
            if (startRestoringUI == null) {
                o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                throw null;
            }
            if (startRestoringUI == null) {
                o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                throw null;
            }
            startRestoringUI.setResult(-1, startRestoringUI.getIntent());
            StartRestoringUI startRestoringUI2 = restoreTaskStatusView.f87467v;
            if (startRestoringUI2 == null) {
                o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                throw null;
            }
            startRestoringUI2.L6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/StartRestoringUI$RestoreTaskStatusView$onInitialState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
