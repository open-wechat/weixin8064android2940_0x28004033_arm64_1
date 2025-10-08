package am1;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateEditUI;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f4360d;

    /* renamed from: e */
    public final /* synthetic */ Activity f4361e;

    /* renamed from: f */
    public final /* synthetic */ p1 f4362f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(Activity activity, p1 p1Var, Continuation continuation) {
        super(2, continuation);
        this.f4361e = activity;
        this.f4362f = p1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i1(this.f4361e, this.f4362f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f4360d;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Activity activity = this.f4361e;
            Intent intent = new Intent(activity, (Class<?>) CarLicensePlateEditUI.class);
            this.f4360d = 1;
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
        Instrumentation.ActivityResult activityResult = (Instrumentation.ActivityResult) obj;
        kotlin.jvm.internal.o.g(activityResult, "<this>");
        int resultCode = activityResult.getResultCode();
        Intent resultData = activityResult.getResultData();
        String stringExtra = null;
        m2.j("MicroMsg.CarLicensePlateListViewPresenter", "startEditUIForCreate, get code:" + resultCode + ", data:" + resultData, null);
        if (-1 == resultCode && resultData != null) {
            stringExtra = resultData.getStringExtra("RESULT_KEY_SUBMITTED_PLATE_TEXT");
        }
        if (stringExtra != null && stringExtra.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            h1 h1Var = new h1(this.f4362f, stringExtra);
            this.f4360d = 2;
            if (bm1.g.d(h1Var, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
