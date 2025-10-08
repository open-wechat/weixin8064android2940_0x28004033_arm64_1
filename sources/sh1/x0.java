package sh1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y0 f356436d;

    /* renamed from: e */
    public final /* synthetic */ ih1.d f356437e;

    public x0(y0 y0Var, ih1.d dVar) {
        this.f356436d = y0Var;
        this.f356437e = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/CreatePackageUI$DeviceListAdapter$getView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f356436d.f356447g;
        if (lVar != null) {
            lVar.invoke(this.f356437e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CreatePackageUI$DeviceListAdapter$getView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
