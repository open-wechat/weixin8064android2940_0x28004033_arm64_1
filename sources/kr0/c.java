package kr0;

import com.tencent.maas.camstudio.MJAIGCBridgeService;
import com.tencent.maas.camstudio.MJAIGCQueryResponse;
import com.tencent.maas.camstudio.MJAIGCTaskInfo;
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
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f293709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJAIGCTaskInfo f293710e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f293711f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f293712g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MJAIGCTaskInfo mJAIGCTaskInfo, z7 z7Var, e eVar, Continuation continuation) {
        super(2, continuation);
        this.f293710e = mJAIGCTaskInfo;
        this.f293711f = z7Var;
        this.f293712g = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f293710e, this.f293711f, this.f293712g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f293709d;
        MJAIGCTaskInfo mJAIGCTaskInfo = this.f293710e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s sVar = s.f426691a;
            this.f293709d = 1;
            obj = sVar.d(mJAIGCTaskInfo, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        cr0.c cVar = (cr0.c) obj;
        MJError mJError = cVar.f205471a;
        z7 z7Var = this.f293711f;
        if (mJError == null) {
            MJAIGCBridgeService mJAIGCBridgeServiceE = z7Var.E();
            MJAIGCQueryResponse mJAIGCQueryResponse = cVar.f205472b;
            o.d(mJAIGCQueryResponse);
            mJAIGCBridgeServiceE.d(mJAIGCQueryResponse);
            this.f293712g.f293718b.postValue(new cr0.a(cr0.b.f205469e, null, cVar));
        } else {
            z7Var.E().c(mJAIGCTaskInfo.f29372a, cVar.f205471a);
        }
        return f0.f319900a;
    }
}
