package am1;

import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateEditUI;

/* loaded from: classes7.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zl1.f f4425d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CarLicensePlateEditUI f4426e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(zl1.f fVar, CarLicensePlateEditUI carLicensePlateEditUI) {
        super(0);
        this.f4425d = fVar;
        this.f4426e = carLicensePlateEditUI;
    }

    @Override // di5.a
    public Object invoke() {
        zl1.f fVar = this.f4425d;
        if (fVar.f446021e == -17500) {
            CarLicensePlateEditUI carLicensePlateEditUI = this.f4426e;
            carLicensePlateEditUI.setResult(-2);
            carLicensePlateEditUI.finish();
        } else {
            bm1.g.b(fVar);
        }
        return oh5.f0.f319900a;
    }
}
