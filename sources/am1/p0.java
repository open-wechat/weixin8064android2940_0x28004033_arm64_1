package am1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListUI;

/* loaded from: classes8.dex */
public final class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CarLicensePlateListUI f4408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4409e;

    public p0(CarLicensePlateListUI carLicensePlateListUI, String str) {
        this.f4408d = carLicensePlateListUI;
        this.f4409e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        z0 z0Var = this.f4408d.f89247g;
        if (z0Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        p1 p1Var = (p1) z0Var;
        String plateNo = this.f4409e;
        kotlin.jvm.internal.o.g(plateNo, "plateNo");
        kotlinx.coroutines.l.d(p1Var.a(), null, null, new g1(plateNo, p1Var, null), 3, null);
    }
}
