package y22;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class m extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f428803d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f428804e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f428805f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f428806g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f428807h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f428808i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, int i16, String str, long j16, Continuation continuation) {
        super(2, continuation);
        this.f428805f = nVar;
        this.f428806g = i16;
        this.f428807h = str;
        this.f428808i = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m mVar = new m(this.f428805f, this.f428806g, this.f428807h, this.f428808i, continuation);
        mVar.f428804e = obj;
        return mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        c0 c0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f428803d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f428804e;
            c0 c0Var2 = new c0();
            l lVar = new l(this.f428806g, this.f428807h, this.f428808i);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = q2.K0;
            y12.e eVar = new y12.e(lVar, (q2) f7257e.get(p2.f293217d), this.f428805f.getActivity(), null, 8, null);
            this.f428804e = c0Var2;
            this.f428803d = 1;
            obj = iq1.l.k(eVar, true, this);
            if (obj == aVar) {
                return aVar;
            }
            c0Var = c0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = (c0) this.f428804e;
            ResultKt.throwOnFailure(obj);
        }
        m2.j("MicroMsg.FinderTopicTabUIC", "[request] cgiBack", null);
        n nVar = this.f428805f;
        d05.e.launchUI$default(nVar, null, null, new k((com.tencent.mm.modelbase.f) obj, c0Var, nVar, null), 3, null);
        return f0.f319900a;
    }
}
