package j1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class w4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f275839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f275840e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e3 f275841f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(kotlinx.coroutines.flow.j jVar, e3 e3Var, Continuation continuation) {
        super(2, continuation);
        this.f275840e = jVar;
        this.f275841f = e3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w4(this.f275840e, this.f275841f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f275839d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v4 v4Var = new v4(this.f275841f);
            this.f275839d = 1;
            if (this.f275840e.a(v4Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
