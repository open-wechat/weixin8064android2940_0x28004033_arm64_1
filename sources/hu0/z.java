package hu0;

import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f265175d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.m2 f265176e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference f265177f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(kotlinx.coroutines.flow.m2 m2Var, WeakReference weakReference, Continuation continuation) {
        super(2, continuation);
        this.f265176e = m2Var;
        this.f265177f = weakReference;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f265176e, this.f265177f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f265175d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y yVar = new y(this.f265177f);
            this.f265175d = 1;
            if (this.f265176e.a(yVar, this) == aVar) {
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
