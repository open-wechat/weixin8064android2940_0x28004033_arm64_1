package am1;

import android.view.MenuItem;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListUI;

/* loaded from: classes3.dex */
public final class v0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CarLicensePlateListUI f4430d;

    public v0(CarLicensePlateListUI carLicensePlateListUI) {
        this.f4430d = carLicensePlateListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f4430d.onBackPressed();
        return true;
    }
}
