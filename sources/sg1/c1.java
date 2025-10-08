package sg1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f355810d;

    /* renamed from: e, reason: collision with root package name */
    public int f355811e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m1 f355812f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f355813g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f355814h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ gf5.f0 f355815i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f355816m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(m1 m1Var, long j16, String str, gf5.f0 f0Var, long j17, Continuation continuation) {
        super(2, continuation);
        this.f355812f = m1Var;
        this.f355813g = j16;
        this.f355814h = str;
        this.f355815i = f0Var;
        this.f355816m = j17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f355812f, this.f355813g, this.f355814h, this.f355815i, this.f355816m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        rg1.m mVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f355811e;
        String str = this.f355814h;
        m1 m1Var = this.f355812f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m1.a(m1Var);
            yg1.n.f436613a.f("Restore", "pkg = " + this.f355813g + ", conv = " + str + ", msg size = " + this.f355815i.f239782d.f239456d.size(), new Object[0]);
            rg1.m mVar2 = new rg1.m();
            vg1.g gVar = vg1.g.f381517a;
            String str2 = this.f355814h;
            gf5.f0 f0Var = this.f355815i;
            this.f355810d = mVar2;
            this.f355811e = 1;
            if (gVar.k(str2, f0Var, -1L, this) == aVar) {
                return aVar;
            }
            mVar = mVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = (rg1.m) this.f355810d;
            ResultKt.throwOnFailure(obj);
        }
        hh1.q.f261632a.d(str);
        String str3 = m1Var.f355884a;
        StringBuilder sb6 = new StringBuilder("[insertChatPackageAsync] taskId=");
        long j16 = this.f355816m;
        sb6.append(j16);
        sb6.append(", convId=");
        sb6.append(str);
        sb6.append(", scopeTime=");
        sb6.append(mVar);
        m2.j(str3, sb6.toString(), null);
        com.tencent.wechat.aff.migration.a aVar2 = m1Var.f355887d;
        if (aVar2 != null) {
            aVar2.b(j16);
        }
        return oh5.f0.f319900a;
    }
}
