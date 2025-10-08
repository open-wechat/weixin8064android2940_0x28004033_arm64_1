package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListUI;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListViewContract$ViewModel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class f5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f75075d;

    /* renamed from: e */
    public final /* synthetic */ Activity f75076e;

    /* renamed from: f */
    public final /* synthetic */ CarLicensePlateListViewContract$ViewModel f75077f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f75078g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(Activity activity, CarLicensePlateListViewContract$ViewModel carLicensePlateListViewContract$ViewModel, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f75076e = activity;
        this.f75077f = carLicensePlateListViewContract$ViewModel;
        this.f75078g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f5(this.f75076e, this.f75077f, this.f75078g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f75075d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Activity activity = this.f75076e;
            Intent intent = new Intent(activity, (Class<?>) CarLicensePlateListUI.class);
            CarLicensePlateListViewContract$ViewModel carLicensePlateListViewContract$ViewModel = this.f75077f;
            if (carLicensePlateListViewContract$ViewModel != null) {
                intent.putExtra("INTENT_KEY_VIEW_MODEL", carLicensePlateListViewContract$ViewModel);
            }
            this.f75075d = 1;
            obj = bm1.g.c(activity, intent, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        e5 e5Var = new e5(this.f75078g, (Instrumentation.ActivityResult) obj);
        this.f75075d = 2;
        if (bm1.g.d(e5Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
