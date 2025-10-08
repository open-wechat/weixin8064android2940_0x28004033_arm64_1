package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.car_license_plate.api.entity.MMCarLicensePlateInfo;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class z4 implements kb1.y {

    /* renamed from: a */
    public final /* synthetic */ j5 f75348a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75349b;

    public z4(j5 j5Var, com.tencent.mm.plugin.appbrand.y yVar) {
        this.f75348a = j5Var;
        this.f75349b = yVar;
    }

    @Override // kb1.y
    public void a(int i16, ArrayList resultData, int i17, boolean z16) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(resultData, "resultData");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCarLicensePlateChooserViewController", "prompt onMsg, resultCode:" + i16 + ", id:" + i17 + "  userAgreementChecked:" + z16, null);
        boolean z17 = true;
        j5 j5Var = this.f75348a;
        if (1 != i16) {
            j5Var.f75142h.f58997i = 4L;
            j5Var.f75143i.a();
            return;
        }
        MMCarLicensePlateInfo mMCarLicensePlateInfo = j5Var.h().f89253d;
        String str = (mMCarLicensePlateInfo == null || (arrayList = mMCarLicensePlateInfo.f89234d) == null) ? null : (String) ph5.n0.Y(arrayList, i17);
        if (str != null && str.length() != 0) {
            z17 = false;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCarLicensePlateChooserViewController", "prompt onMsg, invalid avatarId(index):" + i17, null);
        } else {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new y4(str, this.f75349b, z16, null), 3, null);
            j5Var.f75142h.f58997i = 3L;
            j5Var.f75143i.b(str);
        }
    }
}
