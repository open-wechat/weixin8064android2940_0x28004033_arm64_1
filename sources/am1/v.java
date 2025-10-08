package am1;

import android.content.Intent;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateEditUI;

/* loaded from: classes7.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CarLicensePlateEditUI f4428d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4429e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(CarLicensePlateEditUI carLicensePlateEditUI, String str) {
        super(0);
        this.f4428d = carLicensePlateEditUI;
        this.f4429e = str;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = CarLicensePlateEditUI.f89239m;
        CarLicensePlateEditUI carLicensePlateEditUI = this.f4428d;
        carLicensePlateEditUI.getClass();
        carLicensePlateEditUI.setResult(-1, new Intent().putExtra("RESULT_KEY_SUBMITTED_PLATE_TEXT", this.f4429e));
        carLicensePlateEditUI.finish();
        return oh5.f0.f319900a;
    }
}
