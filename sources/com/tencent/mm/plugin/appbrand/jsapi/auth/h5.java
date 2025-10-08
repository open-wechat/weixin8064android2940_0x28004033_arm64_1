package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.app.Instrumentation;
import android.content.Intent;
import com.tencent.mm.plugin.car_license_plate.api.entity.MMCarLicensePlateInfo;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListViewContract$ViewModel;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class h5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j5 f75111d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(j5 j5Var) {
        super(1);
        this.f75111d = j5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList arrayList;
        Instrumentation.ActivityResult it = (Instrumentation.ActivityResult) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int resultCode = it.getResultCode();
        Intent resultData = it.getResultData();
        if (-1 == resultCode && resultData != null) {
            ArrayList<String> stringArrayListExtra = resultData.getStringArrayListExtra("RESULT_KEY_UPDATED_LIST");
            j5 j5Var = this.f75111d;
            CarLicensePlateListViewContract$ViewModel carLicensePlateListViewContract$ViewModelH = j5Var.h();
            MMCarLicensePlateInfo mMCarLicensePlateInfo = carLicensePlateListViewContract$ViewModelH.f89253d;
            if (mMCarLicensePlateInfo == null || (arrayList = mMCarLicensePlateInfo.f89234d) == null) {
                arrayList = new ArrayList();
            }
            androidx.recyclerview.widget.c0 c0VarA = androidx.recyclerview.widget.h0.a(new am1.s0(arrayList, stringArrayListExtra == null ? new ArrayList<>() : stringArrayListExtra), true);
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            c0VarA.a(new g5(c0Var));
            if (c0Var.f292771d) {
                carLicensePlateListViewContract$ViewModelH.b(stringArrayListExtra);
                j5Var.c(carLicensePlateListViewContract$ViewModelH.f89253d);
            }
        }
        return oh5.f0.f319900a;
    }
}
