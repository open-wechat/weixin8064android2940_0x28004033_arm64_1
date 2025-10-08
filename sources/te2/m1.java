package te2;

import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.eh1;
import wq4.ur1;

/* loaded from: classes.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f363977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f363978e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ur1 f363979f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(o2 o2Var, ur1 ur1Var, Continuation continuation) {
        super(2, continuation);
        this.f363978e = o2Var;
        this.f363979f = ur1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m1(this.f363978e, this.f363979f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, NumberFormatException {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f363977d;
        o2 o2Var = this.f363978e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l0 l0Var = l0.f363972a;
            MMActivity mMActivity = o2Var.f363996e;
            this.f363977d = 1;
            obj = l0Var.e(mMActivity, this.f363979f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar = (oh5.l) obj;
        eh1 eh1Var = (eh1) lVar.f319908e;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        Object obj2 = lVar.f319907d;
        if (eh1Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateViewCallback", "create lottery bill_status:" + eh1Var.getInteger(1) + '(' + ((String) obj2) + ")!", null);
            int integer = eh1Var.getInteger(1);
            if (integer == 1) {
                tb2.e eVar = tb2.e.f363001m;
                if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).P) {
                    f fVar = o2Var.f363997f;
                    if (fVar != null) {
                        ((x0) fVar).i((ur1) eh1Var.getCustom(3), eh1Var.getInteger(2));
                    }
                    f0Var = null;
                } else {
                    f fVar2 = o2Var.f363997f;
                    if (fVar2 != null) {
                        ((x0) fVar2).t();
                    }
                    f0Var = null;
                }
            } else if (integer == 2) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveLotteryCreateViewCallback", "create lottery fail " + ((String) obj2) + '!', null);
            }
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveLotteryCreateViewCallback", "tryCreateLottery fail " + ((String) obj2) + '!', null);
        }
        return f0Var2;
    }
}
