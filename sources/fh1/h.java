package fh1;

import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.roamlite.CreateRoamLitePkgUI;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import kotlinx.coroutines.b3;

/* loaded from: classes7.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CreateRoamLitePkgUI f229255d;

    public h(CreateRoamLitePkgUI createRoamLitePkgUI) {
        this.f229255d = createRoamLitePkgUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws InterruptedException {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/roamlite/CreateRoamLitePkgUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CreateRoamLitePkgUI createRoamLitePkgUI = this.f229255d;
        ih1.d dVar = createRoamLitePkgUI.f87279p;
        if (dVar == null) {
            m2.s("MM.Roam.CreateRoamLitePkgUI", "Notify user device is null", null);
        } else {
            Button button = createRoamLitePkgUI.f87277n;
            if (button == null) {
                kotlin.jvm.internal.o.o("createBtn");
                throw null;
            }
            button.setEnabled(false);
            m2.j("MM.Roam.CreateRoamLitePkgUI", "begin save new package", null);
            com.tencent.wechat.aff.affroam.h hVar = new com.tencent.wechat.aff.affroam.h();
            hVar.f202451d = 0L;
            hVar.f202452e = 0;
            String str2 = dVar.f270021a;
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            com.tencent.mm.plugin.backup.roambackup.q0.f87256a.g(false, new e(f0Var, countDownLatch, str2));
            countDownLatch.await();
            m2.j("MM.Roam.CreateRoamLitePkgUI", "getMaxPackageNumberByDevice maxNumber = " + f0Var.f292775d + ", targetDeviceId=" + str2, null);
            int i16 = f0Var.f292775d + 1;
            if (i16 <= 1) {
                str = "WXGBACKUPPACKAGEPREFIX_" + createRoamLitePkgUI.getString(R.string.mwy);
            } else {
                str = "WXGBACKUPPACKAGEPREFIX_" + createRoamLitePkgUI.getString(R.string.mwz, Integer.valueOf(i16));
            }
            com.tencent.wechat.aff.affroam.g gVar = new com.tencent.wechat.aff.affroam.g();
            gVar.f202441e = 0;
            gVar.f202442f = str;
            com.tencent.wechat.aff.affroam.u uVar = new com.tencent.wechat.aff.affroam.u();
            uVar.f202604e = dVar.f270021a;
            uVar.f202603d = dVar.f270022b.h();
            uVar.f202606g = dVar.b();
            uVar.f202605f = dVar.f270025e;
            gVar.f202443g = uVar;
            gVar.f202444h = hh1.q.f261632a.b();
            BackupRangeInfo backupRangeInfo = createRoamLitePkgUI.f87278o;
            if (backupRangeInfo == null) {
                kotlin.jvm.internal.o.o("rangeInfo");
                throw null;
            }
            gVar.f202445i = backupRangeInfo.b();
            gVar.f202446m = 0;
            gVar.f202448o = hVar;
            m2.j("MM.Roam.CreateRoamLitePkgUI", "Try save package to SDK and backend", null);
            ((b3) kotlinx.coroutines.l.d(androidx.lifecycle.z.a(createRoamLitePkgUI), null, null, new m(gVar, createRoamLitePkgUI, null), 3, null)).N(new j(dVar, createRoamLitePkgUI, r3.g(createRoamLitePkgUI, createRoamLitePkgUI.getString(R.string.mwv), false, 3, n.f229274d)));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/roamlite/CreateRoamLitePkgUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
