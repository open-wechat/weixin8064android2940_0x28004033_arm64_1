package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.df5;
import wq4.x2;
import wq4.yf5;

/* loaded from: classes.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f306734d;

    /* renamed from: e */
    public Object f306735e;

    /* renamed from: f */
    public int f306736f;

    /* renamed from: g */
    public final /* synthetic */ df5 f306737g;

    /* renamed from: h */
    public final /* synthetic */ int f306738h;

    /* renamed from: i */
    public final /* synthetic */ String f306739i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(df5 df5Var, int i16, String str, Continuation continuation) {
        super(2, continuation);
        this.f306737g = df5Var;
        this.f306738h = i16;
        this.f306739i = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1");
        m mVar = new m(this.f306737g, this.f306738h, this.f306739i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1");
        return mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1");
        Object objInvokeSuspend = ((m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f306736f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            df5 df5Var = this.f306737g;
            int i17 = this.f306738h;
            String str = this.f306739i;
            this.f306734d = df5Var;
            this.f306735e = str;
            this.f306736f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            k kVar = new k(rVar);
            ot3.h.a(df5Var, i17, str, kVar, (yf5) x2.class.newInstance(), true);
            rVar.l(new l(kVar, i17, df5Var));
            obj = rVar.i();
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1");
        return obj;
    }
}
