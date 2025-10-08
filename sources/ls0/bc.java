package ls0;

import com.tencent.maas.instamovie.MJAsyncTaskInfo;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class bc extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f299472d;

    /* renamed from: e */
    public Object f299473e;

    /* renamed from: f */
    public Object f299474f;

    /* renamed from: g */
    public int f299475g;

    /* renamed from: h */
    public /* synthetic */ Object f299476h;

    /* renamed from: i */
    public final /* synthetic */ di5.p f299477i;

    /* renamed from: m */
    public final /* synthetic */ String f299478m;

    /* renamed from: n */
    public final /* synthetic */ boolean f299479n;

    /* renamed from: o */
    public final /* synthetic */ di5.l f299480o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc(di5.p pVar, String str, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f299477i = pVar;
        this.f299478m = str;
        this.f299479n = z16;
        this.f299480o = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        bc bcVar = new bc(this.f299477i, this.f299478m, this.f299479n, this.f299480o, continuation);
        bcVar.f299476h = obj;
        return bcVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((bc) create((zk5.r0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        zk5.r0 r0Var;
        MJAsyncTaskInfo mJAsyncTaskInfo;
        long j16;
        kotlinx.coroutines.r rVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299475g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r0Var = (zk5.r0) this.f299476h;
            String str = this.f299478m;
            di5.l lVar = this.f299480o;
            this.f299476h = r0Var;
            di5.p pVar = this.f299477i;
            this.f299472d = pVar;
            this.f299473e = str;
            this.f299474f = lVar;
            this.f299475g = 1;
            kotlinx.coroutines.r rVar2 = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar2.j();
            long jCurrentTimeMillis = System.currentTimeMillis();
            MJAsyncTaskInfo mJAsyncTaskInfo2 = (MJAsyncTaskInfo) pVar.invoke(new yb(r0Var, str, this.f299479n, rVar2), new zb(rVar2, str, jCurrentTimeMillis));
            if ((mJAsyncTaskInfo2 != null ? mJAsyncTaskInfo2.f29555a : null) == null || !rVar2.m()) {
                mJAsyncTaskInfo = mJAsyncTaskInfo2;
                j16 = jCurrentTimeMillis;
                rVar = rVar2;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", str + " call error", null);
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
            rVar.l(new xb(str, j16, lVar, mJAsyncTaskInfo));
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
            r0Var = (zk5.r0) this.f299476h;
            ResultKt.throwOnFailure(obj);
        }
        zk5.q0 q0Var = (zk5.q0) r0Var;
        q0Var.getClass();
        zk5.x0.a(q0Var, null, 1, null);
        ac acVar = new ac(this.f299478m);
        this.f299476h = null;
        this.f299472d = null;
        this.f299473e = null;
        this.f299474f = null;
        this.f299475g = 2;
        if (zk5.p0.a(r0Var, acVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
