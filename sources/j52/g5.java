package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.gn1;

/* loaded from: classes.dex */
public final class g5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f277016d;

    /* renamed from: e */
    public final /* synthetic */ m5 f277017e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f277018f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(m5 m5Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f277017e = m5Var;
        this.f277018f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g5(this.f277017e, this.f277018f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f277016d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m5 m5Var = this.f277017e;
            gn1 gn1Var = m5Var.f277118i;
            rb2.s2 s2Var = new rb2.s2(2, 0L, 0L, "", gn1Var != null ? gn1Var.getByteString(3) : null);
            f5 f5Var = new f5(this.f277018f, m5Var);
            this.f277016d = 1;
            if (m82.g.b(s2Var, f5Var, this) == aVar) {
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
