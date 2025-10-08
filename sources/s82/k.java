package s82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes14.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353784d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f353785e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(v vVar, Continuation continuation) {
        super(2, continuation);
        this.f353785e = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f353785e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353784d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v vVar = this.f353785e;
            i2 i2Var = ((ae2.e) vVar.f353801e.a(ae2.e.class)).f2601i;
            j jVar = new j(vVar);
            this.f353784d = 1;
            if (((g3) i2Var).a(jVar, this) == aVar) {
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
