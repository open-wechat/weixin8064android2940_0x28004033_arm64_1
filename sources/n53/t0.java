package n53;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.pr2;

/* loaded from: classes2.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f309001d;

    /* renamed from: e */
    public final /* synthetic */ pr2 f309002e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(pr2 pr2Var, Continuation continuation) {
        super(2, continuation);
        this.f309002e = pr2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f309002e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f309001d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            we2.k kVar = we2.l.f391354a;
            pr2 pr2Var = this.f309002e;
            this.f309001d = 1;
            obj = we2.k.b(kVar, "MicroMsg.NativeCgiJavaStatic", pr2Var, null, 0L, null, this, 24, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
