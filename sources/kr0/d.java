package kr0;

import com.tencent.maas.camstudio.MJAIGCBridgeService;
import com.tencent.maas.camstudio.MJAIGCSubmitRequest;
import com.tencent.maas.camstudio.MJAIGCSubmitResponse;
import com.tencent.maas.instamovie.base.MJError;
import di5.p;
import jr0.z7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import xq0.s;

/* loaded from: classes6.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f293713d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJAIGCSubmitRequest f293714e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f293715f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f293716g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MJAIGCSubmitRequest mJAIGCSubmitRequest, z7 z7Var, e eVar, Continuation continuation) {
        super(2, continuation);
        this.f293714e = mJAIGCSubmitRequest;
        this.f293715f = z7Var;
        this.f293716g = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f293714e, this.f293715f, this.f293716g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f293713d;
        MJAIGCSubmitRequest mJAIGCSubmitRequest = this.f293714e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s sVar = s.f426691a;
            this.f293713d = 1;
            obj = sVar.b(mJAIGCSubmitRequest, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        cr0.d dVar = (cr0.d) obj;
        MJError mJError = dVar.f205474a;
        z7 z7Var = this.f293715f;
        if (mJError == null) {
            MJAIGCBridgeService mJAIGCBridgeServiceE = z7Var.E();
            MJAIGCSubmitResponse mJAIGCSubmitResponse = dVar.f205475b;
            o.d(mJAIGCSubmitResponse);
            mJAIGCBridgeServiceE.f(mJAIGCSubmitResponse);
            this.f293716g.f293718b.postValue(new cr0.a(cr0.b.f205468d, dVar, null));
        } else {
            z7Var.E().e(mJAIGCSubmitRequest.f29362a, dVar.f205474a);
        }
        return f0.f319900a;
    }
}
