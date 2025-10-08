package g05;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class g extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f234765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f234766e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i2 f234767f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, i2 i2Var, Continuation continuation) {
        super(2, continuation);
        this.f234766e = hVar;
        this.f234767f = i2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f234766e, this.f234767f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234765d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f234765d = 1;
            if (this.f234766e.b(this.f234767f, this) == aVar) {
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
