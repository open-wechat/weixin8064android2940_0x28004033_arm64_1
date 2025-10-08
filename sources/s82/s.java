package s82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes14.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353796d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f353797e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(v vVar, Continuation continuation) {
        super(2, continuation);
        this.f353797e = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f353797e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353796d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v vVar = this.f353797e;
            i2 i2Var = ((ae2.e) vVar.f353801e.a(ae2.e.class)).f2599g;
            r rVar = new r(vVar);
            this.f353796d = 1;
            if (((g3) i2Var).a(rVar, this) == aVar) {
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
