package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f3453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3454e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f3455f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ rg1.m f3456g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ gf5.f0 f3457h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f3458i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t1 f3459m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(long j16, String str, rg1.m mVar, gf5.f0 f0Var, long j17, t1 t1Var, Continuation continuation) {
        super(2, continuation);
        this.f3454e = j16;
        this.f3455f = str;
        this.f3456g = mVar;
        this.f3457h = f0Var;
        this.f3458i = j17;
        this.f3459m = t1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q1(this.f3454e, this.f3455f, this.f3456g, this.f3457h, this.f3458i, this.f3459m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f3453d;
        rg1.m mVar = this.f3456g;
        String str = this.f3455f;
        long j16 = this.f3454e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "[insertChatPackageAsync] Real start, taskId=" + j16 + ", convId=" + str + ", st=" + mVar, null);
            vg1.g gVar = vg1.g.f381517a;
            String str2 = this.f3455f;
            gf5.f0 f0Var = this.f3457h;
            long j17 = this.f3458i;
            this.f3453d = 1;
            if (gVar.k(str2, f0Var, j17, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        hh1.q.f261632a.d(str);
        com.tencent.wechat.aff.affroam.i0 i0Var = this.f3459m.f3487a;
        if (i0Var != null) {
            i0Var.b(j16);
        }
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "[insertChatPackageAsync] Done, taskId=" + j16 + ", convId=" + str + ", st=" + mVar, null);
        return oh5.f0.f319900a;
    }
}
