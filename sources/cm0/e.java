package cm0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends vh5.l implements di5.l {

    /* renamed from: d */
    public Object f25052d;

    /* renamed from: e */
    public int f25053e;

    /* renamed from: f */
    public final /* synthetic */ p f25054f;

    /* renamed from: g */
    public final /* synthetic */ lm0.c f25055g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(p pVar, lm0.c cVar, Continuation continuation) {
        super(1, continuation);
        this.f25054f = pVar;
        this.f25055g = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new e(this.f25054f, this.f25055g, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((e) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        p pVar;
        p pVar2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f25053e;
        lm0.c cVar = this.f25055g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pVar = this.f25054f;
            ql0.c cVar2 = pVar.f25102m;
            if (cVar2 != null) {
                this.f25052d = pVar;
                this.f25053e = 1;
                Object objG = cVar2.g(cVar, this);
                if (objG == aVar) {
                    return aVar;
                }
                pVar2 = pVar;
                obj = objG;
            }
            pVar2 = pVar;
            pVar2.f25103n = cVar;
            return f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pVar2 = (p) this.f25052d;
        ResultKt.throwOnFailure(obj);
        lm0.c cVar3 = (lm0.c) obj;
        if (cVar3 != null) {
            cVar = cVar3;
            pVar2.f25103n = cVar;
            return f0.f319900a;
        }
        pVar = pVar2;
        pVar2 = pVar;
        pVar2.f25103n = cVar;
        return f0.f319900a;
    }
}
