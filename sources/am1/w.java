package am1;

import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateEditUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f4431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CarLicensePlateEditUI f4432e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4433f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(CarLicensePlateEditUI carLicensePlateEditUI, String str, Continuation continuation) {
        super(2, continuation);
        this.f4432e = carLicensePlateEditUI;
        this.f4433f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f4432e, this.f4433f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f4431d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        String str = this.f4433f;
        CarLicensePlateEditUI carLicensePlateEditUI = this.f4432e;
        try {
        } catch (zl1.f e16) {
            u uVar = new u(e16, carLicensePlateEditUI);
            this.f4431d = 3;
            if (bm1.g.d(uVar, this) == aVar) {
                return aVar;
            }
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = carLicensePlateEditUI.f89243i;
            if (str2 == null || str2.length() == 0) {
                zl1.d dVar = new zl1.d(str);
                this.f4431d = 1;
                if (dVar.e(this) == aVar) {
                    return aVar;
                }
            } else {
                String str3 = carLicensePlateEditUI.f89243i;
                kotlin.jvm.internal.o.d(str3);
                zl1.k kVar = new zl1.k(str3, str);
                this.f4431d = 2;
                if (kVar.e(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                if (i16 == 3) {
                    ResultKt.throwOnFailure(obj);
                    return f0Var;
                }
                if (i16 == 4) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        v vVar = new v(carLicensePlateEditUI, str);
        this.f4431d = 4;
        return bm1.g.d(vVar, this) == aVar ? aVar : f0Var;
    }
}
