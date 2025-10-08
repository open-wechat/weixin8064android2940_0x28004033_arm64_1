package we2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f391405d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.h f391406e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f391407f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(m82.h hVar, Continuation continuation, di5.p pVar) {
        super(2, continuation);
        this.f391406e = hVar;
        this.f391407f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f391406e, continuation, this.f391407f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391405d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m82.a aVar2 = (m82.a) ((m82.b) this.f391406e).f303333b;
            di5.p pVar = this.f391407f;
            if (pVar != null) {
                this.f391405d = 1;
                if (pVar.invoke(aVar2, this) == aVar) {
                    return aVar;
                }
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
