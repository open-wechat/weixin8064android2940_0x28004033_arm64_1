package ls0;

import com.tencent.maas.instamovie.MJAsyncTaskInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f299876e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJAsyncTaskInfo f299877f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(a0 a0Var, MJAsyncTaskInfo mJAsyncTaskInfo, Continuation continuation) {
        super(2, continuation);
        this.f299876e = a0Var;
        this.f299877f = mJAsyncTaskInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f299876e, this.f299877f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299875d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n nVar = new n(this.f299876e, this.f299877f);
            this.f299875d = 1;
            if (pc.f("3002", nVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
