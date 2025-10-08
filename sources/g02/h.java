package g02;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.m2;

/* loaded from: classes10.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f234595d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f234596e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m2 f234597f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f234598g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f234599h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m2 m2Var, String str, p pVar, Continuation continuation) {
        super(2, continuation);
        this.f234597f = m2Var;
        this.f234598g = str;
        this.f234599h = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f234597f, this.f234598g, this.f234599h, continuation);
        hVar.f234596e = obj;
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234595d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f234596e;
            m2 m2Var = this.f234597f;
            if (m2Var == null) {
                return oh5.f0.f319900a;
            }
            g gVar = new g(this.f234598g, x0Var, this.f234599h);
            this.f234595d = 1;
            if (m2Var.a(gVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
