package h85;

import a85.m;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.k2;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f259929d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f259930e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Continuation continuation) {
        super(2, continuation);
        this.f259930e = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f259930e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f259929d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f fVar = this.f259930e;
            e3 e3VarB = kotlinx.coroutines.flow.l.b(((m) fVar.f259932e).f1613d);
            d dVar = new d(fVar);
            this.f259929d = 1;
            if (((k2) e3VarB).a(dVar, this) == aVar) {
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
