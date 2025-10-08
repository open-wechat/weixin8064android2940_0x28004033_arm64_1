package pq3;

import com.tencent.mm.plugin.sns.SnsStarListDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class z3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f330138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsStarListDataUIC f330139e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(SnsStarListDataUIC snsStarListDataUIC, Continuation continuation) {
        super(2, continuation);
        this.f330139e = snsStarListDataUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$insetStarFeed$1$1");
        z3 z3Var = new z3(this.f330139e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$insetStarFeed$1$1");
        return z3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$insetStarFeed$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$insetStarFeed$1$1");
        Object objInvokeSuspend = ((z3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$insetStarFeed$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$insetStarFeed$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$insetStarFeed$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f330138d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            SnsStarListDataUIC snsStarListDataUIC = this.f330139e;
            ArrayList arrayListD3 = SnsStarListDataUIC.D3(snsStarListDataUIC);
            this.f330138d = 1;
            if (SnsStarListDataUIC.F3(snsStarListDataUIC, arrayListD3, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$insetStarFeed$1$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$insetStarFeed$1$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$insetStarFeed$1$1");
        return f0Var;
    }
}
