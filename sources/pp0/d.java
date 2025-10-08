package pp0;

import di5.p;
import iq0.r;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class d extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f329353d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f329354e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(o oVar, Continuation continuation) {
        super(2, continuation);
        this.f329354e = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f329354e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strF;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f329353d;
        o oVar = this.f329354e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVarO4 = oVar.o4();
            dq0.b bVar = oVar.B;
            String str = bVar != null ? bVar.f215421b : null;
            if (bVar == null || (strF = bVar.f215422c) == null) {
                strF = oVar.o4().f(bg.m.Narration);
            }
            String str2 = oVar.o4().f271976h.f29674b;
            this.f329353d = 1;
            if (rVarO4.g(str, strF, str2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        r rVarO42 = oVar.o4();
        dq0.b bVar2 = oVar.B;
        String str3 = bVar2 != null ? bVar2.f215423d : null;
        this.f329353d = 2;
        if (rVarO42.n(str3, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
