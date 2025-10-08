package x00;

import bd0.p1;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes2.dex */
public final class g extends l implements p {

    /* renamed from: d */
    public int f419109d;

    /* renamed from: e */
    public final /* synthetic */ h f419110e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(2, continuation);
        this.f419110e = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f419110e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419109d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h hVar = this.f419110e;
            p1 p1Var = hVar.f419111a;
            hVar.f419111a = null;
            if (p1Var != null) {
                this.f419109d = 1;
                if (p1Var.h("FinderAudioRouter", this) == aVar) {
                    return aVar;
                }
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
