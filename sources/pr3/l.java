package pr3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import uq3.j1;

/* loaded from: classes.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f330289d;

    /* renamed from: e */
    public final /* synthetic */ p f330290e;

    /* renamed from: f */
    public final /* synthetic */ o60.v f330291f;

    /* renamed from: g */
    public final /* synthetic */ Intent f330292g;

    /* renamed from: h */
    public final /* synthetic */ int f330293h;

    /* renamed from: i */
    public final /* synthetic */ Context f330294i;

    /* renamed from: m */
    public final /* synthetic */ String f330295m;

    /* renamed from: n */
    public final /* synthetic */ String f330296n;

    /* renamed from: o */
    public final /* synthetic */ String f330297o;

    /* renamed from: p */
    public final /* synthetic */ int f330298p;

    /* renamed from: q */
    public final /* synthetic */ j1 f330299q;

    /* renamed from: r */
    public final /* synthetic */ String f330300r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, o60.v vVar, Intent intent, int i16, Context context, String str, String str2, String str3, int i17, j1 j1Var, String str4, Continuation continuation) {
        super(2, continuation);
        this.f330290e = pVar;
        this.f330291f = vVar;
        this.f330292g = intent;
        this.f330293h = i16;
        this.f330294i = context;
        this.f330295m = str;
        this.f330296n = str2;
        this.f330297o = str3;
        this.f330298p = i17;
        this.f330299q = j1Var;
        this.f330300r = str4;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$doHalfScreenWeComProfile$3$1");
        l lVar = new l(this.f330290e, this.f330291f, this.f330292g, this.f330293h, this.f330294i, this.f330295m, this.f330296n, this.f330297o, this.f330298p, this.f330299q, this.f330300r, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$doHalfScreenWeComProfile$3$1");
        return lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$doHalfScreenWeComProfile$3$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$doHalfScreenWeComProfile$3$1");
        Object objInvokeSuspend = ((l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$doHalfScreenWeComProfile$3$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$doHalfScreenWeComProfile$3$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$doHalfScreenWeComProfile$3$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f330289d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.f330291f;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.modelbase.NetSceneBase");
            n1 n1Var = (n1) obj2;
            k kVar = new k(this.f330290e, this.f330292g, this.f330293h, this.f330294i, this.f330295m, this.f330296n, this.f330297o, this.f330298p, this.f330299q, this.f330300r);
            this.f330289d = 1;
            this.f330290e.getClass();
            SnsMethodCalculate.markStartTimeMs("request", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            n nVar = new n(n1Var, rVar, kVar);
            rg0.j1.d().a(n1Var.getType(), nVar);
            rVar.l(new m(n1Var, nVar));
            rg0.j1.d().g(n1Var);
            Object objI = rVar.i();
            SnsMethodCalculate.markEndTimeMs("request", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
            if (objI == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$doHalfScreenWeComProfile$3$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$doHalfScreenWeComProfile$3$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$doHalfScreenWeComProfile$3$1");
        return f0Var;
    }
}
