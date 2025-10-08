package am1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateEditUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CarLicensePlateEditUI f4421d;

    public s(CarLicensePlateEditUI carLicensePlateEditUI) {
        this.f4421d = carLicensePlateEditUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateEditUI$onPostCreate$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CarLicensePlateEditUI carLicensePlateEditUI = this.f4421d;
        l lVar = carLicensePlateEditUI.f89240f;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("inputLayoutController");
            throw null;
        }
        String str = lVar.f4385d;
        if (kotlin.jvm.internal.o.b(str, carLicensePlateEditUI.f89243i)) {
            carLicensePlateEditUI.setResult(-1, new Intent().putExtra("RESULT_KEY_SUBMITTED_PLATE_TEXT", str));
            carLicensePlateEditUI.finish();
        } else {
            kotlinx.coroutines.l.d(carLicensePlateEditUI.f89238e, null, null, new w(carLicensePlateEditUI, str, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateEditUI$onPostCreate$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
