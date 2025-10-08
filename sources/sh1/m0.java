package sh1;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class m0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: d */
    public final /* synthetic */ CheckPackageContentUI f356306d;

    public m0(CheckPackageContentUI checkPackageContentUI) {
        this.f356306d = checkPackageContentUI;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$onCreate$2", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        CheckPackageContentUI checkPackageContentUI = this.f356306d;
        CheckPackageContentUI.Q6(checkPackageContentUI, checkPackageContentUI.f87394v, i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + com.tencent.mm.plugin.backup.roambackup.x1.V, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 9L;
        roamBackupRecoverReport28098Struct.f57143e = 4L;
        roamBackupRecoverReport28098Struct.k();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$onCreate$2", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }
}
