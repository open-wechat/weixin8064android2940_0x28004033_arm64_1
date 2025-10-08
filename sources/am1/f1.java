package am1;

import com.tencent.mm.plugin.car_license_plate.api.entity.MMCarLicensePlateInfo;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f4344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4345e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(p1 p1Var, String str) {
        super(0);
        this.f4344d = p1Var;
        this.f4345e = str;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList;
        p1 p1Var = this.f4344d;
        MMCarLicensePlateInfo mMCarLicensePlateInfo = p1Var.b().f89253d;
        if (mMCarLicensePlateInfo != null && (arrayList = mMCarLicensePlateInfo.f89234d) != null) {
            arrayList.remove(this.f4345e);
        }
        b1 b1Var = p1Var.f4411b;
        if (b1Var != null) {
            b1Var.c(p1Var.b().f89253d);
        }
        return oh5.f0.f319900a;
    }
}
