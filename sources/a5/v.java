package a5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f1087d;

    /* renamed from: e */
    public int f1088e;

    /* renamed from: f */
    public final /* synthetic */ kotlinx.coroutines.flow.j f1089f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
        super(2, continuation);
        this.f1089f = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v vVar = new v(this.f1089f, continuation);
        vVar.f1087d = obj;
        return vVar;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1088e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u uVar = new u(this, (kotlinx.coroutines.flow.k) this.f1087d);
            this.f1088e = 1;
            if (this.f1089f.a(uVar, this) == aVar) {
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
