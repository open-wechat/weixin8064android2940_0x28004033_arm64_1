package ls0;

import com.tencent.maas.instamovie.MJAsyncTaskInfo;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class fc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f299592d;

    /* renamed from: e, reason: collision with root package name */
    public Object f299593e;

    /* renamed from: f, reason: collision with root package name */
    public Object f299594f;

    /* renamed from: g, reason: collision with root package name */
    public int f299595g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f299596h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f299597i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f299598m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f299599n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc(di5.l lVar, String str, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f299597i = lVar;
        this.f299598m = str;
        this.f299599n = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        fc fcVar = new fc(this.f299597i, this.f299598m, this.f299599n, continuation);
        fcVar.f299596h = obj;
        return fcVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fc) create((zk5.r0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        zk5.r0 r0Var;
        MJAsyncTaskInfo mJAsyncTaskInfo;
        kotlinx.coroutines.r rVar;
        di5.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299595g;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r0Var = (zk5.r0) this.f299596h;
            String str = this.f299598m;
            di5.l lVar2 = this.f299599n;
            this.f299596h = r0Var;
            di5.l lVar3 = this.f299597i;
            this.f299592d = lVar3;
            this.f299593e = str;
            this.f299594f = lVar2;
            this.f299595g = 1;
            kotlinx.coroutines.r rVar2 = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar2.j();
            long jCurrentTimeMillis = System.currentTimeMillis();
            MJAsyncTaskInfo mJAsyncTaskInfo2 = (MJAsyncTaskInfo) lVar3.invoke(new dc(r0Var, str));
            MJError mJError = mJAsyncTaskInfo2.f29555a;
            ms0.b bVar = ms0.b.f306467a;
            if (mJError == null || !rVar2.m()) {
                mJAsyncTaskInfo = mJAsyncTaskInfo2;
                rVar = rVar2;
                lVar = lVar2;
                rVar.r(f0Var, null);
                ms0.b.d(bVar, str, System.currentTimeMillis() - jCurrentTimeMillis, 0, 4, null);
            } else {
                MJError error = mJAsyncTaskInfo2.f29555a;
                kotlin.jvm.internal.o.f(error, "error");
                mJAsyncTaskInfo = mJAsyncTaskInfo2;
                rVar = rVar2;
                lVar = lVar2;
                ms0.b.b(bVar, str, error, System.currentTimeMillis() - jCurrentTimeMillis, 0, 8, null);
                Result.Companion companion = Result.INSTANCE;
                rVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new n7(error))));
            }
            rVar.l(new cc(str, jCurrentTimeMillis, lVar, mJAsyncTaskInfo));
            if (rVar.i() == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0Var = (zk5.r0) this.f299596h;
            ResultKt.throwOnFailure(obj);
        }
        zk5.q0 q0Var = (zk5.q0) r0Var;
        q0Var.getClass();
        zk5.x0.a(q0Var, null, 1, null);
        ec ecVar = new ec(this.f299598m);
        this.f299596h = null;
        this.f299592d = null;
        this.f299593e = null;
        this.f299594f = null;
        this.f299595g = 2;
        return zk5.p0.a(r0Var, ecVar, this) == aVar ? aVar : f0Var;
    }
}
