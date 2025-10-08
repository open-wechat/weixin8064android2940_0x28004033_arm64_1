package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.flow.j3;
import wq4.q84;

/* loaded from: classes4.dex */
public final class e0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f340289d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f340290e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q84 f340291f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(q84 q84Var, Continuation continuation) {
        super(3, continuation);
        this.f340291f = q84Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3");
        e0 e0Var = new e0(this.f340291f, (Continuation) obj3);
        e0Var.f340290e = (kotlinx.coroutines.flow.k) obj;
        Object objInvokeSuspend = e0Var.invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f340289d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.k kVar = (kotlinx.coroutines.flow.k) this.f340290e;
            q84 q84Var = this.f340291f;
            String Id = q84Var.f408099d;
            kotlin.jvm.internal.o.f(Id, "Id");
            i2 i2VarC = h0.c(Id);
            this.f340289d = 1;
            if (kVar instanceof j3) {
                throw ((j3) kVar).f292949d;
            }
            SnsMethodCalculate.markStartTimeMs("collect", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3$invokeSuspend$$inlined$map$1");
            Object objA = ((g3) i2VarC).a(new kotlinx.coroutines.flow.v1(new d0(kVar, q84Var)), this);
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                SnsMethodCalculate.markEndTimeMs("collect", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3$invokeSuspend$$inlined$map$1");
            } else {
                SnsMethodCalculate.markEndTimeMs("collect", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3$invokeSuspend$$inlined$map$1");
                objA = f0Var;
            }
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3");
        return f0Var;
    }
}
