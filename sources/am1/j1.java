package am1;

import com.tencent.mm.plugin.car_license_plate.api.entity.MMCarLicensePlateInfo;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListViewContract$ViewModel;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f4367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4368e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4369f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(p1 p1Var, String str, String str2) {
        super(0);
        this.f4367d = p1Var;
        this.f4368e = str;
        this.f4369f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        p1 p1Var = this.f4367d;
        CarLicensePlateListViewContract$ViewModel carLicensePlateListViewContract$ViewModelB = p1Var.b();
        String oldPlate = this.f4368e;
        kotlin.jvm.internal.o.g(oldPlate, "oldPlate");
        String newPlate = this.f4369f;
        kotlin.jvm.internal.o.g(newPlate, "newPlate");
        if (kotlin.jvm.internal.o.b(null, carLicensePlateListViewContract$ViewModelB.f89253d)) {
            carLicensePlateListViewContract$ViewModelB.a(newPlate);
        } else {
            MMCarLicensePlateInfo mMCarLicensePlateInfo = carLicensePlateListViewContract$ViewModelB.f89253d;
            kotlin.jvm.internal.o.d(mMCarLicensePlateInfo);
            ArrayList arrayList = mMCarLicensePlateInfo.f89234d;
            int iIndexOf = arrayList.indexOf(oldPlate);
            if (iIndexOf >= 0) {
                arrayList.add(iIndexOf + 1, newPlate);
                arrayList.remove(iIndexOf);
            } else {
                arrayList.add(newPlate);
            }
        }
        b1 b1Var = p1Var.f4411b;
        if (b1Var != null) {
            b1Var.c(p1Var.b().f89253d);
        }
        return oh5.f0.f319900a;
    }
}
