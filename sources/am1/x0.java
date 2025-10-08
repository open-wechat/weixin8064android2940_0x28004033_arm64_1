package am1;

import android.view.View;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListUI;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CarLicensePlateListUI f4435d;

    public x0(CarLicensePlateListUI carLicensePlateListUI) {
        this.f4435d = carLicensePlateListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1$init$1$2$footer$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z0 z0Var = this.f4435d.f89247g;
        if (z0Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        ((p1) z0Var).d();
        ie0.a.h(this, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1$init$1$2$footer$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
