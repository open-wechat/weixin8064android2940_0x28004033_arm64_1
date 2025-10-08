package am1;

import android.view.View;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateEditUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CarLicensePlateEditUI f4416d;

    public r(CarLicensePlateEditUI carLicensePlateEditUI) {
        this.f4416d = carLicensePlateEditUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateEditUI$onPostCreate$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f4416d.onBackPressed();
        ie0.a.h(this, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateEditUI$onPostCreate$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
