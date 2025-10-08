package sg1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class w1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f355968d;

    /* renamed from: e */
    public /* synthetic */ Object f355969e;

    /* renamed from: f */
    public final /* synthetic */ x1 f355970f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(x1 x1Var, Continuation continuation) {
        super(2, continuation);
        this.f355970f = x1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w1 w1Var = new w1(this.f355970f, continuation);
        w1Var.f355969e = obj;
        return w1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f355968d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f355969e;
                di5.p pVar = this.f355970f.f355976b;
                this.f355968d = 1;
                if (pVar.invoke(x0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            x1 x1Var = this.f355970f;
            synchronized (x1Var.f355977c) {
                try {
                    if (x1Var.f355979e) {
                        x1Var.f355979e = false;
                        x1Var.b();
                    } else {
                        x1Var.f355978d = null;
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            return oh5.f0.f319900a;
        } catch (Throwable th7) {
            x1 x1Var2 = this.f355970f;
            synchronized (x1Var2.f355977c) {
                try {
                    if (x1Var2.f355979e) {
                        x1Var2.f355979e = false;
                        x1Var2.b();
                    } else {
                        x1Var2.f355978d = null;
                    }
                    throw th7;
                } catch (Throwable th8) {
                    throw th8;
                }
            }
        }
    }
}
