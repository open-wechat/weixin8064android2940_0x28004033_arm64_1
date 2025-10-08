package sh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CheckPackageContentUI f356390d;

    public t0(CheckPackageContentUI checkPackageContentUI) {
        this.f356390d = checkPackageContentUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$showError$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = CheckPackageContentUI.f87380x;
        this.f356390d.S6();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$showError$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
