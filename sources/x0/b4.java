package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class b4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f418669d;

    /* renamed from: e */
    public /* synthetic */ Object f418670e;

    /* renamed from: f */
    public final /* synthetic */ l2.a0 f418671f;

    /* renamed from: g */
    public final /* synthetic */ di5.q f418672g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f418673h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f418674i;

    /* renamed from: m */
    public final /* synthetic */ di5.l f418675m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(l2.a0 a0Var, di5.q qVar, di5.l lVar, di5.l lVar2, di5.l lVar3, Continuation continuation) {
        super(2, continuation);
        this.f418671f = a0Var;
        this.f418672g = qVar;
        this.f418673h = lVar;
        this.f418674i = lVar2;
        this.f418675m = lVar3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b4 b4Var = new b4(this.f418671f, this.f418672g, this.f418673h, this.f418674i, this.f418675m, continuation);
        b4Var.f418670e = obj;
        return b4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418669d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f418670e;
            l2.a0 a0Var = this.f418671f;
            a4 a4Var = new a4(new h2(a0Var), this.f418672g, x0Var, this.f418673h, this.f418674i, this.f418675m, null);
            this.f418669d = 1;
            if (u1.b(a0Var, a4Var, this) == aVar) {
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
