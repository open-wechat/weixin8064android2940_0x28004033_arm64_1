package sh1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class o3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ph1.u f356337d;

    public o3(ph1.u uVar) {
        this.f356337d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$setupView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ph1.u uVar = this.f356337d;
        if (uVar.isSelectAll()) {
            uVar.unselectAll();
        } else {
            uVar.selectAll();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$setupView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
