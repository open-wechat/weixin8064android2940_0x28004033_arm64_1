package nr3;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class n5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f313772d;

    /* renamed from: e */
    public int f313773e;

    /* renamed from: f */
    public final /* synthetic */ int f313774f;

    /* renamed from: g */
    public final /* synthetic */ String f313775g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(int i16, String str, Continuation continuation) {
        super(2, continuation);
        this.f313774f = i16;
        this.f313775g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2");
        n5 n5Var = new n5(this.f313774f, this.f313775g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2");
        return n5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2");
        Object objInvokeSuspend = ((n5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313773e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f313775g;
            this.f313772d = str;
            this.f313773e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
            uq3.x xVar = new uq3.x();
            xVar.f375046a = str;
            adLandingPagesProxy.addAdFinderContract(xVar, this.f313774f, new m5(rVar));
            obj = rVar.i();
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2");
        return obj;
    }
}
