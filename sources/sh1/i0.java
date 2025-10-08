package sh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckPackageContentUI f356257d;

    public i0(CheckPackageContentUI checkPackageContentUI) {
        this.f356257d = checkPackageContentUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$loadDataImpl$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        view.post(new h0(this.f356257d));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$loadDataImpl$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
