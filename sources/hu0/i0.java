package hu0;

import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f264960d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f264961e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.m2 f264962f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeakReference f264963g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f264964h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(kotlinx.coroutines.flow.m2 m2Var, WeakReference weakReference, kotlinx.coroutines.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f264962f = m2Var;
        this.f264963g = weakReference;
        this.f264964h = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i0 i0Var = new i0(this.f264962f, this.f264963g, this.f264964h, continuation);
        i0Var.f264961e = obj;
        return i0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264960d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f264961e;
            kotlinx.coroutines.flow.m2 m2Var = this.f264962f;
            if (m2Var == null) {
                return oh5.f0.f319900a;
            }
            h0 h0Var = new h0(this.f264963g, x0Var, this.f264964h);
            this.f264960d = 1;
            if (m2Var.a(h0Var, this) == aVar) {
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
