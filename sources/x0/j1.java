package x0;

import j1.d5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f418794d;

    /* renamed from: e */
    public /* synthetic */ Object f418795e;

    /* renamed from: f */
    public final /* synthetic */ l2.a0 f418796f;

    /* renamed from: g */
    public final /* synthetic */ d5 f418797g;

    /* renamed from: h */
    public final /* synthetic */ d5 f418798h;

    /* renamed from: i */
    public final /* synthetic */ y1 f418799i;

    /* renamed from: m */
    public final /* synthetic */ zk5.w f418800m;

    /* renamed from: n */
    public final /* synthetic */ boolean f418801n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(l2.a0 a0Var, d5 d5Var, d5 d5Var2, y1 y1Var, zk5.w wVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f418796f = a0Var;
        this.f418797g = d5Var;
        this.f418798h = d5Var2;
        this.f418799i = y1Var;
        this.f418800m = wVar;
        this.f418801n = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j1 j1Var = new j1(this.f418796f, this.f418797g, this.f418798h, this.f418799i, this.f418800m, this.f418801n, continuation);
        j1Var.f418795e = obj;
        return j1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418794d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i1 i1Var = new i1(this.f418797g, this.f418798h, this.f418799i, this.f418800m, this.f418801n, (kotlinx.coroutines.x0) this.f418795e, null);
            this.f418794d = 1;
            if (u1.b(this.f418796f, i1Var, this) == aVar) {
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
