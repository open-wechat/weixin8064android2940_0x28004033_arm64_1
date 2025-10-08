package d1;

import di5.p;
import j1.d5;
import j1.u2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import l2.a0;
import oh5.f0;
import vh5.l;
import x0.d4;
import y0.o;

/* loaded from: classes12.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f207402d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f207403e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f207404f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f207405g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u2 f207406h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d5 f207407i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d5 f207408m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(boolean z16, o oVar, u2 u2Var, d5 d5Var, d5 d5Var2, Continuation continuation) {
        super(2, continuation);
        this.f207404f = z16;
        this.f207405g = oVar;
        this.f207406h = u2Var;
        this.f207407i = d5Var;
        this.f207408m = d5Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f207404f, this.f207405g, this.f207406h, this.f207407i, this.f207408m, continuation);
        fVar.f207403e = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((a0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f207402d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a0 a0Var = (a0) this.f207403e;
            d dVar = new d(this.f207404f, this.f207405g, this.f207406h, this.f207407i, null);
            e eVar = new e(this.f207404f, this.f207408m);
            this.f207402d = 1;
            if (d4.c(a0Var, dVar, eVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
