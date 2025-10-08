package rk4;

import di5.p;
import e80.g1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f346789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f346790e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f346791f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Continuation continuation, g1 g1Var, Continuation continuation2) {
        super(2, continuation2);
        this.f346790e = continuation;
        this.f346791f = g1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f346790e, this.f346791f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f346789d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o0 o0Var = p1.f293214a;
            f3 f3Var = b0.f293133a;
            a aVar2 = new a(this.f346790e, this.f346791f, null);
            this.f346789d = 1;
            if (kotlinx.coroutines.l.g(f3Var, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
