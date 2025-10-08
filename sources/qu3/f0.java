package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.flow.j3;

/* loaded from: classes4.dex */
public final class f0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f340302d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f340303e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f340304f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(String str, Continuation continuation) {
        super(3, continuation);
        this.f340304f = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getThumbDownloadFlow$flow$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getThumbDownloadFlow$flow$1");
        f0 f0Var = new f0(this.f340304f, (Continuation) obj3);
        f0Var.f340303e = (kotlinx.coroutines.flow.k) obj;
        Object objInvokeSuspend = f0Var.invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getThumbDownloadFlow$flow$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getThumbDownloadFlow$flow$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getThumbDownloadFlow$flow$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f340302d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.k kVar = (kotlinx.coroutines.flow.k) this.f340303e;
            String cacheName = this.f340304f;
            kotlin.jvm.internal.o.f(cacheName, "$cacheName");
            i2 i2VarB = h0.b(cacheName);
            this.f340302d = 1;
            if (kVar instanceof j3) {
                throw ((j3) kVar).f292949d;
            }
            Object objA = ((g3) i2VarB).a(new kotlinx.coroutines.flow.v1(kVar), this);
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getThumbDownloadFlow$flow$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getThumbDownloadFlow$flow$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getThumbDownloadFlow$flow$1");
        return f0Var;
    }
}
