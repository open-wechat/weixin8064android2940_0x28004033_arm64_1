package rg2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f345671d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f345672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z1 f345673f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f345674g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f345675h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f345676i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f345677m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f345678n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.a f345679o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ di5.l f345680p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ di5.l f345681q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(z1 z1Var, boolean z16, int i16, com.tencent.mm.protobuf.g gVar, int i17, long j16, di5.a aVar, di5.l lVar, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f345673f = z1Var;
        this.f345674g = z16;
        this.f345675h = i16;
        this.f345676i = gVar;
        this.f345677m = i17;
        this.f345678n = j16;
        this.f345679o = aVar;
        this.f345680p = lVar;
        this.f345681q = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c1 c1Var = new c1(this.f345673f, this.f345674g, this.f345675h, this.f345676i, this.f345677m, this.f345678n, this.f345679o, this.f345680p, this.f345681q, continuation);
        c1Var.f345672e = obj;
        return c1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        Object objJ;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f345671d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f345672e;
            z1 z1Var = this.f345673f;
            z1Var.f345900x = true;
            b1 b1Var = new b1(this.f345674g, this.f345673f, this.f345676i, this.f345675h, this.f345674g && this.f345675h == 0 && kotlin.jvm.internal.o.b(z1Var.R, "default"), this.f345677m, this.f345678n);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = kotlinx.coroutines.q2.K0;
            zg2.l lVar = new zg2.l(b1Var, (kotlinx.coroutines.q2) f7257e.get(kotlinx.coroutines.p2.f293217d), z1Var.f345863a);
            this.f345671d = 1;
            z16 = false;
            objJ = iq1.l.j(lVar, false, this, 1, null);
            if (objJ == aVar) {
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
            ResultKt.throwOnFailure(obj);
            objJ = obj;
            z16 = false;
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) objJ;
        z1 z1Var2 = this.f345673f;
        z1Var2.f345900x = z16;
        th5.l lVar2 = ((kotlinx.coroutines.internal.h) z1Var2.f345871e).f293145d;
        a1 a1Var = new a1(fVar, this.f345675h, z1Var2, this.f345674g, this.f345679o, this.f345678n, this.f345680p, this.f345681q, null);
        this.f345671d = 2;
        if (kotlinx.coroutines.l.g(lVar2, a1Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
