package wf3;

import di5.p;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class b extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f391598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f391599e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f391600f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, List list, Continuation continuation) {
        super(2, continuation);
        this.f391599e = fVar;
        this.f391600f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f391599e, this.f391600f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391598d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i2 i2Var = this.f391599e.f391606d;
            j jVar = new j(this.f391600f);
            this.f391598d = 1;
            ((g3) i2Var).emit(jVar, this);
            if (f0Var == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
