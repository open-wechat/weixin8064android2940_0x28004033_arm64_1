package am1;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListUI;
import tw4.t4;

/* loaded from: classes8.dex */
public final class q0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CarLicensePlateListUI f4414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4415e;

    public q0(CarLicensePlateListUI carLicensePlateListUI, String str) {
        this.f4414d = carLicensePlateListUI;
        this.f4415e = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getGroupId() == 0 && menuItem.getItemId() == 0) {
            CarLicensePlateListUI carLicensePlateListUI = this.f4414d;
            String string = carLicensePlateListUI.getString(R.string.aqy);
            CarLicensePlateListUI carLicensePlateListUI2 = this.f4414d;
            tw4.e1.A(carLicensePlateListUI, string, "", carLicensePlateListUI2.getString(R.string.f46338t0), carLicensePlateListUI2.getString(R.string.f46319sg), new p0(carLicensePlateListUI2, this.f4415e), null, R.color.f35461ch);
        }
    }
}
