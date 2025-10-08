package hu0;

import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f264893d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f264894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.m2 f264895f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeakReference f264896g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f264897h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(kotlinx.coroutines.flow.m2 m2Var, WeakReference weakReference, kotlinx.coroutines.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f264895f = m2Var;
        this.f264896g = weakReference;
        this.f264897h = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e0 e0Var = new e0(this.f264895f, this.f264896g, this.f264897h, continuation);
        e0Var.f264894e = obj;
        return e0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264893d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f264894e;
            kotlinx.coroutines.flow.m2 m2Var = this.f264895f;
            if (m2Var == null) {
                return oh5.f0.f319900a;
            }
            d0 d0Var = new d0(this.f264896g, x0Var, this.f264897h);
            this.f264893d = 1;
            if (m2Var.a(d0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
