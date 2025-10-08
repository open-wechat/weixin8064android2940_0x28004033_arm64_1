package kr0;

import com.tencent.maas.camstudio.MJAIGCTaskInfo;
import com.tencent.maas.instamovie.base.MJError;
import di5.p;
import jr0.z7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import xq0.s;

/* loaded from: classes6.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f293706d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJAIGCTaskInfo f293707e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f293708f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(MJAIGCTaskInfo mJAIGCTaskInfo, z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f293707e = mJAIGCTaskInfo;
        this.f293708f = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f293707e, this.f293708f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f293706d;
        MJAIGCTaskInfo mJAIGCTaskInfo = this.f293707e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s sVar = s.f426691a;
            this.f293706d = 1;
            obj = sVar.a(mJAIGCTaskInfo, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MJError mJError = (MJError) obj;
        z7 z7Var = this.f293708f;
        if (mJError == null) {
            z7Var.E().b(mJAIGCTaskInfo.f29372a);
        } else {
            z7Var.E().a(mJAIGCTaskInfo.f29372a, mJError);
        }
        return f0.f319900a;
    }
}
