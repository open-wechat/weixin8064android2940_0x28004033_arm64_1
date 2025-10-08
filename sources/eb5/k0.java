package eb5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public long f220250d;

    /* renamed from: e */
    public long f220251e;

    /* renamed from: f */
    public Object f220252f;

    /* renamed from: g */
    public Object f220253g;

    /* renamed from: h */
    public Object f220254h;

    /* renamed from: i */
    public Object f220255i;

    /* renamed from: m */
    public boolean f220256m;

    /* renamed from: n */
    public int f220257n;

    /* renamed from: o */
    public final /* synthetic */ a1 f220258o;

    /* renamed from: p */
    public final /* synthetic */ float f220259p;

    /* renamed from: q */
    public final /* synthetic */ long f220260q;

    /* renamed from: r */
    public final /* synthetic */ boolean f220261r;

    /* renamed from: s */
    public final /* synthetic */ db5.d f220262s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(a1 a1Var, float f16, long j16, boolean z16, db5.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f220258o = a1Var;
        this.f220259p = f16;
        this.f220260q = j16;
        this.f220261r = z16;
        this.f220262s = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f220258o, this.f220259p, this.f220260q, this.f220261r, this.f220262s, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        wa5.v vVar;
        a1 a1Var;
        long j16;
        long j17;
        wa5.v vVar2;
        db5.b bVar;
        boolean z16;
        db5.n nVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f220257n;
        a1 a1Var2 = this.f220258o;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            wa5.b.d();
            long j18 = a1Var2.f220155e;
            wa5.g gVar = new wa5.g(j18);
            if (!wa5.h.c(j18)) {
                gVar = null;
            }
            if (gVar == null) {
                return Boolean.FALSE;
            }
            long j19 = a1Var2.f220156f;
            wa5.g gVar2 = new wa5.g(j19);
            if (!wa5.h.c(j19)) {
                gVar2 = null;
            }
            if (gVar2 == null) {
                return Boolean.FALSE;
            }
            vVar = a1Var2.f220169s;
            wa5.v vVar3 = a1Var2.f220170t;
            db5.n nVar2 = a1Var2.f220158h;
            db5.b bVar2 = a1Var2.f220159i;
            boolean z17 = a1Var2.f220160j;
            this.f220252f = vVar;
            this.f220253g = vVar3;
            this.f220254h = nVar2;
            this.f220255i = bVar2;
            long j26 = gVar.f390240a;
            this.f220250d = j26;
            long j27 = gVar2.f390240a;
            this.f220251e = j27;
            this.f220256m = z17;
            this.f220257n = 1;
            a1Var = a1Var2;
            if (a1Var.g("scale", this) == aVar) {
                return aVar;
            }
            j16 = j26;
            j17 = j27;
            vVar2 = vVar3;
            bVar = bVar2;
            z16 = z17;
            nVar = nVar2;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boolean.TRUE;
            }
            boolean z18 = this.f220256m;
            long j28 = this.f220251e;
            long j29 = this.f220250d;
            db5.b bVar3 = (db5.b) this.f220255i;
            db5.n nVar3 = (db5.n) this.f220254h;
            wa5.v vVar4 = (wa5.v) this.f220253g;
            vVar = (wa5.v) this.f220252f;
            ResultKt.throwOnFailure(obj);
            z16 = z18;
            a1Var = a1Var2;
            bVar = bVar3;
            j17 = j28;
            j16 = j29;
            nVar = nVar3;
            vVar2 = vVar4;
        }
        float fC = this.f220259p / vVar.c();
        float fD = a1Var.d(fC, false);
        float fC2 = vVar2.c();
        long j36 = vVar2.f390269b;
        long jG = b1.g(j16, j17, nVar, bVar, z16, 0, fC2, j36, this.f220260q);
        long jE = b1.e(fC2, j36, fD, jG, wa5.l.f390250b, 0.0f);
        long jC = a1Var.c(jE, fD);
        wa5.v vVar5 = vVar2;
        wa5.v vVarA = vVar5.a((28 & 1) != 0 ? vVar5.f390268a : wa5.s.a(fD, fD), (28 & 2) != 0 ? vVar5.f390269b : jC, (28 & 4) != 0 ? vVar5.f390270c : 0.0f, (28 & 8) != 0 ? vVar5.f390271d : 0L, (28 & 16) != 0 ? vVar5.f390272e : 0L);
        a1 a1Var3 = a1Var;
        a1Var.f220151a.a(new j0(fC, fC2, fD, jE, j36, jC, a1Var3, this.f220259p, this.f220260q, this.f220261r, jG, vVar2, vVarA));
        if (this.f220261r) {
            a1 a1Var4 = this.f220258o;
            Integer num = new Integer(1);
            db5.d dVar = this.f220262s;
            this.f220252f = null;
            this.f220253g = null;
            this.f220254h = null;
            this.f220255i = null;
            this.f220257n = 2;
            if (a1.a(a1Var4, vVarA, num, dVar, "scale", this) == aVar) {
                return aVar;
            }
        } else {
            a1Var3.j(vVarA);
        }
        return Boolean.TRUE;
    }
}
