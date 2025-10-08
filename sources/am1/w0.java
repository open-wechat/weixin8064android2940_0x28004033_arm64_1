package am1;

import android.view.View;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListUI;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CarLicensePlateListUI f4434d;

    public w0(CarLicensePlateListUI carLicensePlateListUI) {
        this.f4434d = carLicensePlateListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1$init$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z0 z0Var = this.f4434d.f89247g;
        if (z0Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        ((p1) z0Var).d();
        ie0.a.h(this, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1$init$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
