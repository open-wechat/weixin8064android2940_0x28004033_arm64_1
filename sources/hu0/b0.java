package hu0;

import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f264862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.m2 f264863e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference f264864f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(kotlinx.coroutines.flow.m2 m2Var, WeakReference weakReference, Continuation continuation) {
        super(2, continuation);
        this.f264863e = m2Var;
        this.f264864f = weakReference;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f264863e, this.f264864f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264862d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a0 a0Var = new a0(this.f264864f);
            this.f264862d = 1;
            if (this.f264863e.a(a0Var, this) == aVar) {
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
