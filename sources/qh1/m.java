package qh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.device.NewPcDeviceUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewPcDeviceUI f336998d;

    public m(NewPcDeviceUI newPcDeviceUI) {
        this.f336998d = newPcDeviceUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/device/NewPcDeviceUI$updateView$delay$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f336998d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/device/NewPcDeviceUI$updateView$delay$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
