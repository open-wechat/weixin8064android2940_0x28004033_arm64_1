package ls0;

import com.tencent.maas.instamovie.MJAsyncTaskInfo;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class mc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f299838d;

    /* renamed from: e, reason: collision with root package name */
    public Object f299839e;

    /* renamed from: f, reason: collision with root package name */
    public Object f299840f;

    /* renamed from: g, reason: collision with root package name */
    public int f299841g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f299842h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.p f299843i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f299844m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f299845n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc(di5.p pVar, String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f299843i = pVar;
        this.f299844m = str;
        this.f299845n = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        mc mcVar = new mc(this.f299843i, this.f299844m, this.f299845n, continuation);
        mcVar.f299842h = obj;
        return mcVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((mc) create((zk5.r0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        zk5.r0 r0Var;
        MJAsyncTaskInfo mJAsyncTaskInfo;
        long j16;
        kotlinx.coroutines.r rVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299841g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r0Var = (zk5.r0) this.f299842h;
            String str = this.f299844m;
            di5.l lVar = this.f299845n;
            this.f299842h = r0Var;
            di5.p pVar = this.f299843i;
            this.f299838d = pVar;
            this.f299839e = str;
            this.f299840f = lVar;
            this.f299841g = 1;
            kotlinx.coroutines.r rVar2 = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar2.j();
            long jCurrentTimeMillis = System.currentTimeMillis();
            MJAsyncTaskInfo mJAsyncTaskInfo2 = (MJAsyncTaskInfo) pVar.invoke(new jc(r0Var, str), new kc(rVar2, str, jCurrentTimeMillis));
            if ((mJAsyncTaskInfo2 != null ? mJAsyncTaskInfo2.f29555a : null) == null || !rVar2.m()) {
                mJAsyncTaskInfo = mJAsyncTaskInfo2;
                j16 = jCurrentTimeMillis;
                rVar = rVar2;
            } else {
                ms0.b bVar = ms0.b.f306467a;
                MJError error = mJAsyncTaskInfo2.f29555a;
                kotlin.jvm.internal.o.f(error, "error");
                mJAsyncTaskInfo = mJAsyncTaskInfo2;
                j16 = jCurrentTimeMillis;
                rVar = rVar2;
                ms0.b.b(bVar, str, error, System.currentTimeMillis() - jCurrentTimeMillis, 0, 8, null);
                Result.Companion companion = Result.INSTANCE;
                rVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new n7(mJAsyncTaskInfo.f29555a))));
            }
            rVar.l(new ic(str, j16, lVar, mJAsyncTaskInfo));
            if (rVar.i() == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            r0Var = (zk5.r0) this.f299842h;
            ResultKt.throwOnFailure(obj);
        }
        zk5.q0 q0Var = (zk5.q0) r0Var;
        q0Var.getClass();
        zk5.x0.a(q0Var, null, 1, null);
        lc lcVar = new lc(this.f299844m);
        this.f299842h = null;
        this.f299838d = null;
        this.f299839e = null;
        this.f299840f = null;
        this.f299841g = 2;
        if (zk5.p0.a(r0Var, lcVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
