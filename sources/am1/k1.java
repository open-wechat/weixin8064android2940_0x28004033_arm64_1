package am1;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateEditUI;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f4378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f4379e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4380f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p1 f4381g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(Activity activity, String str, p1 p1Var, Continuation continuation) {
        super(2, continuation);
        this.f4379e = activity;
        this.f4380f = str;
        this.f4381g = p1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k1(this.f4379e, this.f4380f, this.f4381g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f4378d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        boolean z16 = true;
        String str = this.f4380f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Activity activity = this.f4379e;
            Intent intent = new Intent(activity, (Class<?>) CarLicensePlateEditUI.class);
            intent.putExtra("INTENT_KEY_DEFAULT_PLATE_TEXT", str);
            this.f4378d = 1;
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
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        Instrumentation.ActivityResult activityResult = (Instrumentation.ActivityResult) obj;
        kotlin.jvm.internal.o.g(activityResult, "<this>");
        int resultCode = activityResult.getResultCode();
        Intent resultData = activityResult.getResultData();
        String stringExtra = null;
        m2.j("MicroMsg.CarLicensePlateListViewPresenter", "startEditUIForUpdate(plateNo:" + str + "), get code:" + resultCode + ", data:" + resultData, null);
        p1 p1Var = this.f4381g;
        if (-2 == resultCode) {
            p1Var.e();
            return f0Var;
        }
        if (-1 == resultCode && resultData != null) {
            stringExtra = resultData.getStringExtra("RESULT_KEY_SUBMITTED_PLATE_TEXT");
        }
        if (stringExtra != null && stringExtra.length() != 0) {
            z16 = false;
        }
        if (!z16 && !kotlin.jvm.internal.o.b(stringExtra, str)) {
            j1 j1Var = new j1(p1Var, str, stringExtra);
            this.f4378d = 2;
            if (bm1.g.d(j1Var, this) == aVar) {
                return aVar;
            }
        }
        return f0Var;
    }
}
