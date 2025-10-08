package x0;

import j1.p4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418885d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418886e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f418887f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f418888g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f418887f = rVar;
        this.f418888g = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o oVar = new o(this.f418887f, this.f418888g, continuation);
        oVar.f418886e = obj;
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((p2) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418885d;
        r rVar = this.f418887f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                p2 p2Var = (p2) this.f418886e;
                ((p4) rVar.f418924d).setValue(Boolean.TRUE);
                di5.p pVar = this.f418888g;
                this.f418885d = 1;
                if (pVar.invoke(p2Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ((p4) rVar.f418924d).setValue(Boolean.FALSE);
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            ((p4) rVar.f418924d).setValue(Boolean.FALSE);
            throw th6;
        }
    }
}
