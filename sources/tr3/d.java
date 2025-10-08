package tr3;

import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.p2;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f366741d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f366742e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImproveDataUIC f366743f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, ImproveDataUIC improveDataUIC, Continuation continuation) {
        super(2, continuation);
        this.f366742e = fVar;
        this.f366743f = improveDataUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1");
        d dVar = new d(this.f366742e, this.f366743f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1");
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1");
        ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        uh5.a aVar = uh5.a.f373049d;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1");
        uh5.a aVar2 = uh5.a.f373049d;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1");
        return aVar2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ImproveDataUIC improveDataUIC = this.f366743f;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f366741d;
        f fVar = this.f366742e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                m2.j(f.C3(fVar), "before collect", null);
                kotlinx.coroutines.flow.m2 m2Var = improveDataUIC.F3().f143246v;
                c cVar = new c(fVar, improveDataUIC);
                this.f366741d = 1;
                p2 p2Var = (p2) m2Var;
                p2Var.getClass();
                if (p2.k(p2Var, cVar, this) == aVar) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1");
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1");
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
            }
            oh5.d dVar = new oh5.d();
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1");
            throw dVar;
        } catch (Throwable th6) {
            m2.j(f.C3(fVar), "after collect", null);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1");
            throw th6;
        }
    }
}
