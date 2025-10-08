package ti1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.k95;
import wq4.q30;
import yf3.fe;

/* loaded from: classes.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f364691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q30 f364692e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f364693f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ dq4.r f364694g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f364695h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(q30 q30Var, String str, dq4.r rVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f364692e = q30Var;
        this.f364693f = str;
        this.f364694g = rVar;
        this.f364695h = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f364692e, this.f364693f, this.f364694g, this.f364695h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f364691d;
        String userName = this.f364693f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fe feVar = fe.f435552a;
            q30 imgInfo = this.f364692e;
            kotlin.jvm.internal.o.f(imgInfo, "$imgInfo");
            kotlin.jvm.internal.o.f(userName, "$userName");
            boolean z16 = this.f364694g.f215598f;
            long j16 = this.f364695h;
            this.f364691d = 1;
            obj = feVar.i(imgInfo, userName, z16, j16, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        long jLongValue = ((Number) obj).longValue();
        m2.j("MicroMsg.BigBallContactAssemblerImpl", "tryToAddSayHiMsg img inserted to db , imgMsgId = " + jLongValue, null);
        u70.f0 f0Var = u70.f0.f370466a;
        kotlin.jvm.internal.o.f(userName, "$userName");
        k95 k95VarE = f0Var.e(userName);
        k95VarE.getList(6).add(Long.valueOf(jLongValue));
        f0Var.f().D(userName, k95VarE.toByteArray());
        return oh5.f0.f319900a;
    }
}
