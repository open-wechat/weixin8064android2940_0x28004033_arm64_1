package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282628e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282628e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f282628e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282627d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f282627d = 1;
            if (z7.b(this.f282628e, "cancelPrepareImportPreview", false, this) == aVar) {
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
