package hu0;

import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f265168d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.flow.m2 f265169e;

    /* renamed from: f */
    public final /* synthetic */ WeakReference f265170f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(kotlinx.coroutines.flow.m2 m2Var, WeakReference weakReference, Continuation continuation) {
        super(2, continuation);
        this.f265169e = m2Var;
        this.f265170f = weakReference;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f265169e, this.f265170f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f265168d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w wVar = new w(this.f265170f);
            this.f265168d = 1;
            if (this.f265169e.a(wVar, this) == aVar) {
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
