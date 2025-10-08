package am1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f4357d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4358e;

    public i(l lVar, int i16) {
        this.f4357d = lVar;
        this.f4358e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateEditInputLayoutController$init$2$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f4357d.b(this.f4358e);
        ie0.a.h(this, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateEditInputLayoutController$init$2$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
