package fq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f232713d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f232714e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(r rVar, Continuation continuation) {
        super(2, continuation);
        this.f232714e = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f232714e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strF;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f232713d;
        r rVar = this.f232714e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            iq0.r rVarO4 = rVar.o4();
            dq0.b bVar = rVar.B;
            String str = bVar != null ? bVar.f215421b : null;
            if (bVar == null || (strF = bVar.f215422c) == null) {
                strF = rVar.o4().f(bg.m.ContentDesc);
            }
            this.f232713d = 1;
            if (rVarO4.g(str, strF, null, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        iq0.r rVarO42 = rVar.o4();
        dq0.b bVar2 = rVar.B;
        String str2 = bVar2 != null ? bVar2.f215423d : null;
        this.f232713d = 2;
        if (rVarO42.n(str2, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
