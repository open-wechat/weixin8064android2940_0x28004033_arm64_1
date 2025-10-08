package i1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f266092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f266093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f266094f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0.r f266095g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(r rVar, d dVar, y0.r rVar2, Continuation continuation) {
        super(2, continuation);
        this.f266093e = rVar;
        this.f266094f = dVar;
        this.f266095g = rVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f266093e, this.f266094f, this.f266095g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f266092d;
        y0.r rVar = this.f266095g;
        d dVar = this.f266094f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                r rVar2 = this.f266093e;
                this.f266092d = 1;
                if (rVar2.a(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            dVar.f266103i.remove(rVar);
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            dVar.f266103i.remove(rVar);
            throw th6;
        }
    }
}
